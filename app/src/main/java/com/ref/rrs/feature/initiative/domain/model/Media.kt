package com.ref.rrs.feature.initiative.domain.model

import com.ref.rrs.R
import java.time.Instant
import java.util.UUID

enum class MediaType { PHOTO, VIDEO, DOCUMENT }
data class Media(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String? = null,
    val type: MediaType = MediaType.PHOTO,
    val createdAt: Instant = Instant.now(),
    val author: String,
    val image: Int = R.drawable.ic_launcher_background
)