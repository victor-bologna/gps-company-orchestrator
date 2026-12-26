package com.bologna.gps.company.orchestrator.application.contract.output

import com.bologna.gps.company.orchestrator.domain.enums.EventType
import tools.jackson.databind.JsonNode
import java.time.Clock
import java.time.Instant

data class StepMessageOutput(
    val stepOutput: StepOutput,
    val stepHeader: StepOutputHeader,
)

data class StepOutput(
    val stepId: Long? = null,
    val externalId: String,
    val workflowId: String,
    val area: String,
    val eventType: EventType,
    val product: String,
    val variant: String? = null,
    val dataOutput: JsonNode,
    val sentAt: Instant = Clock.systemUTC().instant(),
)

data class StepOutputHeader(
    val area: String,
    val eventType: EventType,
    val product: String,
    val variant: String? = null,
)
