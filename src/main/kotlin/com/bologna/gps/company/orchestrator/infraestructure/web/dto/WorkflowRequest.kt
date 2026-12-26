package com.bologna.gps.company.orchestrator.infraestructure.web.dto

import com.bologna.gps.company.orchestrator.domain.enums.EventType
import tools.jackson.databind.JsonNode
import java.time.Clock
import java.time.Instant

data class WorkflowRequest(
    val externalId: String,
    val reprocess: Boolean = false,
    val area: String,
    val steps: List<StepRequest>,
    val createdAt: Instant,
    val receivedAt: Instant = Clock.systemUTC().instant(),
)

data class StepRequest(
    val stepOrder: Int,
    val async: Boolean,
    val eventType: EventType,
    val product: String,
    val variant: String? = null,
    val data: JsonNode,
)
