package com.example.multimodal.service

import org.slf4j.LoggerFactory
import org.springframework.ai.chat.client.ChatClient
import org.springframework.core.io.Resource
import org.springframework.stereotype.Service

/**
 * Vision — 이미지를 이해하는 LLM (교안 11장 3절)
 *
 * 이 섹션에서 실무 가치가 가장 높다.
 * ChatClient 에 media 로 이미지를 첨부하기만 하면 되고,
 * 구조화 응답(.entity())과 결합하면 "이미지 -> 객체" 파이프라인이 완성된다.
 */
@Service
class VisionService(builder: ChatClient.Builder) {

    private val chatClient: ChatClient = builder.build()

    /** 이미지를 자연어로 설명 */
    fun describe(image: Resource): String? {
        log.info("[Vision] describe - {}", image.filename)

        return null
    }

    /**
     * 영수증 이미지에서 정보를 "구조화 객체"로 추출한다. (교안 11장 3절)
     * 이것이 Vision + 구조화 응답의 핵심 — 이미지에서 바로 Receipt 객체로 매핑된다.
     */
    fun extractReceipt(image: Resource): Receipt? {
        log.info("[Vision] extractReceipt - {}", image.filename)

        return null   // ← 이미지 -> 객체
    }

    /**
     * 영수증 구조화 모델
     *
     * Java record처럼 모든 값이 null일 수 있다 (목록 원소 포함 — jackson-module-kotlin은 원소의 null도 검사한다).
     * 필드가 nullable이라 entity()가 프롬프트에 붙이는 JSON 스키마는 Java와 다르다 (required 없음, "type": ["string", "null"] 등).
     * 목록 원소의 null 허용은 스키마에 드러나지 않는다 (items.items는 Java와 같은 "string").
     */
    data class Receipt(
        val storeName: String?,
        val date: String?,
        val totalAmount: Int?,
        val items: List<String?>?,
    )

    companion object {
        private val log = LoggerFactory.getLogger(VisionService::class.java)
    }
}
