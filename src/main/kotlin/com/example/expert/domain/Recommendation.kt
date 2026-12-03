package com.example.expert.domain

import com.fasterxml.jackson.annotation.JsonSetter
import com.fasterxml.jackson.annotation.Nulls

/**
 * 판정 결과 (교안 6장 2절)
 *
 * 필드별 소비자가 다르다:
 *   decision / score  -> 시스템 (자동화 연결)
 *   reason            -> 사람 (설명)
 *   evidences         -> 감사·검증 (추적성)
 *
 * entity()로 채워지므로 Evidence와 같은 이유로 모든 필드가 non-null이다.
 * evidences만은 LLM이 null로 주거나 빼도 빈 목록으로 받는다 — Java EvidenceVerifier.verify는
 * null과 빈 목록을 같은 분기(evidences == null || evidences.isEmpty())로 처리하므로,
 * 같은 흐름을 타게 한다 (스키마는 그대로).
 */
data class Recommendation(
    val decision: String,            // 추천 인스턴스명 또는 "판단 보류"
    val score: Int,                  // 적합도 0~100
    val reason: String,              // 사람이 읽는 판단 근거
    @param:JsonSetter(nulls = Nulls.AS_EMPTY)
    val evidences: List<Evidence>,   // 출처 목록
)
