package com.bologna.gps.company.orchestrator.infraestructure.postgres.entities

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "tb_step")
data class StepEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val workflowId: String,
    val stepOrder: Int,
    val async: Boolean,
    val eventType: String,
    val product: String,
    val variant: String?,
    var status: String,
    val createdAt: Instant,
    val sentAt: Instant? = null,
    val updatedAt: Instant,
)
