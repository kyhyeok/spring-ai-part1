package com.example.expert.service

import com.example.expert.domain.ExpertResponse
import com.example.expert.domain.Recommendation
import com.example.expert.domain.Requirement
import org.slf4j.LoggerFactory
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.document.Document
import org.springframework.ai.vectorstore.SearchRequest
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

/**
 * AI Expert — 구조화 응답 x RAG 결합 (교안 9장 4절)
 *
 * 흐름:  조건 입력 -> 근거 검색 -> 구조화 판정 -> 근거 검증 -> HITL 라우팅
 *
 * QuestionAnswerAdvisor 를 쓰지 않는 이유:
 *   판단에서는 검색 결과를 프롬프트에 어떻게 넣을지 세밀하게 제어해야 하기 때문.
 */
@Service
class AiExpertService(
    builder: ChatClient.Builder,
    private val vectorStore: VectorStore,
    private val evidenceVerifier: EvidenceVerifier,
    @param:Value("10") private val topK: Int,
    @param:Value("\${expert.auto-approve-score:80}") private val autoApproveScore: Int,
    @param:Value("\${expert.review-required-score:50}") private val reviewRequiredScore: Int,
) {

    private val chatClient: ChatClient = builder.build()

    fun recommend(req: Requirement): ExpertResponse {
        // ---------- 1) 조건을 질의로 만들어 근거 검색 ----------
        val query = "vCPU %d개, 메모리 %d GiB 스펙을 가진 %s 워크로드용 인스턴스"
            .format(req.vcpu, req.memGb, req.workload)

        val docs = vectorStore.similaritySearch(
            SearchRequest.builder()
                .query(query)
                .topK(topK)
                .build(),
        )

        if (docs.isEmpty()) {
            return hold("근거 문서를 찾지 못했습니다. 먼저 /api/expert/ingest 를 실행하세요.", listOf("검색 결과 0건"))
        }

        docs.forEach { d ->
            log.info(
                "검색됨 [{}] score={} : {}",
                d.source(),
                d.metadata["distance"],
                d.requireText().take(80).replace("\n", ""),
            )
        }

        // ---------- 2) 구조화 응답 + 근거 주입 ----------
        // 텍스트가 없는 Document는 위 검색 로그의 requireText()에서 이미 실패한다 (Java도 로그 줄에서 NPE)
        val context = docs.joinToString("\n\n---\n\n") { d -> "[출처: ${d.source()}]\n${d.text}" }

        // entity()가 @Nullable — Java는 null이면 아래 rec.evidences()에서 NPE, 여기서는 원인 메시지와 함께 실패
        val rec = checkNotNull(
            chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user { u ->
                    u.text("[요구사항]\n{req}\n\n[근거]\n{ctx}")
                        .param("req", req.describe())
                        .param("ctx", context)
                }
                .call()
                .entity(Recommendation::class.java),   // 구조화 응답으로 바로 매핑
        ) { "LLM 응답을 Recommendation으로 바꾸지 못했습니다" }

        // ---------- 3) 근거 검증 (LLM이 인용을 지어냈는지) ----------
        val verification = evidenceVerifier.verify(rec.evidences, docs)

        // ---------- 4) HITL 라우팅 ----------
        val effectiveScore = if (verification.verified) rec.score else minOf(rec.score, 49)
        val routing = route(effectiveScore)

        val warnings = buildList {
            addAll(verification.warnings)
            if (!verification.verified) {
                // 응답에 나가는 문구라 Java와 글자 단위로 같게 둔다
                add("근거 검증 실패 score를 하향 조정했습니다. (%d -> %d)".format(rec.score, effectiveScore))
            }
        }

        log.info(
            "판정: {} (score={} -> {}, routing={}, 근거 {}건, 검증={})",
            rec.decision, rec.score, effectiveScore, routing,
            rec.evidences.size, verification.verified,
        )

        return ExpertResponse(
            rec.decision, effectiveScore, rec.reason, rec.evidences,
            verification.verified, warnings, routing,
        )
    }

    /** 교안 10장 6절 - score 구간에 따른 HITL 라우팅 */
    private fun route(score: Int): String = when {
        score >= autoApproveScore -> "AUTO_APPROVE"         // 자동 진행
        score >= reviewRequiredScore -> "REVIEW_REQUIRED"   // 담당자 검토 큐
        else -> "HOLD"                                      // 판단 보류
    }

    private fun hold(reason: String, warnings: List<String>): ExpertResponse =
        ExpertResponse("판단 보류", 0, reason, emptyList(), false, warnings, "HOLD")

    companion object {
        private val log = LoggerFactory.getLogger(AiExpertService::class.java)
    }
}

// Document 메타데이터는 null 값을 거부하므로 ?:가 Java getOrDefault("source", "unknown")와 같다
private fun Document.source(): Any = metadata["source"] ?: "unknown"

// getText()가 @Nullable — 텍스트가 없으면 원인 메시지와 함께 실패 (Java는 같은 자리에서 NPE)
private fun Document.requireText(): String = checkNotNull(text) { "텍스트가 없는 Document: $id" }

// Java 텍스트 블록과 글자 단위로 같게: 빈 줄은 빈 문자열이 되고,
// 닫는 """가 마지막 줄 끝에 붙어 있어 끝 줄바꿈이 없다
private val SYSTEM_PROMPT = """
    너는 클라우드 아키텍트다. 아래 [규칙]만을 사용해 인스턴스를 추천하라.

    규칙:
    1. 근거에 없는 인스턴스나 요금을 절대 만들어내지 마라.
    2. [근거]에는 요구사항과 무관한 인스턴스도 함께 포함되어 있을 수 있다.
       그중 요구사항(vCPU, 메모리, 예산, 용도)에 가장 잘 부합하는
       단 하나의 인스턴스를 선택해 그것을 기준으로 판단하라.
       다른 인스턴스가 조건을 충족하지 못한다는 사실은 판단에 영향을 주지 않는다.
    3. 요구사항을 충족하는 인스턴스가 [근거]에 전혀 없으면
       decision 을 "판단 보류"로 하고 score 를 30 이하로 설정하라.
    4. score 는 선택한 인스턴스 하나의 요구사항 충족도(0~100)다.
       - 스펙과 예산을 모두 충족하면 80 이상
       - 일부만 충족하면 50~79
       - 충족하지 못하면 50 미만
    5. evidences 는 [근거] 원문에 나온 문장/줄을 한 글자도 바꾸지 않고
       그대로 인용해야 한다. 다음을 절대 하지 마라:
       - 서로 떨어진 여러 줄을 하나로 이어붙이기
       - 중간 줄을 생략한 채 앞뒤 줄만 이어붙이기
       - 문장을 요약하거나 순서를 바꾸기
       근거로 삼고 싶은 사실이 여러 줄에 걸쳐 있다면,
       evidences 배열에 그 줄들을 각각 별도의 항목으로 나눠서 담아라.
    6. reason 은 한국어 2~3문장으로 작성하라.
    """.trimIndent()
