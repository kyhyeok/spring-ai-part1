package com.example.expert.service

import org.slf4j.LoggerFactory
import org.springframework.ai.document.Document
import org.springframework.ai.transformer.splitter.TokenTextSplitter
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.beans.factory.annotation.Value
import org.springframework.core.io.Resource
import org.springframework.stereotype.Service
import java.io.IOException
import java.util.regex.Pattern

/** 도메인 문서(인스턴스 스펙·요금) 적재 */
@Service
class IngestionService(
    private val vectorStore: VectorStore,
    @param:Value("classpath:docs/cloud-instances.txt") private val specDoc: Resource,
) {

    fun ingest(): Map<String, Any> {
        val rawText = readAsString(specDoc)

        // ---------- 1) 문서의 논리적 구조(빈 줄)를 기준으로 1차 분할 ----------
        // "[gp-medium]" 같은 인스턴스 블록, "■ 요금 정책" 섹션 등이
        // 원본 문서에서 빈 줄로 구분되어 있으므로, 이 경계를 그대로 청크 경계로 사용한다.
        // -> 토큰 수 기준 고정 분할과 달리, 한 인스턴스의 스펙/요금/용도가 잘리지 않고 한 청크에 온전히 담긴다.
        // Java String.split과 같은 규칙: 끝의 빈 항목은 버린다 (Kotlin split은 남긴다)
        val blocks = BLANK_LINES.split(rawText)

        val chunks = mutableListOf<Document>()

        val fallbackSplitter = TokenTextSplitter.builder()
            .withChunkSize(350)
            .withMinChunkSizeChars(100)
            .withMinChunkLengthToEmbed(5)
            .withMaxNumChunks(10_000)
            .withKeepSeparator(true)
            .build()

        for (block in blocks) {
            // Java strip()과 같은 공백 기준 (Kotlin trim()은 NBSP 등도 지운다)
            val trimmed = block.trim(Character::isWhitespace)
            if (trimmed.isEmpty()) continue

            val blockDoc = Document(trimmed, metadata())

            if (trimmed.length <= MAX_BLOCK_CHARS) {
                // 블록 하나 = 청크 하나, 인스턴스 정보가 분리되지 않게 저장
                chunks += blockDoc
            } else {
                // 문서가 커져서 한 섹션이 지나치게 길어지는 경우를 대비한 안전장치
                chunks += fallbackSplitter.apply(listOf(blockDoc))
            }
        }

        // 적재
        vectorStore.add(chunks)

        log.info("적재 완료: 원본 1건 -> 블록 {}건 -> 청크 {}건", blocks.size, chunks.size)
        // mapOf는 JSON 키가 선언 순서로 고정된다 (Java Map.of는 실행마다 순서가 다를 수 있음, 내용은 같음)
        return mapOf("documents" to 1, "chunks" to chunks.size)
    }

    private fun metadata(): Map<String, Any> = mapOf(
        "source" to "cloud-instances.txt",
        "category" to "인프라스펙",
        "updated" to "2025-11-01",
    )

    private fun readAsString(resource: Resource): String =
        try {
            resource.getContentAsString(Charsets.UTF_8)
        } catch (e: IOException) {
            throw IllegalStateException("문서를 읽는 중 오류가 발생했습니다: $resource", e)
        }

    companion object {
        private val log = LoggerFactory.getLogger(IngestionService::class.java)

        /** 이 길이(문자 수)를 넘는 블록만 TokenTextSplitter 로 추가 분할한다. */
        private const val MAX_BLOCK_CHARS = 800
    }
}

private val BLANK_LINES: Pattern = Pattern.compile("\\r?\\n\\s*\\r?\\n+")
