package com.example.tool.api

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.beans.factory.ObjectProvider
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Section 10 Part 2 실습 API — MCP 클라이언트
 *
 *  GET /api/mcp/ask   MCP 서버가 제공하는 도구를 사용해 질문에 답한다
 *
 * 교안 10장 7절: 우리가 작성한 도구 코드는 0줄이다. @Tool 은 코드를 쓰지만 MCP 는 설정을 쓴다.
 *
 * ※ MCP_ENABLED=true 이고 Node.js(npx) 가 설치되어 있어야 동작한다.
 *   MCP 를 쓰지 않으면 ToolCallbackProvider 빈이 없을 수 있으므로 ObjectProvider 로 선택 주입한다.
 *
 * 응답 Map은 mapOf라 JSON 키가 선언 순서로 고정된다 (Java Map.of는 실행마다 순서가 다를 수 있음, 내용은 같음)
 */
@RestController
class McpController(
    private val builder: ChatClient.Builder,
    // spring-ai-starter-mcp-client 가 활성화되면 ToolCallbackProvider 빈이 등록된다.
    private val mcpToolProvider: ObjectProvider<ToolCallbackProvider>,
) {

    @GetMapping("/api/mcp/ask")
    fun ask(@RequestParam q: String): Map<String, Any> {
        val mcpTools = mcpToolProvider.getIfAvailable()
            ?: return mapOf("question" to q, "note" to MCP_UNAVAILABLE_NOTE)

        // MCP 서버가 제공하는 도구 이름을 표준 출력으로 확인
        mcpTools.toolCallbacks.forEachIndexed { i, toolCallback ->
            println("---------------")
            println("$i) ${toolCallback.toolDefinition.name()}")
        }

        val chatClient = builder.clone()
            .defaultTools(mcpTools)
            .build()

        val answer = chatClient.prompt().user(q).call().content()
        return mapOf("mode" to "MCP", "question" to q, "answer" to checkAnswer(answer))
    }

    // Java의 Map.of는 null 값을 받지 않아 답변이 null이면 NPE(500)가 난다. 같은 동작을 위해 null이면 예외
    private fun checkAnswer(answer: String?): String = checkNotNull(answer) { "답변이 없습니다" }
}

// 응답에 그대로 나가는 문구라 쉼표 위치까지 Java와 같게 둔다
private const val MCP_UNAVAILABLE_NOTE =
    "MCP 도구를 찾을 수 없습니다. MCP_ENABLED=true와 Node.js(npx)가 설치되어 있는지, 확인해 보시기 바랍니다."
