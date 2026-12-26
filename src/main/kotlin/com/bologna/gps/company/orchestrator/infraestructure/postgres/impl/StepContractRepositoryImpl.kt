package com.bologna.gps.company.orchestrator.infraestructure.postgres.impl

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.workflow.StepContract
import com.bologna.gps.company.orchestrator.infraestructure.postgres.crud.StepContractCrudRepository
import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepContractEntity
import org.springframework.stereotype.Repository
import tools.jackson.databind.ObjectMapper

@Repository
class StepContractRepositoryImpl(
    private val stepContractCrudRepository: StepContractCrudRepository,
    private val objectMapper: ObjectMapper,
) : StepContractRepository {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["stepContract"])
    override fun save(stepContract: StepContract): StepContract {
        val stepContractEntity = objectMapper.convertValue(stepContract, StepContractEntity::class.java)
        val savedEntity = stepContractCrudRepository.save(stepContractEntity)
        return objectMapper.convertValue(savedEntity, StepContract::class.java)
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["id"])
    override fun findById(id: Long): StepContract? {
        val stepContractEntity = stepContractCrudRepository.findById(id)
        return objectMapper.convertValue(stepContractEntity, StepContract::class.java)
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["stepId"])
    override fun findByStepId(stepId: Long): StepContract? {
        val stepContractEntity = stepContractCrudRepository.findByStepId(stepId)
        return objectMapper.convertValue(stepContractEntity, StepContract::class.java)
    }
}
