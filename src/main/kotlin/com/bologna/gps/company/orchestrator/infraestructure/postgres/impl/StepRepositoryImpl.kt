package com.bologna.gps.company.orchestrator.infraestructure.postgres.impl

import com.bologna.gps.company.orchestrator.domain.repository.StepRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Step
import com.bologna.gps.company.orchestrator.infraestructure.postgres.crud.StepCrudRepository
import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepEntity
import org.springframework.stereotype.Repository
import tools.jackson.databind.ObjectMapper

@Repository
class StepRepositoryImpl(
    private val stepCrudRepository: StepCrudRepository,
    private val objectMapper: ObjectMapper,
) : StepRepository {
    override fun save(step: Step): Step {
        val stepEntity = objectMapper.convertValue(step, StepEntity::class.java)
        val savedEntity = stepCrudRepository.save(stepEntity)
        return objectMapper.convertValue(savedEntity, Step::class.java)
    }

    override fun findById(stepId: Long): Step? {
        val stepEntity = stepCrudRepository.findById(stepId)
        return objectMapper.convertValue(stepEntity, Step::class.java)
    }

    override fun findByWorkflowId(workflowId: String): List<Step> {
        val stepEntities = stepCrudRepository.findByWorkflowId(workflowId)
        return stepEntities.map { objectMapper.convertValue(it, Step::class.java) }
    }

    override fun updateStep(step: Step): Step? {
        val stepEntity = objectMapper.convertValue(step, StepEntity::class.java)
        val updatedEntity = stepCrudRepository.save(stepEntity)
        return objectMapper.convertValue(updatedEntity, Step::class.java)
    }
}
