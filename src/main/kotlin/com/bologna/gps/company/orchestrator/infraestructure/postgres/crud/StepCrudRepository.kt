package com.bologna.gps.company.orchestrator.infraestructure.postgres.crud

import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepEntity
import org.springframework.data.repository.CrudRepository

interface StepCrudRepository : CrudRepository<StepEntity, Long> {
    fun findByWorkflowId(workflowId: String): List<StepEntity>
}
