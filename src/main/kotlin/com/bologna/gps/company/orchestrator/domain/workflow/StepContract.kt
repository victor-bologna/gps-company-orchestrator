package com.bologna.gps.company.orchestrator.domain.workflow

import tools.jackson.databind.JsonNode
import java.time.Instant

data class StepContract(
    val id: Long? = null,
    val stepId: Long,
    val inputStep: JsonNode,
    var callback: JsonNode? = null,
    var callbackAt: Instant? = null,
)
