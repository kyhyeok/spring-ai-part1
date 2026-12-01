package com.example.rag.eval

import com.example.rag.tuning.TuningService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Section 8 실습 API
 *
 *  POST /api/tuning/ingest-all   청크 크기별(200/500/1000) 적재
 *  GET  /api/tuning/compare      청크 크기별 검색 결과 비교
 *  GET  /api/tuning/search       검색 파라미터 실험 (topK / threshold / filter)
 *  GET  /api/rag/ask             현재 설정으로 질의응답 (근거 포함)
 *  POST /api/eval/run            평가 세트 전체 실행 -> 리포트
 */
@RestController
class EvalController(
    private val tuningService: TuningService,
    private val ragService: RagService,
    private val evaluationService: EvaluationService,
) {

    // S6
    @PostMapping("/api/tuning/ingest-all")
    fun ingestAll(): Map<String, Any> = tuningService.ingestAll()

    // S6
    @GetMapping("/api/tuning/compare")
    fun compare(
        @RequestParam q: String,
        @RequestParam(defaultValue = "2") topK: Int,
    ): Map<String, Any> = tuningService.compare(q, topK)

    // S9
    @GetMapping("/api/tuning/search")
    fun search(
        @RequestParam q: String,
        @RequestParam(defaultValue = "4") topK: Int,
        @RequestParam(defaultValue = "0.0") threshold: Double,
        @RequestParam(required = false) chunkSize: Int?,
        @RequestParam(required = false) category: String?,
    ): Map<String, Any> = tuningService.search(q, topK, threshold, chunkSize, category)

    // S9
    @GetMapping("/api/rag/ask")
    fun ask(@RequestParam q: String): Map<String, Any> {
        val r = ragService.ask(q)
        // mapOf는 JSON 키가 선언 순서로 고정된다 (Java Map.of는 실행마다 순서가 다를 수 있음, 내용은 같음)
        return mapOf(
            "question" to r.question,
            // content()가 @Nullable — 답변이 null이면 Java Map.of처럼 500 (원인 메시지와 함께 실패)
            "answer" to checkNotNull(r.answer) { "LLM 답변(content)이 null입니다" },
            "evidenceCount" to r.evidences.size,
            "contextTokensApprox" to r.contextTokensApprox,
        )
    }

    // S10
    @PostMapping("/api/eval/run")
    fun runEvaluation(): EvaluationService.Report = evaluationService.run()
}
