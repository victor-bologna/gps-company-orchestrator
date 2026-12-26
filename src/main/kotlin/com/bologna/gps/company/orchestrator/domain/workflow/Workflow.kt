package com.bologna.gps.company.orchestrator.domain.workflow

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import java.time.Instant

data class Workflow(
    val id: Long? = null,
    val workflowId: String,
    val externalId: String,
    val area: String,
    var status: EventStatus,
    val createdAt: Instant,
    val receivedAt: Instant,
    val updatedAt: Instant,
)
