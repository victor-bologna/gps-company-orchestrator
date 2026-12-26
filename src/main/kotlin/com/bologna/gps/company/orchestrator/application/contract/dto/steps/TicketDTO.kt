package com.bologna.gps.company.orchestrator.application.contract.dto.steps

import java.math.BigDecimal
import java.time.LocalDate

data class TicketInput(
    val ticketId: String,
    val amount: BigDecimal,
    val productCode: String,
    val settlementDate: LocalDate,
    val ticketDate: LocalDate? = null,
)

data class TicketAuxiliaryInfo(
    val ticketDate: LocalDate = LocalDate.now(),
)

data class TicketOutput(
    val ticketId: String,
    val amount: BigDecimal,
    val productCode: String,
    val settlementDate: LocalDate,
    val ticketDate: LocalDate,
)
