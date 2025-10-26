package com.ref.rrs.feature.initiative.domain.model

data class Initiative(
    val id: String,
    val title: String,
    val description: String,
    val startDate: Long,
    val endDate: Long,
    val coordinatorId: String,
    val executorId: String,
//    val createdBy: String,
    val status: String
)