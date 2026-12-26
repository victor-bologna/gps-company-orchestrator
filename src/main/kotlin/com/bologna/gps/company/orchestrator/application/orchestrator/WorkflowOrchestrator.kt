package com.bologna.gps.company.orchestrator.application.orchestrator

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.application.contract.output.StepMessageOutput
import com.bologna.gps.company.orchestrator.application.strategy.SendMessageStrategy
import com.bologna.gps.company.orchestrator.application.strategy.StepStrategy
import com.bologna.gps.company.orchestrator.application.usecase.StepCallbackUseCase
import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.enums.isError
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepRepository
import com.bologna.gps.company.orchestrator.domain.repository.WorkflowRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Step
import com.bologna.gps.company.orchestrator.domain.workflow.Workflow
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.StepResponse
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.WorkflowOutputBody
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.WorkflowResponse
import org.springframework.stereotype.Service

@Service
class WorkflowOrchestrator(
    private val workflowRepository: WorkflowRepository,
    private val stepRepository: StepRepository,
    private val stepContractRepository: StepContractRepository,
    private val stepStrategy: StepStrategy,
    private val sendMessageStrategy: SendMessageStrategy,
    private val stepCallbackUseCase: StepCallbackUseCase,
) {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["workflow"])
    fun execute(workflow: Workflow): WorkflowResponse {
        val workflow = workflow
        var nextStep = findNextStep(workflow.workflowId)

        nextStep?.let {
            if (nextStep.status.isError()) {
                finishWorkflow(nextStep.status, workflow)
                return buildWorkflowResponse(workflow)
            }
            val stepMessageOutput = buildNextStep(nextStep, workflow)
            nextStep =
                stepRepository.save(
                    nextStep.copy(
                        status = EventStatus.IN_PROGRESS,
                        sentAt = stepMessageOutput.stepOutput.sentAt,
                    ),
                )
            val stepCallback = sendMessageStrategy.setTypeOfMessage(nextStep.async).execute(stepMessageOutput)

            stepCallback?.let {
                stepCallbackUseCase.execute(stepCallback)
                return execute(workflow)
            }
        } ?: run {
            finishWorkflow(EventStatus.COMPLETED, workflow)
            return buildWorkflowResponse(workflow)
        }
    }

    private fun findNextStep(workflowId: String): Step? {
        val stepList = stepRepository.findByWorkflowId(workflowId)
        return stepList.sortedBy { it.stepOrder }.firstOrNull { it.status == EventStatus.NOT_STARTED }
    }

    private fun buildNextStep(
        nextStep: Step,
        workflow: Workflow,
    ): StepMessageOutput = stepStrategy.findStepUseCaseByEventType(nextStep.eventType).execute(nextStep, workflow)

    private fun finishWorkflow(
        status: EventStatus,
        workflow: Workflow,
    ): Workflow {
        workflow.status = status
        return workflowRepository.save(workflow)
    }

    private fun buildWorkflowResponse(workflow: Workflow): WorkflowResponse {
        val workflowResponseHeader =
            mapOf(
                "area" to workflow.area,
            )
        val stepList =
            stepRepository.findByWorkflowId(workflow.workflowId).map { step ->
                buildStepList(step)
            }
        val workflowResponseBody =
            WorkflowOutputBody(
                externalId = workflow.externalId,
                workflowId = workflow.workflowId,
                status = workflow.status,
                stepList = stepList,
                createdAt = workflow.createdAt,
                receivedAt = workflow.receivedAt,
            )
        return WorkflowResponse(workflowResponseHeader, workflowResponseBody)
    }

    private fun buildStepList(step: Step): StepResponse {
        val stepId = step.id!!
        val stepInformation = stepContractRepository.findById(stepId)!!
        return StepResponse(
            stepId = stepId,
            stepOrder = step.stepOrder,
            workflowId = step.workflowId,
            status = step.status,
            async = step.async,
            eventType = step.eventType,
            product = step.product,
            variant = step.variant,
            data = stepInformation.inputStep,
            callback = stepInformation.callback,
            createdAt = step.createdAt,
            receivedAt = stepInformation.callbackAt,
        )
    }
}
