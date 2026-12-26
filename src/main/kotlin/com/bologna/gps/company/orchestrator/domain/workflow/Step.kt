package com.bologna.gps.company.orchestrator.domain.workflow

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import java.time.Clock
import java.time.Instant

data class Step(
    val id: Long? = null,
    val workflowId: String,
    val stepOrder: Int,
    val async: Boolean,
    val eventType: EventType,
    val product: String,
    val variant: String? = null,
    var status: EventStatus,
    val createdAt: Instant = Clock.systemUTC().instant(),
    val sentAt: Instant? = null,
    val updatedAt: Instant,
)
