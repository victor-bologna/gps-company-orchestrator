package com.bologna.gps.company.orchestrator.application.contract.callback

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import tools.jackson.databind.JsonNode
import java.time.Clock
import java.time.Instant

data class StepCallback(
    val stepId: Long,
    val workflowId: String,
    val status: EventStatus,
    val result: JsonNode? = null,
    val error: StepError? = null,
    val createdAt: Instant,
    val receivedAt: Instant = Clock.systemUTC().instant(),
)

data class StepError(
    val code: String,
    val message: String,
    val retryable: Boolean = true,
)
