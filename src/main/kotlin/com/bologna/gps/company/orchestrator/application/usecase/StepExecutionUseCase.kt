package com.bologna.gps.company.orchestrator.application.usecase

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.application.contract.output.StepMessageOutput
import com.bologna.gps.company.orchestrator.application.contract.output.StepOutput
import com.bologna.gps.company.orchestrator.application.contract.output.StepOutputHeader
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.exceptions.StepParameterNotFoundException
import com.bologna.gps.company.orchestrator.domain.parameters.StepParameter
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepParameterRepository
import com.bologna.gps.company.orchestrator.domain.workflow.Step
import com.bologna.gps.company.orchestrator.domain.workflow.Workflow
import tools.jackson.databind.JsonNode
import tools.jackson.databind.ObjectMapper

abstract class StepExecutionUseCase<Input, AuxiliaryInfo, Output>(
    private val stepParameterRepository: StepParameterRepository,
    private val stepContractRepository: StepContractRepository,
    private val objectMapper: ObjectMapper,
    private val inputClass: Class<Input>,
    private val auxiliaryInfoClass: Class<AuxiliaryInfo>,
) {
    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["step", "workflow"])
    open fun execute(
        step: Step,
        workflow: Workflow,
    ): StepMessageOutput {
        val stepContract = stepContractRepository.findByStepId(step.id!!)!!
        val stepParameter = getStepParameter(step, workflow.area)
        val stepOutput =
            buildOutputPayload(
                step = step,
                workflow = workflow,
                inputStep = stepContract.inputStep,
                auxiliaryInfoNode = stepParameter.auxiliaryInfo,
            )

        val stepHeader = buildStepHeader(step, workflow)
        return StepMessageOutput(stepOutput, stepHeader)
    }

    private fun getStepParameter(
        step: Step,
        area: String,
    ): StepParameter =
        stepParameterRepository.getStepParameter(
            area = area,
            eventType = step.eventType,
            product = step.product,
            variant = step.variant,
        ) ?: throw StepParameterNotFoundException(
            area = area,
            eventType = step.eventType.name,
            product = step.product,
            variant = step.variant,
        )

    private fun buildOutputPayload(
        step: Step,
        workflow: Workflow,
        inputStep: JsonNode,
        auxiliaryInfoNode: JsonNode,
    ): StepOutput {
        val input = objectMapper.treeToValue(inputStep, inputClass)
        val auxiliaryInfo = objectMapper.treeToValue(auxiliaryInfoNode, auxiliaryInfoClass)
        val dataOutput = buildDataOutput(input, auxiliaryInfo)
        return StepOutput(
            stepId = step.id,
            externalId = workflow.externalId,
            workflowId = step.workflowId,
            area = workflow.area,
            eventType = step.eventType,
            product = step.product,
            variant = step.variant,
            dataOutput = objectMapper.valueToTree(dataOutput),
        )
    }

    private fun buildStepHeader(
        step: Step,
        workflow: Workflow,
    ): StepOutputHeader =
        StepOutputHeader(
            area = workflow.area,
            eventType = step.eventType,
            product = step.product,
            variant = step.variant,
        )

    abstract fun findStepOperation(eventType: EventType): Boolean

    abstract fun buildDataOutput(
        input: Input,
        auxiliaryInfo: AuxiliaryInfo,
    ): Output
}
