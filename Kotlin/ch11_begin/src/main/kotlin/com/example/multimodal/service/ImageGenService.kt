package com.example.multimodal.service

import org.slf4j.LoggerFactory
import org.springframework.ai.image.ImageModel
import org.springframework.ai.image.ImageResponse
import org.springframework.stereotype.Service

/**
 * 이미지 생성 — ImageModel (교안 11장 2절)
 *
 * ChatModel 과 완전히 같은 패턴: 주입받아서 call().
 * 실무 주의: 반환 URL 은 만료되므로 즉시 저장, 비용·지연이 크므로 초안 생성 용도.
 */
@Service
class ImageGenService(private val imageModel: ImageModel) {

    /**
     * 프롬프트로 이미지를 생성하고, base64 응답이면 파일로 저장한 뒤 파일 경로를 반환한다.
     */
    fun generate(prompt: String): String? {
        log.info("[Image] generate - prompt='{}'", prompt)

        val res: ImageResponse? = null

        // getResult()는 @Nullable이라 확인하고, ImageGeneration.getOutput()은 non-null(JSpecify)이라 따로 확인하지 않는다
        checkNotNull(res?.result) { "Image generation failed. Check OpenAI image model access and request payload." }

        val imageUrl: String? = null
        val base64: String? = null

        if (imageUrl.isNullOrJavaBlank() && base64.isNullOrJavaBlank()) {
            error("Image generation response did not contain either URL or base64 data.")
        }

        if (imageUrl.isNullOrJavaBlank()) {
//            try {

//                log.info("[Image] base64 -> file saved: {}", target)
//            } catch (e: IOException) {
//                throw IllegalStateException("Failed to save generated image to file.", e)
//            }
        }

        log.info("[Image] 생성 완료: {}", imageUrl)
        return imageUrl
    }

    companion object {
        private val log = LoggerFactory.getLogger(ImageGenService::class.java)
    }
}

// Java String.isBlank()와 같은 공백 기준 (Kotlin isNullOrBlank()는 NBSP 등도 공백으로 본다)
private fun String?.isNullOrJavaBlank(): Boolean = this == null || all(Character::isWhitespace)
