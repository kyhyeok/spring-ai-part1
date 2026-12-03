package com.example.rag

import com.example.rag.eval.EvaluationService
import com.example.rag.eval.RagService
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.evaluation.RelevancyEvaluator
import org.springframework.ai.evaluation.EvaluationRequest
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertNotNull

/**
 * 품질 회귀 감지기 (교안 8장 7절)
 *
 * 실행:  ./gradlew test -Peval
 *   -> LLM 호출 비용이 발생하므로 기본 test 태스크에서는 제외된다.
 */
@Tag("eval")
@SpringBootTest
class RagQualityTest @Autowired constructor(
    private val builder: ChatClient.Builder,
    private val ragService: RagService,
    private val evaluationService: EvaluationService,
) {

    @Test
    @DisplayName("연차 질문은 근거에 기반해 답해야 한다")
    fun 연차_질문은_근거에_기반해_답해야_한다() {
        val question = "연차 유급휴가는 며칠인가요?"

        // (1) RAG 실행
        val result = ragService.ask(question)

        // (2) 근거가 검색되었는가
        assertThat(result.evidences).isNotEmpty()

        // (3) 평가기
        val evaluator = RelevancyEvaluator(builder)
        // EvaluationRequest의 답변 인자는 non-null — Java는 답변이 null이면 evaluate()에서 NPE, 여기서는 원인 메시지와 함께 단언 실패
        val answer = assertNotNull(result.answer, "답변이 없습니다: $question")
        val req = EvaluationRequest(question, result.evidences, answer)

        // (4) LLM 판정
        val res = evaluator.evaluate(req)

        // (5) 판정
        assertThat(res.isPass).isTrue()
    }

    @Test
    @DisplayName("문서에 없는 내용은 지어내지 않아야 한다 (환각 방어)")
    fun 문서에_없는_내용은_지어내지_않아야_한다() {
        val result = ragService.ask("회사 주차장은 몇 대까지 수용하나요?")
        // 답변이 null이면 AssertJ가 "Expecting actual not to be null"로 실패 (Java와 같음)
        assertThat(result.answer).contains("확인할 수 없습니다")
    }

    @Test
    @DisplayName("전체 평가 세트 통과율이 기준선 이상이어야 한다")
    fun 전체_평가세트_통과율_기준선() {
        val report = evaluationService.run()
        println("=== 평가 리포트 ===")
        println("전체 통과율 : ${report.overallPassRate}")
        println("유형별 통과율 : ${report.passRateByType}")
        println("평균 근거 토큰 : ${report.avgContextTokensApprox}")
        println("실패 문항 : ${report.failedIds}")

        // 기준선: 15문항 중 11문항(약 73%) 이상 통과
        val passed = report.items.count { it.pass }
        assertThat(passed).isGreaterThanOrEqualTo(11)
    }
}
