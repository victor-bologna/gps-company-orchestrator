package com.bologna.gps.company.orchestrator.application.usecase.impl

import com.bologna.gps.company.orchestrator.application.contract.dto.steps.TicketAuxiliaryInfo
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.TicketInput
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.TicketOutput
import com.bologna.gps.company.orchestrator.application.usecase.StepExecutionUseCase
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepParameterRepository
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class TicketStepUseCase(
    stepParameterRepository: StepParameterRepository,
    stepContractRepository: StepContractRepository,
    objectMapper: ObjectMapper,
) : StepExecutionUseCase<TicketInput, TicketAuxiliaryInfo, TicketOutput>(
        stepParameterRepository = stepParameterRepository,
        stepContractRepository = stepContractRepository,
        objectMapper = objectMapper,
        inputClass = TicketInput::class.java,
        auxiliaryInfoClass = TicketAuxiliaryInfo::class.java,
    ) {
    override fun findStepOperation(eventType: EventType): Boolean = eventType == EventType.TICKET

    override fun buildDataOutput(
        input: TicketInput,
        auxiliaryInfo: TicketAuxiliaryInfo,
    ): TicketOutput {
        val ticketDate = input.ticketDate ?: auxiliaryInfo.ticketDate
        return TicketOutput(
            ticketId = input.ticketId,
            amount = input.amount,
            productCode = input.productCode,
            settlementDate = input.settlementDate,
            ticketDate = ticketDate,
        )
    }
}
