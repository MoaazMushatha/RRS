package com.ref.rrs.feature.initiative.domain.model

data class TeamMember(
    val id: String,
    val name: String,
    val role: Role,
    val phone: String,
    val imageUrl: String,
)