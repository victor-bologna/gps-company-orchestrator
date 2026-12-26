package com.bologna.gps.company.orchestrator.application.usecase

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.exceptions.WorkflowAlreadyExistsException
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepRepository
import com.bologna.gps.company.orchestrator.domain.repository.WorkflowRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Step
import com.bologna.gps.company.orchestrator.domain.workflow.StepContract
import com.bologna.gps.company.orchestrator.domain.workflow.Workflow
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.WorkflowRequest
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class StartWorkflowUseCase(
    private val workflowRepository: WorkflowRepository,
    private val stepRepository: StepRepository,
    private val stepContractRepository: StepContractRepository,
) {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["workflowRequest"])
    fun execute(workflowRequest: WorkflowRequest): Workflow {
        validateWorkflowRequest(workflowRequest)
        val workflow = saveWorkflow(workflowRequest)
        saveAllSteps(workflow, workflowRequest)
        return workflow
    }

    private fun validateWorkflowRequest(workflowRequest: WorkflowRequest) {
        if (!workflowRequest.reprocess && workflowRepository.findByExternalId(workflowRequest.externalId) != null) {
            throw WorkflowAlreadyExistsException(workflowRequest.externalId)
        }
    }

    private fun saveWorkflow(workflowRequest: WorkflowRequest): Workflow {
        val workflow =
            Workflow(
                workflowId = if (workflowRequest.reprocess.not()) workflowRequest.externalId else UUID.randomUUID().toString(),
                externalId = workflowRequest.externalId,
                area = workflowRequest.area,
                status = EventStatus.IN_PROGRESS,
                createdAt = workflowRequest.createdAt,
                receivedAt = workflowRequest.receivedAt,
                updatedAt = workflowRequest.receivedAt,
            )
        return workflowRepository.save(workflow)
    }

    private fun saveAllSteps(
        workflow: Workflow,
        workflowRequest: WorkflowRequest,
    ) {
        workflowRequest.steps.forEach { stepRequest ->
            var step =
                Step(
                    workflowId = workflow.workflowId,
                    stepOrder = stepRequest.stepOrder,
                    async = stepRequest.async,
                    eventType = stepRequest.eventType,
                    product = stepRequest.product,
                    variant = stepRequest.variant,
                    status = EventStatus.NOT_STARTED,
                    createdAt = workflowRequest.createdAt,
                    updatedAt = workflowRequest.receivedAt,
                )
            step = stepRepository.save(step)

            val stepContract =
                StepContract(
                    stepId = step.id!!,
                    inputStep = stepRequest.data,
                )
            stepContractRepository.save(stepContract)
        }
    }
}
