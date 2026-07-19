package com.example.s8159673assignment2.data.model


data class DashboardResponse(
    val entities: List<Map<String, Any>>,
    val entityTotal: Int
)

const val DESCRIPTION_KEY = "description"
