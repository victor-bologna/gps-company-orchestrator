package com.bologna.gps.company.orchestrator.infraestructure.messaging.producer

import com.bologna.gps.company.orchestrator.application.contract.callback.StepCallback
import com.bologna.gps.company.orchestrator.application.contract.output.StepMessageOutput
import com.bologna.gps.company.orchestrator.domain.enums.EventStatus
import com.bologna.gps.company.orchestrator.domain.service.SendMessage
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper
import java.time.Clock

@Component
class SnsSender : SendMessage {
    override fun execute(message: StepMessageOutput): StepCallback? {
        // TODO: Implement SNS sending logic here
        return StepCallback(
            stepId = message.stepOutput.stepId!!,
            workflowId = message.stepOutput.workflowId,
            status = EventStatus.COMPLETED,
            result = ObjectMapper().readTree("{\"value\": \"async reply\"}"),
            error = null,
            createdAt = Clock.systemUTC().instant(),
        )
    }
}
