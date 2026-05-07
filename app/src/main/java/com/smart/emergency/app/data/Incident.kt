package com.smart.emergency.app.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.InternalSerializationApi

@OptIn(InternalSerializationApi::class)
@Serializable
data class Incident(
    val id: String,
    val title: String,
    val description: String,
    val location: String,
    val severity: String,
    val status: String,
    val timestamp: Long,
    val imageUri: String = "",
    val confirmCount: Int = 0,
    val falseReportCount: Int = 0
)