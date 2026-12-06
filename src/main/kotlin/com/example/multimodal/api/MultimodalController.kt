package com.example.multimodal.api

import com.example.multimodal.service.AudioService
import com.example.multimodal.service.ImageGenService
import com.example.multimodal.service.VisionService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile

/**
 * Section 11 실습 API — 4개 모달 데모
 *
 *  GET  /api/image?prompt=...          이미지 생성 → URL
 *  POST /api/vision/describe (file)     이미지 설명
 *  POST /api/vision/receipt  (file)     영수증 → 구조화 객체 ★
 *  POST /api/stt             (file)     음성 → 텍스트
 *  GET  /api/tts?text=...               텍스트 → 음성(mp3)
 *
 * 모두 같은 패턴(주입받아 call)이라는 점을 강조한다. (교안 11장 1절)
 */
@RestController
class MultimodalController(
    private val imageGenService: ImageGenService,
    private val visionService: VisionService,
    private val audioService: AudioService,
) {

    @GetMapping("/api/image")
    fun generateImage(@RequestParam prompt: String): Map<String, Any>? = null

    @PostMapping("/api/vision/describe")
    fun describe(@RequestParam("file") file: MultipartFile): Map<String, Any>? = null

    @PostMapping("/api/vision/receipt")
    fun extractReceipt(@RequestParam("file") file: MultipartFile): VisionService.Receipt? = null

    @PostMapping("/api/stt")
    fun transcribe(@RequestParam("file") file: MultipartFile): Map<String, Any>? = null

    @GetMapping("/api/tts")
    fun tts(@RequestParam text: String): ResponseEntity<ByteArray>? = null
}
