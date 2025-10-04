package com.ref.rrs.ui.feature.initiative.domain.model

data class TeamMember(
    val name: String,
    val role: String,
    val image: Int?,
    val availability: Availability
)

enum class Availability { Available, Busy, Offline, OnLeave }