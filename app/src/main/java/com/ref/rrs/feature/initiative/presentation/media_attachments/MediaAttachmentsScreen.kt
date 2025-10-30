package com.ref.rrs.feature.initiative.presentation.media_attachments

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.webkit.MimeTypeMap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.MediaType
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.DocumentCard
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.FullScreenMediaViewer
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.PhotoVideoCard
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.launch
import androidx.core.net.toUri
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.initiative.domain.model.Role

enum class ScreenMode { ATTACHMENTS, MEDIA_EVIDENCES }

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MediaAttachmentsScreen(
    modifier: Modifier = Modifier,
    mode: ScreenMode,
    onBack: () -> Unit,
    sharedViewModel: InitiativeScreenViewModel,
    viewModel: MediaAttachmentsScreenViewModel = hiltViewModel()
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val state by viewModel.state.collectAsStateWithLifecycle()
    val sharedState by sharedViewModel.state.collectAsStateWithLifecycle()

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { MediaType.entries.size }
    )

    val context = LocalContext.current

    val imageVideoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) {
        it?.let { uri ->
            viewModel.apply {
                onAction(MediaAttachmentsScreenAction.OnMediaUriChange(uri))

                when (mode) {
                    ScreenMode.ATTACHMENTS -> {
                        onAction(
                            MediaAttachmentsScreenAction.OnAddAttachment(
                                initiativeId = sharedState.initiative!!.id,
                                mimeType = extractMimyTypeFromUri(uri, context),
                                media = Media(
                                    id = "",
                                    type = MediaType.entries[pagerState.currentPage].name,
                                    createdAt = System.currentTimeMillis(),
                                    fileUrl = ""
                                )
                            )
                        )
                    }

                    ScreenMode.MEDIA_EVIDENCES -> {
                        onAction(
                            MediaAttachmentsScreenAction.OnAddMediaEvidence(
                                initiativeId = sharedState.initiative!!.id,
                                mimeType = extractMimyTypeFromUri(uri, context),
                                media = Media(
                                    id = "",
                                    type = MediaType.entries[pagerState.currentPage].name,
                                    createdAt = System.currentTimeMillis(),
                                    fileUrl = ""
                                )
                            )
                        )
                    }
                }
            }
        }
    }
    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) {
        it?.let { uri ->
            viewModel.apply {
                onAction(MediaAttachmentsScreenAction.OnMediaUriChange(uri))
                when (mode) {
                    ScreenMode.ATTACHMENTS -> {
                        onAction(
                            MediaAttachmentsScreenAction.OnAddAttachment(
                                initiativeId = sharedState.initiative!!.id,
                                mimeType = extractMimyTypeFromUri(uri, context),
                                media = Media(
                                    id = "",
                                    type = MediaType.DOCUMENT.toString(),
                                    createdAt = System.currentTimeMillis(),
                                    fileUrl = ""
                                )
                            )
                        )
                    }

                    ScreenMode.MEDIA_EVIDENCES -> {
                        onAction(
                            MediaAttachmentsScreenAction.OnAddMediaEvidence(
                                initiativeId = sharedState.initiative!!.id,
                                mimeType = extractMimyTypeFromUri(uri, context),
                                media = Media(
                                    id = "",
                                    type = MediaType.DOCUMENT.name,
                                    createdAt = System.currentTimeMillis(),
                                    fileUrl = ""
                                )
                            )
                        )
                    }
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        when (mode) {
            ScreenMode.ATTACHMENTS -> {
                viewModel.onAction(MediaAttachmentsScreenAction.OnAttachmentsRequested(sharedState.initiative!!.id))
            }

            ScreenMode.MEDIA_EVIDENCES -> {
                viewModel.onAction(
                    MediaAttachmentsScreenAction.OnMediaEvidencesRequested(
                        sharedState.initiative!!.id
                    )
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.uiAction
            .collect { action ->
                when (action) {
                    is MediaAttachmentsScreenViewModel.UiAction.ShowSnackbar -> {
                        scope.launch {
                            snackbarHostState.showSnackbar(action.message)
                        }
                    }
                }
            }
    }

    Scaffold(
        containerColor = Color(0xFFF6F2EC),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (mode == ScreenMode.ATTACHMENTS) "Attachments" else "Media & Evidences",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_backward),
                            contentDescription = "Go back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF6F2EC))
            )
        },
        floatingActionButton = {
            if (
                sharedState.initiative!!.status == InitiativeStatus.Running.name
                && ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                        || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId))
            ) {
                FloatingActionButton(
                    onClick = {
                        when (pagerState.currentPage) {
                            0 -> {
                                imageVideoPickerLauncher.launch(
                                    PickVisualMediaRequest.Builder()
                                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        .build()
                                )
                            }

                            1 -> {
                                imageVideoPickerLauncher.launch(
                                    PickVisualMediaRequest.Builder()
                                        .setMediaType(ActivityResultContracts.PickVisualMedia.VideoOnly)
                                        .build()
                                )
                            }

                            2 -> {
                                documentPickerLauncher.launch(arrayOf("*/*"))
                            }
                        }
                    },
                    containerColor = RrsOrange,
                    contentColor = Color.White
                ) {
                    Icon(painterResource(R.drawable.ic_add), contentDescription = "Add media")
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        if (state.loading) {
            Box(
                modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = RrsOrange)
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                PrimaryTabRow(
                    selectedTabIndex = pagerState.currentPage,
                    containerColor = Color(0xFFF6F2EC),
                    indicator = {
                        TabRowDefaults.PrimaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(
                                selectedTabIndex = pagerState.currentPage,
                                matchContentSize = true
                            ),
                            color = RrsOrange
                        )
                    },
                    divider = {
                        HorizontalDivider(
                            color = RrsOrange.copy(alpha = 0.3f)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    MediaType.entries.forEachIndexed { index, type ->
                        Tab(
                            selected = pagerState.currentPage == index,
                            onClick = {
                                scope.launch { pagerState.animateScrollToPage(index) }
                            },
                            selectedContentColor = RrsOrange,
                            unselectedContentColor = RrsGray700,
                            modifier = Modifier
                                .padding(8.dp)
                        ) {
                            Text(
                                text = when (type) {
                                    MediaType.PHOTO -> "Photos"
                                    MediaType.VIDEO -> "Videos"
                                    MediaType.DOCUMENT -> "Documents"
                                }
                            )
                        }
                    }
                }

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) { page ->
                    when (page) {
                        0, 1 -> {
                            if (page == 0 && state.items.none { it.type == MediaType.PHOTO.name }) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "No photos added yet.${
                                            if ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId)
                                            ) " Click +\nbutton below to add the first!" else ""
                                        }",
                                        textAlign = TextAlign.Center
                                    )
                                }
                            } else if (page == 1 && state.items.none { it.type == MediaType.VIDEO.name }) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "No videos added yet.${
                                            if ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId)
                                            ) " Click +\nbutton below to add the first!" else ""
                                        }",
                                        textAlign = TextAlign.Center
                                    )
                                }
                            } else {
                                LazyVerticalGrid(
                                    columns = GridCells.Fixed(2),
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentPadding = PaddingValues(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(
                                        items = state.items.filter {
                                            when (pagerState.currentPage) {
                                                0 -> it.type == MediaType.PHOTO.name
                                                1 -> it.type == MediaType.VIDEO.name
                                                else -> false
                                            }
                                        },
                                        key = { it.id }
                                    ) { item ->
                                        PhotoVideoCard(
                                            mediaItem = item,
                                            isVideo = MediaType.valueOf(item.type) == MediaType.VIDEO,
                                            deleteEnabled = sharedState.initiative!!.status == InitiativeStatus.Running.name
                                                    && ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                    || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId)),
                                            onClick = { item ->
                                                viewModel.onAction(
                                                    MediaAttachmentsScreenAction.OnViewerItemIndex(
                                                        state.items.indexOf(item)
                                                    )
                                                )
                                            },
                                            onDelete = {
                                                when (mode) {
                                                    ScreenMode.ATTACHMENTS -> {
                                                        viewModel.onAction(
                                                            MediaAttachmentsScreenAction.OnAttachmentDeleted(
                                                                initiativeId = sharedState.initiative!!.id,
                                                                media = item
                                                            )
                                                        )
                                                    }

                                                    ScreenMode.MEDIA_EVIDENCES -> {
                                                        viewModel.onAction(
                                                            MediaAttachmentsScreenAction.OnMediaEvidenceDeleted(
                                                                initiativeId = sharedState.initiative!!.id,
                                                                media = item
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        2 -> {
                            if (state.items.none { it.type == MediaType.DOCUMENT.name }) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "No documents added yet.${
                                            if ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId)
                                            ) " Click +\nbutton below to add the first!" else ""
                                        }",
                                        textAlign = TextAlign.Center
                                    )
                                }
                            } else {
                                LazyColumn(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentPadding = PaddingValues(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(
                                        items = state.items.filter { it.type == MediaType.DOCUMENT.name },
                                        key = { it.id }
                                    ) { item ->
                                        DocumentCard(
                                            item = item,
                                            deleteEnabled = sharedState.initiative!!.status == InitiativeStatus.Running.name
                                                    && ((mode == ScreenMode.ATTACHMENTS && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                    || (mode == ScreenMode.MEDIA_EVIDENCES && state.currentUserId == sharedState.initiative!!.executorId)),
                                            onOpen = {
                                                openDocument(
                                                    url = it.fileUrl,
                                                    context = context
                                                )
                                            },
                                            onDelete = {
                                                when (mode) {
                                                    ScreenMode.ATTACHMENTS -> {
                                                        viewModel.onAction(
                                                            MediaAttachmentsScreenAction.OnAttachmentDeleted(
                                                                initiativeId = sharedState.initiative!!.id,
                                                                media = item
                                                            )
                                                        )
                                                    }

                                                    ScreenMode.MEDIA_EVIDENCES -> {
                                                        viewModel.onAction(
                                                            MediaAttachmentsScreenAction.OnMediaEvidenceDeleted(
                                                                initiativeId = sharedState.initiative!!.id,
                                                                media = item
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            state.viewerItemIndex?.let { idx ->
                val safeIndex = idx.coerceIn(0, state.items.lastIndex)
                val current = state.items[safeIndex]
                FullScreenMediaViewer(
                    item = current,
                    onClose = {
                        viewModel.onAction(
                            MediaAttachmentsScreenAction.OnViewerItemIndex(
                                null
                            )
                        )
                    }
                )
            }
        }

    }
}

private fun openDocument(url: String, context: Context) {
    Intent(Intent.ACTION_VIEW, url.toUri()).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }.also {
        context.startActivity(it)
    }
}

private fun extractMimyTypeFromUri(uri: Uri, context: Context): String {
    val contentResolver = context.contentResolver
    val mimeType = contentResolver.getType(uri)
    val extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType)

    return extension!!
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewMediaAttachments() {
    MaterialTheme {
//        MediaAttachmentsScreen(
//              mode = ScreenMode.ATTACHMENTS,
//              sharedViewModel = viewModel()
//        )
        MediaAttachmentsScreen(
            mode = ScreenMode.MEDIA_EVIDENCES,
            onBack = {},
            sharedViewModel = viewModel()
        )
    }
}