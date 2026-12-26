package com.bologna.gps.company.orchestrator.application.config

import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter
import tools.jackson.databind.JsonNode
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.json.JsonMapper

@Converter
class JsonNodeConverter : AttributeConverter<JsonNode?, String?> {
    private val mapper = ObjectMapper()

    override fun convertToDatabaseColumn(attribute: JsonNode?): String? =
        attribute?.let { mapper.writeValueAsString(it) }

    override fun convertToEntityAttribute(dbData: String?): JsonNode? =
        dbData?.let { mapper.readTree(it) }
}