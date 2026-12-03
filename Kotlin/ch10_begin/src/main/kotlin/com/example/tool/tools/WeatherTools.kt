package com.example.tool.tools

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

/**
 * 실습 1 — 날씨 조회 Tool (외부 API 대체) — 교안 10장 3절
 *
 * 실제 외부 API 대신 결정적인 가짜 데이터를 반환한다.
 * (강의에서 실 API를 붙일 때는 여기서 RestClient/WebClient 호출로 교체)
 *
 * 핵심 학습: @Tool 의 description 은 "기계가 읽는 명세"다.
 *          LLM 은 이 문장만 보고 도구를 고른다.
 */
@Component
class WeatherTools {

    fun getCurrentWeather(city: String): String {
        log.info("[Tool 호출] getCurrentWeather(city={})", city)   // 관측성 (교안 10장 4절)
        val weather: String? = null

        if (weather == null) {
            // 실패 시 폴백: LLM 이 처리할 수 있도록 명확한 메시지 반환
            return "'$city'의 날씨 정보를 찾을 수 없습니다. 서울, 부산, 제주만 조회 가능합니다."
        }
        // `$city의`는 한글까지 식별자로 읽히므로 중괄호로 끊는다
        return "${city}의 현재 날씨: $weather"
    }

    companion object {
        private val log = LoggerFactory.getLogger(WeatherTools::class.java)

        // 데모용 고정 데이터 (지식 컷오프 이후의 "실시간 정보"를 흉내낸다)
        private val FAKE_WEATHER = mapOf(
            "서울" to "맑음, 기온 3도, 미세먼지 나쁨",
            "부산" to "흐림, 기온 8도, 미세먼지 보통",
            "제주" to "비, 기온 11도, 강풍 주의보",
        )
    }
}
