package com.ref.rrs.feature.initiative.presentation.media_attachments

import android.net.Uri
import com.ref.rrs.feature.initiative.domain.model.Media

sealed interface MediaAttachmentsScreenAction {
    data class OnViewerItemIndex(val index: Int?) : MediaAttachmentsScreenAction

    data class OnMediaUriChange(val uri: Uri) : MediaAttachmentsScreenAction

    // for MediaType.ATTACHMENTS
    data class OnAttachmentsRequested(val initiativeId: String) : MediaAttachmentsScreenAction

    // for MediaType.MEDIA_EVIDENCES
    data class OnMediaEvidencesRequested(val initiativeId: String) : MediaAttachmentsScreenAction

    // for MediaType.ATTACHMENTS
    data class OnAddAttachment(
        val initiativeId: String,
        val mimeType: String,
        val media: Media
    ) : MediaAttachmentsScreenAction

    // for MediaType.MEDIA_EVIDENCES
    data class OnAddMediaEvidence(
        val initiativeId: String,
        val mimeType: String,
        val media: Media
    ) : MediaAttachmentsScreenAction

    // for MediaType.ATTACHMENTS
    data class OnAttachmentDeleted(
        val initiativeId: String,
        val media: Media
    ) : MediaAttachmentsScreenAction

    // for MediaType.MEDIA_EVIDENCES
    data class OnMediaEvidenceDeleted(
        val initiativeId: String,
        val media: Media
    ) : MediaAttachmentsScreenAction
}