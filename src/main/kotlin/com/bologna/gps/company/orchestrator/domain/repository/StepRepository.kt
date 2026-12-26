package com.bologna.gps.company.orchestrator.domain.repository

import com.bologna.gps.company.orchestrator.domain.workflow.Step

interface StepRepository {
    fun save(step: Step): Step

    fun findById(stepId: Long): Step?

    fun findByWorkflowId(workflowId: String): List<Step>

    fun updateStep(step: Step): Step?
}
