package com.bologna.gps.company.orchestrator.domain.repository

import com.bologna.gps.company.orchestrator.domain.workflow.StepContract

interface StepContractRepository {
    fun save(stepContract: StepContract): StepContract

    fun findById(id: Long): StepContract?

    fun findByStepId(stepId: Long): StepContract?
}
