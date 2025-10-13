package com.ref.rrs.feature.initiative.domain.model

data class TeamMember(
    val name: String,
    val role: String,
    val image: Int?,
    val availability: Availability
)

enum class Availability { Available, Busy, Offline, OnLeave }