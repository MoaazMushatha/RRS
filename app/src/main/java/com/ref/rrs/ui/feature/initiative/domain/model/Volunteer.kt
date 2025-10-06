package com.ref.rrs.ui.feature.initiative.domain.model

data class Volunteer(
    val id: String,
    val name: String,
    val role: String,
    val phone: String,
    val phoneAlt: String?,
    val status: String,
    val assignedMissions: List<String>,
    val notes: String?,
    val image: Int?
)