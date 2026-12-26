package com.bologna.gps.company.orchestrator.application.usecase.impl

import com.bologna.gps.company.orchestrator.application.contract.dto.steps.FinanceAuxiliaryInfo
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.FinanceInput
import com.bologna.gps.company.orchestrator.application.contract.dto.steps.FinanceOutput
import com.bologna.gps.company.orchestrator.application.usecase.StepExecutionUseCase
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.repository.StepContractRepository
import com.bologna.gps.company.orchestrator.domain.repository.StepParameterRepository
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class FinanceStepUseCase(
    stepParameterRepository: StepParameterRepository,
    stepContractRepository: StepContractRepository,
    objectMapper: ObjectMapper,
) : StepExecutionUseCase<FinanceInput, FinanceAuxiliaryInfo, FinanceOutput>(
        stepParameterRepository = stepParameterRepository,
        stepContractRepository = stepContractRepository,
        objectMapper = objectMapper,
        inputClass = FinanceInput::class.java,
        auxiliaryInfoClass = FinanceAuxiliaryInfo::class.java,
    ) {
    override fun findStepOperation(eventType: EventType): Boolean = eventType == EventType.FINANCE

    override fun buildDataOutput(
        input: FinanceInput,
        auxiliaryInfo: FinanceAuxiliaryInfo,
    ): FinanceOutput {
        val creditParty = requireNotNull(auxiliaryInfo.creditParty ?: input.creditParty) { "creditParty is required" }
        val debitParty = requireNotNull(auxiliaryInfo.debitParty ?: input.debitParty) { "debitParty is required" }
        val transactionCode = requireNotNull(auxiliaryInfo.transactionCode ?: input.transactionCode) { "transactionCode is required" }
        val currency = requireNotNull(auxiliaryInfo.currency ?: input.currency) { "currency is required" }
        return FinanceOutput(
            amount = input.amount,
            creditParty = creditParty,
            debitParty = debitParty,
            transactionCode = transactionCode,
            currency = currency,
        )
    }
}
