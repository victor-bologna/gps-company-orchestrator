package com.bologna.gps.company.orchestrator.infraestructure.postgres.crud

import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepContractEntity
import org.springframework.data.repository.CrudRepository

interface StepContractCrudRepository : CrudRepository<StepContractEntity, Long> {
    fun findByStepId(stepId: Long): StepContractEntity?
}
