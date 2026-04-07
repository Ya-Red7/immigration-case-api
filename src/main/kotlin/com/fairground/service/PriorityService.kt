package com.fairground.service
import com.fairground.models.*
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


class PriorityService {
    fun calculate(req: FillingRequest): FillingResponse {
        //condition
        val date = LocalDate.parse(req.priority_date)
        val isBacklogged = (req.country_of_origin.equals("India") || req.country_of_origin.equals("China")) && (req.visa_category.equals("EB2") || req.visa_category.equals("EB3"))

        //assignment
        val buffer = if (isBacklogged) 1095 else 0
        val status = if (isBacklogged) "Backlogged" else "Current"

        return FillingResponse(
            status = status,
            buffer_days = buffer,
            priority_date = date.toString(),
            estimated_filling_days = date.plusDays(buffer.toLong()).toString()
        )
    }

}