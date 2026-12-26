package com.bologna.gps.company.orchestrator.application.strategy

import com.bologna.gps.company.orchestrator.domain.exceptions.SendMessageStrategyException
import com.bologna.gps.company.orchestrator.domain.service.SendMessage
import com.bologna.gps.company.orchestrator.infraestructure.http.HttpSender
import com.bologna.gps.company.orchestrator.infraestructure.messaging.producer.SnsSender
import org.springframework.stereotype.Component

@Component
class SendMessageStrategy {
    private val sendMessageMap: Map<Boolean, SendMessage> =
        mapOf(
            true to SnsSender(),
            false to HttpSender(),
        )

    fun setTypeOfMessage(async: Boolean): SendMessage = sendMessageMap[async] ?: throw SendMessageStrategyException(async)
}
