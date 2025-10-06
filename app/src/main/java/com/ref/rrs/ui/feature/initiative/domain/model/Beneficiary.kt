package com.ref.rrs.ui.feature.initiative.domain.model

data class Beneficiary(
    val id: String,
    val name: String,
    val phone: String,
    val altPhone: String?,
    val address: String,
    val delivered: Boolean,
    val deliveredAt: Long,
    val notes: String?,
    val image: Int?
)
