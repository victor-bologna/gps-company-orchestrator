package com.bologna.gps.company.orchestrator.domain.service

import com.bologna.gps.company.orchestrator.application.contract.callback.StepCallback
import com.bologna.gps.company.orchestrator.application.contract.output.StepMessageOutput

interface SendMessage {
    fun execute(message: StepMessageOutput): StepCallback?
}
