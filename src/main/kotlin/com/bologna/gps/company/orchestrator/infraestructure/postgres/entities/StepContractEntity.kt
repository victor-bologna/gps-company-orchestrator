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
@Table(name = "tb_step_contract")
data class StepContractEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val stepId: Long,
    @field:Convert(converter = ObjectMapperConfig::class)
    @field:Column(columnDefinition = "text")
    val inputStep: JsonNode,
    @field:Convert(converter = ObjectMapperConfig::class)
    @field:Column(columnDefinition = "text")
    var callback: JsonNode?,
    var callbackAt: Instant?,
)
