package com.bologna.gps.company.orchestrator.domain.parameters

import com.bologna.gps.company.orchestrator.domain.enums.EventType
import tools.jackson.databind.JsonNode
import java.time.Instant

data class StepParameter(
    val id: Long? = null,
    val area: String,
    val eventType: EventType,
    val product: String,
    val variant: String?,
    val auxiliaryInfo: JsonNode,
    val createdAt: Instant,
    val updatedAt: Instant,
)
