package com.bologna.gps.company.orchestrator.domain.exceptions

sealed class DomainException(
    val messageKey: String,
    val args: Array<Any?> = emptyArray(),
    override val message: String = messageKey,
) : RuntimeException(message)

class WorkflowAlreadyExistsException(
    externalId: String,
) : DomainException(
        messageKey = "workflow.already.exists",
        args = arrayOf(externalId),
    )

class StepNotFoundException(
    stepId: Long,
) : DomainException(
        messageKey = "step.not.found",
        args = arrayOf(stepId),
    )

class StepContractNotFoundException(
    stepId: Long,
) : DomainException(
        messageKey = "step.contract.not.found",
        args = arrayOf(stepId),
    )

class StepAlreadyCompletedException(
    stepId: Long,
) : DomainException(
        messageKey = "step.already.completed",
        args = arrayOf(stepId),
    )

class StepParameterNotFoundException(
    area: String,
    eventType: String,
    product: String,
    variant: String?,
) : DomainException(
        messageKey = "step.parameter.not.found",
        args = arrayOf(area, eventType, product, variant),
    )

class StepStrategyNotFoundException(
    eventType: String,
) : DomainException(
        messageKey = "step.strategy.not.found",
        args = arrayOf(eventType),
    )

class SendMessageStrategyException(
    async: Boolean,
) : DomainException(
        messageKey = "send.message.strategy.not.found",
        args = arrayOf(async),
    )
