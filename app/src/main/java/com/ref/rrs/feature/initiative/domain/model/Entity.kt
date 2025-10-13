package com.ref.rrs.feature.initiative.domain.model

sealed interface Entity {
    val id: String
    val name: String
    val phone: String
    val phoneAlt: String?
    val notes: String?
    val image: Int?

    data class Beneficiary(
        override val id: String,
        override val name: String,
        override val phone: String,
        override val phoneAlt: String?,
        val address: String,
        val noOfPeople: Int,
        val delivered: Boolean,
        val deliveredAt: Long,
        override val notes: String?,
        override val image: Int?
    ) : Entity

    data class Volunteer(
        override val id: String,
        override val name: String,
        val role: String,
        override val phone: String,
        override val phoneAlt: String?,
        val status: String,
        val assignedMissions: List<String>,
        override val notes: String?,
        override val image: Int?
    ) : Entity

    data class Photographer(
        override val id: String,
        override val name: String,
        override val phone: String,
        override val phoneAlt: String?,
        val status: String,
        val attachments: List<String>,
        override val notes: String?,
        override val image: Int?
    ) : Entity
}