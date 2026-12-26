package com.bologna.gps.company.orchestrator.infraestructure.web.dto

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import tools.jackson.databind.JsonNode
import java.time.Clock
import java.time.Instant

data class WorkflowResponse(
    val workflowOutputHeader: Map<String, String?>,
    val workflowOutputBody: WorkflowOutputBody,
)

data class WorkflowOutputBody(
    val externalId: String,
    val workflowId: String,
    val status: EventStatus,
    val stepList: List<StepResponse>,
    val createdAt: Instant,
    val receivedAt: Instant,
    val completedAt: Instant = Clock.systemUTC().instant(),
)

data class StepResponse(
    val stepId: Long,
    val stepOrder: Int,
    val workflowId: String,
    val status: EventStatus,
    val async: Boolean,
    val eventType: EventType,
    val product: String,
    val variant: String? = null,
    val data: JsonNode,
    val callback: JsonNode? = null,
    val createdAt: Instant,
    val receivedAt: Instant? = Clock.systemUTC().instant(),
)
