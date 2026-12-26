package com.bologna.gps.company.orchestrator.domain.repository

import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.parameters.StepParameter

interface StepParameterRepository {
    fun save(stepParameter: StepParameter): StepParameter

    fun getStepParameter(
        area: String,
        eventType: EventType,
        product: String,
        variant: String?,
    ): StepParameter?

    fun updateStepParameter(stepParameter: StepParameter): StepParameter?
}
