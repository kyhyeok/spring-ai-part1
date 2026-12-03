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

    // evidences: Recommendation.evidences가 non-null이라 null 검사 없이 빈 목록만 본다
    fun verify(evidences: List<Evidence>, retrieved: List<Document>): Result? {
        val warnings = mutableListOf<String>()

        if (evidences.isEmpty()) {
            return null
        }

        val corpus: String? = null

        var allFound = true
        for (e in evidences) {

        }

        return null
    }
}

private val WHITESPACE = Regex("\\s+")

// Java replaceAll("\\s+", "")과 같은 정규식 (플래그 없는 \s = 공백·탭·줄바꿈 등 ASCII 공백만)
private fun normalize(s: String?): String = s?.replace(WHITESPACE, "") ?: ""

private fun truncate(s: String): String = if (s.length <= 40) s else s.take(40) + "..."
