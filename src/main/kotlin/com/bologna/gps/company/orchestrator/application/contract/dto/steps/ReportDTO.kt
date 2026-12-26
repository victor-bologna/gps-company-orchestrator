package com.bologna.gps.company.orchestrator.application.contract.dto.steps

import java.util.UUID

data class ReportInput(
    val clientId: UUID,
    val reportId: String,
    val fleetId: String,
    val vehicleId: String,
    val driverId: String,
    val period: String,
    val isHistorical: Boolean? = null,
    val reportType: String? = null,
)

data class ReportAuxiliaryInfo(
    val reportType: String = "PDF",
    val isHistorical: Boolean = false,
)

data class ReportOutput(
    val clientId: UUID,
    val reportId: String,
    val fleetId: String,
    val vehicleId: String,
    val driverId: String,
    val period: String,
    val isHistorical: Boolean,
    val reportType: String,
)
