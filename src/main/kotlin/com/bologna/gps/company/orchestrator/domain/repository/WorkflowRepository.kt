package com.bologna.gps.company.orchestrator.domain.repository

import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.workflow.Workflow

interface WorkflowRepository {
    fun save(workflow: Workflow): Workflow

    fun findById(workflowId: String): Workflow?

    fun findByExternalId(externalId: String): Workflow?

    fun updateStatus(
        workflowId: String,
        status: EventStatus,
    ): Workflow?
}
