package com.bologna.gps.company.orchestrator.infraestructure.postgres.entities

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "tb_workflow")
data class WorkflowEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val workflowId: String,
    val externalId: String,
    val area: String,
    var status: String,
    val createdAt: Instant,
    val receivedAt: Instant,
    val updatedAt: Instant,
)
