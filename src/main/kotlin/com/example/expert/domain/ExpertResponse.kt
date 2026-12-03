package com.example.expert.domain

/**
 * API 최종 응답.
 * LLM 판정(Recommendation)에 검증 결과와 HITL 라우팅을 덧붙인다.
 */
data class ExpertResponse(
    val decision: String,
    val score: Int,
    val reason: String,
    val evidences: List<Evidence>,
    val evidenceVerified: Boolean,   // 인용문이 실제 검색 문서에 존재하는가
    val warnings: List<String>,      // 검증 경고
    val routing: String,             // AUTO_APPROVE | REVIEW_REQUIRED | HOLD
)
