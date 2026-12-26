package com.bologna.gps.company.orchestrator.application.contract.dto.steps

import java.math.BigDecimal

data class FinanceInput(
    val amount: BigDecimal,
    val creditParty: Party? = null,
    val debitParty: Party? = null,
    val transactionCode: String? = null,
    val currency: String? = null,
)

data class FinanceAuxiliaryInfo(
    val creditParty: Party? = null,
    val debitParty: Party? = null,
    val transactionCode: String? = null,
    val currency: String? = null,
)

data class Party(
    val documentId: String,
    val checkingAccount: String,
    val ispb: String,
)

data class FinanceOutput(
    val amount: BigDecimal,
    val creditParty: Party,
    val debitParty: Party,
    val transactionCode: String,
    val currency: String,
)
