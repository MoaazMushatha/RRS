package com.ref.rrs.ui.feature.dashboard.domain.model

data class Initiative(
    val id: String,
    val title: String,
    val description: String,
    val sector: String,
    val location: String,
    val progressPercent: Int,
    val status: InitiativeStatus
)

enum class InitiativeStatus { Running, Finished, ToBeMade }