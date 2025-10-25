package com.ref.rrs.feature.initiative.domain.model

enum class MediaType { PHOTO, VIDEO, DOCUMENT }
data class Media(
    val id: String,
    val title: String,
    val description: String,
    val type: MediaType,
    val createdAt: Long,
    val author: String,
    val imageUrl: String
)