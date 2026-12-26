package com.bologna.gps.company.orchestrator.domain.enums

enum class EventStatus {
    NOT_STARTED,
    IN_PROGRESS,
    COMPLETED,
    BUSINESS_ERROR,
    SYSTEM_ERROR,
}

fun EventStatus.isError(): Boolean {
    return this == EventStatus.BUSINESS_ERROR || this == EventStatus.SYSTEM_ERROR
}