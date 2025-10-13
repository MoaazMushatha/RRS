package com.ref.rrs.feature.initiative.domain.model

data class Initiative(
    val title: String,
    val description: String,
    val origin: String,
    val requestor: String,
    val date: String,
    val members: List<TeamMember>
)
