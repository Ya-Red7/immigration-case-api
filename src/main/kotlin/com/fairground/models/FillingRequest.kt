package com.fairground.models
import kotlinx.serialization.Serializable

@Serializable
data class FillingRequest (
    val country_of_origin: String="",
    val visa_category: String="",
    val priority_date: String=""
)