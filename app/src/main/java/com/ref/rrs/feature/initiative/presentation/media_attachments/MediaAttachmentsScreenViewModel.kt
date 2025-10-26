package com.ref.rrs.feature.initiative.presentation.media_attachments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.repository.SharedPrefsRepository
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import com.ref.rrs.feature.initiative.presentation.media_attachments.MediaAttachmentsScreenViewModel.UiAction.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MediaAttachmentsScreenViewModel @Inject constructor(
    private val initiativeRepository: InitiativeRepository,
    userRepository: UserRepository,
    sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MediaAttachmentsScreenState())
    val state = _state.asStateFlow()

    private val _uiAction = MutableSharedFlow<UiAction>()
    val uiAction = _uiAction.asSharedFlow()

    private var job: Job? = null

    init {
        job = viewModelScope.launch {
            _state.update {
                it.copy(
                    loading = true
                )
            }
            sharedPrefsRepository.getCurrentUserId()
                .also { id ->
                    if(id.isNotBlank()) {
                        val role = userRepository.getUser(id).role
                        _state.update { it.copy(
                            currentUserRole = role,
                            loading = false
                        ) }
                    }
                }

            job = null
        }
    }

    fun onAction(action: MediaAttachmentsScreenAction) {
        when (action) {
            is MediaAttachmentsScreenAction.OnViewerItemIndex -> {
                _state.update {
                    it.copy(
                        viewerItemIndex = action.index
                    )
                }
            }

            is MediaAttachmentsScreenAction.OnMediaUriChange -> {
                _state.update {
                    it.copy(
                        mediaUri = action.uri
                    )
                }
            }

            is MediaAttachmentsScreenAction.OnAttachmentsRequested -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val attachments = initiativeRepository.getAllAttachmentsOfInitiative(
                        initiativeId = action.initiativeId
                    )
                    _state.update {
                        it.copy(
                            items = attachments,
                            loading = false
                        )
                    }
                }
            }

            is MediaAttachmentsScreenAction.OnMediaEvidencesRequested -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val mediaEvidences = initiativeRepository.getAllMediaEvidencesOfInitiative(
                        initiativeId = action.initiativeId
                    )
                    _state.update {
                        it.copy(
                            items = mediaEvidences,
                            loading = false
                        )
                    }
                }
            }

            is MediaAttachmentsScreenAction.OnAddAttachment -> {
                if (job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val attachmentUrl = initiativeRepository.uploadAttachmentFile(
                        uri = _state.value.mediaUri!!,
                        mimeType = action.mimeType
                    )
                    val media = action.media.copy(fileUrl = attachmentUrl)
                    val id = initiativeRepository.addAttachmentToInitiative(
                        initiativeId = action.initiativeId,
                        attachment = media
                    )
                    _state.update {
                        it.copy(
                            items = listOf(media.copy(id = id)) + it.items,
                            loading = false
                        )
                    }
                    _uiAction.emit(ShowSnackbar(message = "Attachment added successfully!"))

                    job = null
                }
            }

            is MediaAttachmentsScreenAction.OnAddMediaEvidence -> {
                if (job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val mediaEvidenceUrl = initiativeRepository.uploadMediaEvidenceFile(
                        uri = _state.value.mediaUri!!,
                        mimeType = action.mimeType
                    )
                    val media = action.media.copy(fileUrl = mediaEvidenceUrl)
                    val id = initiativeRepository.addMediaEvidenceToInitiative(
                        initiativeId = action.initiativeId,
                        mediaEvidence = media
                    )
                    _state.update {
                        it.copy(
                            items = listOf(media.copy(id = id)) + it.items,
                            loading = false
                        )
                    }
                    _uiAction.emit(ShowSnackbar(message = "Media added successfully!"))

                    job = null
                }
            }

            is MediaAttachmentsScreenAction.OnAttachmentDeleted -> {
                if (job?.isActive == true) return

                job = viewModelScope.launch {
                    initiativeRepository.deleteAttachmentFromInitiative(
                        initiativeId = action.initiativeId,
                        attachmentId = action.media.id
                    )
                    _state.update {
                        it.copy(
                            items = it.items
                                .toMutableList()
                                .apply {
                                    removeIf { item -> item.id == action.media.id }
                                }.toList()
                        )
                    }
                    _uiAction.emit(ShowSnackbar("Deleted media successfully!"))

                    job = null
                }
            }

            is MediaAttachmentsScreenAction.OnMediaEvidenceDeleted -> {
                if (job?.isActive == null) return

                job = viewModelScope.launch {
                    initiativeRepository.deleteMediaEvidenceFromInitiative(
                        initiativeId = action.initiativeId,
                        mediaEvidenceId = action.media.id
                    )
                    _state.update {
                        it.copy(
                            items = it.items
                                .toMutableList()
                                .apply {
                                    removeIf { item -> item.id == action.media.id }
                                }.toList()
                        )
                    }
                    _uiAction.emit(ShowSnackbar("Deleted media successfully!"))

                    job = null
                }
            }
        }
    }

    sealed interface UiAction {
        data class ShowSnackbar(val message: String) : UiAction
    }
}