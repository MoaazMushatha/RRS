package com.ref.rrs.feature.initiative.domain.model

import kotlinx.serialization.Serializable

@Serializable
sealed interface Entity {
    val id: String
    val name: String
    val phone: String
    val phoneAlt: String
    val notes: String
    val imageUrl: String

    @Serializable
    data class Beneficiary(
        override val id: String,
        override val name: String,
        override val phone: String,
        override val phoneAlt: String,
        val address: String,
        val noOfPeople: Int,
        val delivered: Boolean,
        val deliveredAt: Long,
        override val notes: String,
        override val imageUrl: String
    ) : Entity

    @Serializable
    data class Volunteer(
        override val id: String,
        override val name: String,
        val role: String,
        override val phone: String,
        override val phoneAlt: String,
        val assignedMissions: List<String>,
        override val notes: String,
        override val imageUrl: String
    ) : Entity

    @Serializable
    data class Photographer(
        override val id: String,
        override val name: String,
        override val phone: String,
        override val phoneAlt: String,
        override val notes: String,
        override val imageUrl: String
    ) : Entity
}