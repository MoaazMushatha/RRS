package com.ref.rrs.ui.feature.initiative.domain.model

data class Beneficiary(
    val id: String,
    val name: String,
    val address: String,
    val delivered: Boolean,
    val image: Int?
)
