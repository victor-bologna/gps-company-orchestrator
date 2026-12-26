package com.bologna.gps.company.orchestrator.infraestructure.postgres.impl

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
    override fun save(stepContract: StepContract): StepContract {
        val stepContractEntity = objectMapper.convertValue(stepContract, StepContractEntity::class.java)
        val savedEntity = stepContractCrudRepository.save(stepContractEntity)
        return objectMapper.convertValue(savedEntity, StepContract::class.java)
    }

    override fun findById(id: Long): StepContract? {
        val stepContractEntity = stepContractCrudRepository.findById(id)
        return objectMapper.convertValue(stepContractEntity, StepContract::class.java)
    }

    override fun findByStepId(stepId: Long): StepContract? {
        val stepContractEntity = stepContractCrudRepository.findByStepId(stepId)
        return objectMapper.convertValue(stepContractEntity, StepContract::class.java)
    }
}
