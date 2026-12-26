package com.bologna.gps.company.orchestrator.infraestructure.postgres.crud

import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepParameterEntity
import org.springframework.data.repository.CrudRepository

interface StepParameterCrudRepository : CrudRepository<StepParameterEntity, Long> {
    fun findByAreaAndEventTypeAndProductAndVariant(
        area: String,
        eventType: String,
        product: String,
        variant: String?,
    ): StepParameterEntity?
}
