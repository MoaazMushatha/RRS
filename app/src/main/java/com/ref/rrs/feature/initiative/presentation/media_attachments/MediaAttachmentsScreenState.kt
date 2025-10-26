package com.ref.rrs.feature.initiative.presentation.media_attachments

import android.net.Uri
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.Role

data class MediaAttachmentsScreenState(
    val currentUserRole: Role? = null,
    val items: List<Media> = emptyList(),
    val viewerItemIndex: Int? = null,
    val mediaUri: Uri? = null,
    val loading: Boolean = false
)