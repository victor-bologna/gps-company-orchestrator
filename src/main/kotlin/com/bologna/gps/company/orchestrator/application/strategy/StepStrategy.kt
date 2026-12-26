package com.bologna.gps.company.orchestrator.application.strategy

import com.bologna.gps.company.orchestrator.application.usecase.StepExecutionUseCase
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.exceptions.StepStrategyNotFoundException
import org.springframework.stereotype.Component

@Component
class StepStrategy(
    private val stepUseCases: List<StepExecutionUseCase<*, *, *>>
) {
    fun findStepUseCaseByEventType(eventType: EventType): StepExecutionUseCase<*, *, *> {
        return stepUseCases.firstOrNull { it.findStepOperation(eventType) }
            ?: throw StepStrategyNotFoundException(eventType.name)
    }
}