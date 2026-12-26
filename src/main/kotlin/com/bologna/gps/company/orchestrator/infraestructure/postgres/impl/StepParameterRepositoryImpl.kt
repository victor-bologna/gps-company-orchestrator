package com.bologna.gps.company.orchestrator.infraestructure.postgres.impl

import com.bologna.annotation.logger.Loggable
import com.bologna.annotation.logger.enums.LogLevel
import com.bologna.gps.company.orchestrator.domain.enums.EventType
import com.bologna.gps.company.orchestrator.domain.parameters.StepParameter
import com.bologna.gps.company.orchestrator.domain.repository.StepParameterRepository
import com.bologna.gps.company.orchestrator.infraestructure.postgres.crud.StepParameterCrudRepository
import com.bologna.gps.company.orchestrator.infraestructure.postgres.entities.StepParameterEntity
import org.springframework.stereotype.Repository
import tools.jackson.databind.ObjectMapper

@Repository
class StepParameterRepositoryImpl(
    private val stepParameterCrudRepository: StepParameterCrudRepository,
    private val objectMapper: ObjectMapper,
) : StepParameterRepository {

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["stepParameter"])
    override fun save(stepParameter: StepParameter): StepParameter {
        val stepParameterEntity = objectMapper.convertValue(stepParameter, StepParameterEntity::class.java)
        val savedEntity = stepParameterCrudRepository.save(stepParameterEntity)
        return objectMapper.convertValue(savedEntity, StepParameter::class.java)
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["ALL"])
    override fun getStepParameter(
        area: String,
        eventType: EventType,
        product: String,
        variant: String?,
    ): StepParameter? {
        val stepParameterEntity =
            stepParameterCrudRepository.findByAreaAndEventTypeAndProductAndVariant(
                area = area,
                eventType = eventType.name,
                product = product,
                variant = variant,
            )
        return stepParameterEntity?.let { objectMapper.convertValue(it, StepParameter::class.java) }
    }

    @Loggable(logLevel = LogLevel.DEBUG, parameters = ["stepParameter"])
    override fun updateStepParameter(stepParameter: StepParameter): StepParameter? {
        val stepParameterEntity = objectMapper.convertValue(stepParameter, StepParameterEntity::class.java)
        val updatedEntity = stepParameterCrudRepository.save(stepParameterEntity)
        return objectMapper.convertValue(updatedEntity, StepParameter::class.java)
    }
}
