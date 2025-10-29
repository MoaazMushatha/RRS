package com.ref.rrs.feature.dashboard.domain.model

import java.util.Date



enum class InitiativeStatus { Running, Finished, ToBeMade }


enum class InitiativeCategory {
    FOOD,
    HEALTH,
    SHELTER,
    EDUCATION
}



data class Initiative(
    val id: String,
    val title: String,
    val description: String,
    val category: InitiativeCategory,
    val startDate: Date,
    val endDate: Date,
    val coordinatorId: String,
    val executorId: String,
    val createdBy: String,
    val createdAt: Date = Date(),
    val status: InitiativeStatus
)