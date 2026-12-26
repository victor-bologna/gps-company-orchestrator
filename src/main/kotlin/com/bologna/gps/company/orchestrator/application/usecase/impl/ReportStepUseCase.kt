package com.bologna.gps.company.orchestrator.application.usecase.impl

import com.bologna.gps.company.orchestrator.application.contract.dto.steps.ReportAuxiliaryInfo
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.ReportInput
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.ReportOutput
import com.bologna.gps.company.orchestrator.application.usecase.StepExecutionUseCase
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepParameterRepository
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class ReportStepUseCase(
    stepParameterRepository: StepParameterRepository,
    stepContractRepository: StepContractRepository,
    objectMapper: ObjectMapper,
) : StepExecutionUseCase<ReportInput, ReportAuxiliaryInfo, ReportOutput>(
        stepParameterRepository = stepParameterRepository,
        stepContractRepository = stepContractRepository,
        objectMapper = objectMapper,
        inputClass = ReportInput::class.java,
        auxiliaryInfoClass = ReportAuxiliaryInfo::class.java,
    ) {
    override fun findStepOperation(eventType: EventType): Boolean = eventType == EventType.REPORT

    override fun buildDataOutput(
        input: ReportInput,
        auxiliaryInfo: ReportAuxiliaryInfo,
    ): ReportOutput {
        val isHistorical = input.isHistorical ?: auxiliaryInfo.isHistorical
        val reportType = input.reportType ?: auxiliaryInfo.reportType
        return ReportOutput(
            clientId = input.clientId,
            reportId = input.reportId,
            fleetId = input.fleetId,
            vehicleId = input.vehicleId,
            driverId = input.driverId,
            period = input.period,
            isHistorical = isHistorical,
            reportType = reportType,
        )
    }
}
