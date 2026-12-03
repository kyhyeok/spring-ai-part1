package com.example.expert.domain

/** 사용자 요구사항 (판단 시스템의 입력) */
data class Requirement(
    val vcpu: Int,
    val memGb: Int,
    val budget: Int,        // 월 예산 (USD)
    val workload: String,   // 워크로드 설명
) {
    // Java formatted()와 같은 String.format — %d의 숫자 표기가 기본 로캘을 따르는 것까지 같다
    fun describe(): String =
        "vCPU %d개, 메모리 %dGB, 월 비용 %d USD, 용도: %s".format(vcpu, memGb, budget, workload)
}
