package com.bologna.gps.company.orchestrator.application.usecase

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.application.contract.callback.StepCallback
import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.exceptions.StepAlreadyCompletedException
import com.bologna.gps.company.orchestrator.domain.exceptions.StepContractNotFoundException
import com.bologna.gps.company.orchestrator.domain.exceptions.StepNotFoundException
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Step
import com.bologna.gps.company.orchestrator.domain.workflow.StepContract
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class StepCallbackUseCase(
    private val stepRepository: StepRepository,
    private val stepContractRepository: StepContractRepository,
    private val objectMapper: ObjectMapper,
) {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["stepCallback"])
    fun execute(stepCallback: StepCallback): Step {
        val stepList =
            stepRepository.findByWorkflowId(stepCallback.workflowId).ifEmpty {
                throw StepNotFoundException(stepCallback.stepId)
            }

        var step =
            stepList.find { it.id == stepCallback.stepId }
                ?: throw StepNotFoundException(stepCallback.stepId)

        validateStep(step, stepCallback)

        val stepContract =
            stepContractRepository.findByStepId(step.id!!)
                ?: throw StepContractNotFoundException(stepCallback.stepId)

        step = updateStep(step, stepCallback)
        updateStepContract(stepContract, stepCallback)

        return step
    }

    private fun validateStep(
        step: Step,
        stepCallback: StepCallback,
    ) {
        if (step.status == EventStatus.COMPLETED) {
            throw StepAlreadyCompletedException(stepCallback.stepId)
        }
    }

    private fun updateStep(
        step: Step,
        stepCallback: StepCallback,
    ): Step {
        step.status = stepCallback.status
        return stepRepository.save(step)
    }

    private fun updateStepContract(
        stepContract: StepContract,
        stepCallback: StepCallback,
    ) {
        stepContract.callback = stepCallback.result ?: objectMapper.valueToTree(stepCallback.error)
        stepContract.callbackAt = stepCallback.receivedAt
        stepContractRepository.save(stepContract)
    }
}
