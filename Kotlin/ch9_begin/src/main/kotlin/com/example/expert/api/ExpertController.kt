package com.example.expert.api

import com.example.expert.domain.ExpertResponse
import com.example.expert.domain.Requirement
import com.example.expert.service.AiExpertService
import com.example.expert.service.IngestionService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Section 9 실습 API
 *
 *  POST /api/expert/ingest      인스턴스 스펙·요금 문서 적재
 *  POST /api/expert/recommend   구조화 판정 + 근거 + HITL 라우팅
 */
@RestController
@RequestMapping("/api/expert")
class ExpertController(
    private val ingestionService: IngestionService,
    private val aiExpertService: AiExpertService,
) {

    @PostMapping("/ingest")
    fun ingest(): Map<String, Any> = ingestionService.ingest()

    @PostMapping("/recommend")
    fun recommend(@RequestBody requirement: Requirement): ExpertResponse = aiExpertService.recommend(requirement)
}
