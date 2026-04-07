package com.fairground.models
import kotlinx.serialization.Serializable

@Serializable
data class FillingResponse (
    val status: String,
    val buffer_days: Int,
    val priority_date: String,
    val estimated_filling_days: String
)