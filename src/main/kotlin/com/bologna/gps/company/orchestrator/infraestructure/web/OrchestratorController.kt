package com.bologna.gps.company.orchestrator.infraestructure.web

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.application.orchestrator.WorkflowOrchestrator
import com.bologna.gps.company.orchestrator.application.usecase.StartWorkflowUseCase
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.WorkflowOutputBody
import com.bologna.gps.company.orchestrator.infraestructure.web.dto.WorkflowRequest
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/orchestrator")
class OrchestratorController(
    private val startWorkflowUseCase: StartWorkflowUseCase,
    private val workflowOrchestrator: WorkflowOrchestrator,
) {
    @PostMapping("/start")
    @Loggable(logLevel = LogLevel.INFO, parameters = ["workflowRequest"])
    fun postStartWorkflow(
        @RequestBody workflowRequest: WorkflowRequest,
    ): ResponseEntity<WorkflowOutputBody> {
        try {
            val workflow = startWorkflowUseCase.execute(workflowRequest)

            val workflowResponse = workflowOrchestrator.execute(workflow)
            val responseHeaders =
                HttpHeaders().apply {
                    workflowResponse.workflowOutputHeader.forEach { (key, value) ->
                        set(key, value)
                    }
                }
            return ResponseEntity.status(HttpStatus.CREATED).headers(responseHeaders).body(workflowResponse.workflowOutputBody)
        } catch (e: Exception) {
            throw e
        }
    }
}
