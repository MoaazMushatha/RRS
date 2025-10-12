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
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val category: InitiativeCategory = InitiativeCategory.FOOD,
    val startDate: Date? = null,
    val endDate: Date? = null,
    val coordinatorId: String = "",
    val coordinatorName: String = "",
    val executorId: String = "",
    val executorName: String = "",
    val createdAt: Date = Date(),
    val status: InitiativeStatus = InitiativeStatus.ToBeMade
)