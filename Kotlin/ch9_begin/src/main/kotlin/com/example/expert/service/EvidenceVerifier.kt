package com.example.expert.service

import com.example.expert.domain.Evidence
import org.springframework.ai.document.Document
import org.springframework.stereotype.Component

/**
 * 근거 검증기 (교안 9장 7절 STEP 3)
 *
 * LLM이 evidences 를 지어낼 수 있으므로,
 * 반환된 인용문이 실제 검색된 문서에 존재하는지 후검증한다.
 */
@Component
class EvidenceVerifier {

    /** 검증 결과: 통과 여부 + 경고 목록 */
    data class Result(val verified: Boolean, val warnings: List<String>)

    // evidences: Recommendation.evidences가 non-null(null이면 빈 목록)이라 null 검사 없이 빈 목록만 본다
    // 경고 문구는 응답에 그대로 나가므로 Java와 글자 단위로 같게 둔다 (오타·공백 포함)
    fun verify(evidences: List<Evidence>, retrieved: List<Document>): Result {
        val warnings = mutableListOf<String>()

        if (evidences.isEmpty()) {
            warnings += "근거(evidences)가 비어 잇습니다 - 판단의 추적성이 없습니다"
            return Result(false, warnings)
        }

        // Java는 reduce("", (a, b) -> a + "\n" + b)로 앞에 "\n"이 하나 더 붙지만 normalize가 공백을 모두 지워 결과가 같다.
        // getText()가 @Nullable — Java처럼 텍스트가 없으면 "null"로 이어 붙인다
        val corpus = normalize(retrieved.map { it.text }.joinToString("\n"))

        var allFound = true
        for (e in evidences) {
            // Java isBlank() 기준 (Kotlin isBlank()는 NBSP 등도 공백으로 본다). quote가 null이면 ""로 들어온다
            if (e.quote.all(Character::isWhitespace)) {
                warnings += "인용문이 비어 있는 근거가 있습니다: ${e.source}"
                allFound = false
                continue
            }

            // 인용문의 핵심 토막이 원문에 실제로 존재하는지 확인
            val needle = normalize(e.quote)
            val probe = needle.take(20)

            if (probe !in corpus) {
                warnings += "검색된 문서에서 찾을 수 없는 인용문입니다 (환각  의심): \"${truncate(e.quote)}\""
                allFound = false
            }
        }

        return Result(allFound, warnings)
    }
}

private val WHITESPACE = Regex("\\s+")

// Java replaceAll("\\s+", "")과 같은 정규식 (플래그 없는 \s = 공백·탭·줄바꿈 등 ASCII 공백만)
private fun normalize(s: String): String = s.replace(WHITESPACE, "")

private fun truncate(s: String): String = if (s.length <= 40) s else s.take(40) + "..."
