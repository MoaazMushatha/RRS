package com.ref.rrs.feature.initiative.domain.model

enum class MediaType { PHOTO, VIDEO, DOCUMENT }
data class Media(
    val id: String,
    val type: String, // MediaType converted to String
    val createdAt: Long,
    val fileUrl: String
)