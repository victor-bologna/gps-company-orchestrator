package com.bologna.gps.company.orchestrator.infraestructure.postgres.impl

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.repository.WorkflowRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Workflow
import com.bologna.gps.company.orchestrator.infraestructure.postgres.crud.WorkflowCrudRepository
import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.WorkflowEntity
import org.springframework.stereotype.Repository
import tools.jackson.databind.ObjectMapper

@Repository
class WorkflowRepositoryImpl(
    private val workflowCrudRepository: WorkflowCrudRepository,
    private val objectMapper: ObjectMapper,
) : WorkflowRepository {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["workflow"])
    override fun save(workflow: Workflow): Workflow {
        val workflowEntity = objectMapper.convertValue(workflow, WorkflowEntity::class.java)
        val savedEntity = workflowCrudRepository.save(workflowEntity)
        return objectMapper.convertValue(savedEntity, Workflow::class.java)
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["workflowId"])
    override fun findById(workflowId: String): Workflow? {
        val workflowEntity = workflowCrudRepository.findByWorkflowId(workflowId)
        return workflowEntity?.let { objectMapper.convertValue(it, Workflow::class.java) }
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["externalId"])
    override fun findByExternalId(externalId: String): Workflow? {
        val workflowEntity = workflowCrudRepository.findByExternalId(externalId)
        return workflowEntity?.let { objectMapper.convertValue(it, Workflow::class.java) }
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["ALL"])
    override fun updateStatus(
        workflowId: String,
        status: EventStatus,
    ): Workflow? {
        val workflowEntity = workflowCrudRepository.findByWorkflowId(workflowId)
        return workflowEntity?.let { workflowEntity ->
            workflowEntity.status = status.name
            val updatedEntity = workflowCrudRepository.save(workflowEntity)
            objectMapper.convertValue(updatedEntity, Workflow::class.java)
        }
    }
}
