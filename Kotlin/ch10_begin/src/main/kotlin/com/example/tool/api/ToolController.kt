package com.example.tool.api

import com.example.tool.tools.OrderTools
import com.example.tool.tools.WeatherTools
import org.springframework.ai.chat.client.ChatClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Section 10 Part 1 실습 API — Tool Calling
 *
 *  GET /api/tool/ask       Tool 을 사용할 수 있는 ChatClient 에 질문
 *  GET /api/tool/ask-notool 비교용 — Tool 없이 답변 (실시간 정보 못 가져옴)
 *
 * 교안 10장 1절: LLM 은 "호출 요청"만 반환하고 실행은 우리 앱이 한다.
 *              LLM 호출이 2회 발생한다(판단 + 최종 생성).
 *
 * 응답 Map은 mapOf라 JSON 키가 선언 순서로 고정된다 (Java Map.of는 실행마다 순서가 다를 수 있음, 내용은 같음)
 */
@RestController
class ToolController(
    builder: ChatClient.Builder,
    weatherTools: WeatherTools,
    orderTools: OrderTools,
) {

    // 두 종류의 Tool 을 등록한 ChatClient
    private val toolChatClient: ChatClient = builder.clone()
        .defaultSystem(TOOL_SYSTEM_PROMPT)
        .defaultTools(weatherTools, orderTools)
        .build()

    // 비교용 — Tool 없음
    private val plainChatClient: ChatClient = builder.clone().build()

    @GetMapping("/api/tool/ask")
    fun ask(@RequestParam q: String): Map<String, Any> {
        val answer = toolChatClient.prompt().user(q).call().content()
        return mapOf("mode" to "WITH-TOOLS", "question" to q, "answer" to checkAnswer(answer))
    }

    @GetMapping("/api/tool/ask-notool")
    fun askWithoutTool(@RequestParam q: String): Map<String, Any> {
        val answer = plainChatClient.prompt().user(q).call().content()
        return mapOf("mode" to "NO-TOOLS", "question" to q, "answer" to checkAnswer(answer))
    }

    // Java의 Map.of는 null 값을 받지 않아 답변이 null이면 NPE(500)가 난다. 같은 동작을 위해 null이면 예외
    private fun checkAnswer(answer: String?): String = checkNotNull(answer) { "답변이 없습니다" }
}

// Java 텍스트 블록과 글자 단위로 같게: 공통 들여쓰기를 지우고 끝 줄바꿈을 붙인다
// ("사실만으로답하고"의 띄어쓰기 누락도 Java 프롬프트 그대로 둔다)
private val TOOL_SYSTEM_PROMPT = """
    너는 친절한 고객 지원 도우미다.
    날씨나 주문 조회가 필요하면 반드시 제공된 도구를 사용해라.
    도구가 반환한 사실만으로답하고, 추측해서 답변하지 마라.
    """.trimIndent() + "\n"
