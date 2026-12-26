package com.bologna.gps.company.orchestrator.infraestructure.postgres.crud

import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.WorkflowEntity
import org.springframework.data.repository.CrudRepository

interface WorkflowCrudRepository : CrudRepository<WorkflowEntity, Long> {
    fun findByWorkflowId(workflowId: String): WorkflowEntity?

    fun findByExternalId(externalId: String): WorkflowEntity?
}
