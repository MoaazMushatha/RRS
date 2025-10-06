package com.ref.rrs.ui.feature.initiative.domain.model

data class Photographer(
    val id: String,
    val name: String,
    val phone: String,
    val phoneAlt: String?,
    val status: String,
    val attachments: List<String>,
    val notes: String?,
    val image: Int?
)
