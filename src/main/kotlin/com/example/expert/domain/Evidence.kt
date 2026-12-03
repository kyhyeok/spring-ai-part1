package com.example.expert.domain

import com.fasterxml.jackson.annotation.JsonSetter
import com.fasterxml.jackson.annotation.Nulls

/**
 * 판단의 근거가 된 문서와 인용문
 *
 * LLM 응답(entity())으로 채워지는 타입이라 필드를 non-null로 둔다.
 * Spring AI는 Kotlin 타입의 null 여부로 JSON 스키마의 required를 정하므로,
 * 그래야 프롬프트에 붙는 스키마가 Java record와 같다.
 * quote만은 LLM이 null로 주거나 빼도 빈 문자열로 받는다 — Java record는 null을 그대로 담아
 * 예외 없이 다음 단계로 넘어가므로, Kotlin도 역직렬화 예외 대신 값을 받아 검증 단계에서 다루게 한다
 * (스키마는 그대로).
 */
data class Evidence(
    val source: String,
    @param:JsonSetter(nulls = Nulls.AS_EMPTY) val quote: String,
)
