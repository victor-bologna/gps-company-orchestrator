package com.bologna.gps.company.orchestrator.infraestructure.postgres.entities

import com.bologna.gps.company.orchestrator.application.config.ObjectMapperConfig
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import tools.jackson.databind.JsonNode
import java.time.Instant

@Entity
@Table(name = "tb_step_parameter")
data class StepParameterEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val area: String,
    val eventType: String,
    val product: String,
    val variant: String?,
    @field:Convert(converter = ObjectMapperConfig::class)
    @field:Column(columnDefinition = "text")
    val auxiliaryInfo: JsonNode,
    val createdAt: Instant,
    val updatedAt: Instant,
)
