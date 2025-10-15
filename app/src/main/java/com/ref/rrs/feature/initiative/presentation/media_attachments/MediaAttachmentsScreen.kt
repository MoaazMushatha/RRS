package com.ref.rrs.feature.initiative.presentation.media_attachments

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.MediaType
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.DocumentCard
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.FullScreenMediaViewer
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.MediaItemDropMenu
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.MediaMetadataDialog
import com.ref.rrs.feature.initiative.presentation.media_attachments.components.PhotoVideoCard
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.UUID
import kotlin.math.abs
enum class ScreenMode { ATTACHMENTS, MEDIA_EVIDENCES }
private fun sampleMedia(): List<Media> {
    val now = Instant.now()
    return listOf(
        Media(
            title = "Water Distribution - Site A",
            type = MediaType.PHOTO,
            author = "Photographer 1",
            createdAt = now.minusSeconds(3600 * 24)
        ),
        Media(
            title = "Damaged boxes",
            type = MediaType.PHOTO,
            author = "Photographer 2",
            createdAt = now.minusSeconds(3600 * 5)
        ),
        Media(
            title = "Packing List (PDF)",
            type = MediaType.DOCUMENT,
            author = "Coordinator",
            createdAt = now.minusSeconds(3600 * 48)
        ),
        Media(
            title = "Blankets loading",
            type = MediaType.VIDEO,
            author = "Photographer 3",
            createdAt = now.minusSeconds(3600 * 10)
        ),
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MediaAttachmentsScreen(
    modifier: Modifier = Modifier,
    mode: ScreenMode = ScreenMode.ATTACHMENTS,
    initialData: List<Media> = sampleMedia(),
    onPickMedia: (() -> Unit)? = null
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // app state (replace with ViewModel flows in real app)
    var items by remember { mutableStateOf(initialData) }
    var query by remember { mutableStateOf("") }

    // viewer / editor state
    var viewerItemIndex by remember { mutableStateOf<Int?>(null) } // index in items
    var showMetadataEditorFor by remember { mutableStateOf<Media?>(null) }

    // derived
    val filtered = remember(items, query) {
        items.filter { it ->
            query.isBlank()
                    || it.title.contains(query, true)
                    || it.description?.contains(query, true) == true
        }
    }

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { MediaType.entries.size }
    )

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
                actions = {
                    IconButton(
                        onClick = { /* open filters sheet if wanted */ }
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_filter_list),
                            contentDescription = "Filters"
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {}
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
            // only coordinator (attachments) & photographers (executor) should be able to add
            FloatingActionButton(
                onClick = {
                    // simulate add; in real app call onPickMedia or camera intent
                    onPickMedia?.invoke() ?: run {
                        // add simulated media
                        items = (mutableListOf(
                            Media(
                                title = "New media ${items.size + 1}",
                                type = when(pagerState.currentPage) {
                                    0 -> MediaType.PHOTO
                                    1 -> MediaType.VIDEO
                                    else -> MediaType.DOCUMENT
                                },
                                author = if (mode == ScreenMode.MEDIA_EVIDENCES) "Photographer" else "Coordinator",
                            )
                        ) + items).toMutableList()
                        scope.launch { snackbarHostState.showSnackbar("Added media (demo)") }
                    }
                },
                containerColor = RrsOrange,
                contentColor = Color.White
            ) {
                Icon(painterResource(R.drawable.ic_add), contentDescription = "Add media")
            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // controls row: search, type filter, sort
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search title") },
                leadingIcon = {
                    Icon(
                        painterResource(R.drawable.ic_search),
                        contentDescription = null
                    )
                },
                shape = RoundedCornerShape(percent = 100),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(Modifier.height(16.dp))

            PrimaryTabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = /*RrsOrange.copy(alpha = 0.2f)*/ Color(0xFFF6F2EC),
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
                            /*selectedTabIndex = index
                            selectedMediaType = type*/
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
                        val list = filtered.filter { it.type == MediaType.entries[page] }
                        if(list.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "No ${if(page == 0) "photos" else "videos"} added yet. Click + button below to add the first!"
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
                                    items = list,
                                    key = { it.id }
                                ) { item ->
                                    PhotoVideoCard(
                                        mediaItem = item,
                                        isVideo = item.type == MediaType.VIDEO,
                                        onClick = { item -> viewerItemIndex = items.indexOf(item) },
                                        onEdit = { showMetadataEditorFor = it },
                                        onDelete = {
                                            items = items.toMutableList().apply {
                                                if(remove(it))
                                                    scope.launch { snackbarHostState.showSnackbar("Deleted media successfully!") }
                                            }.toList()
                                        }
                                    )
                                }
                            }
                        }
                    }

                    2 -> {
                        val list = filtered.filter { it.type == MediaType.DOCUMENT }
                        if(list.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "No documents added yet. Click + button below to add the first!"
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
                                    items = list,
                                    key = { it.id }
                                ) { item ->
                                    DocumentCard(
                                        item = item,
                                        onOpen = {},
                                        onEdit = { showMetadataEditorFor = it },
                                        onDelete = {
                                            items = items.toMutableList().apply {
                                                if(remove(it))
                                                    scope.launch { snackbarHostState.showSnackbar("Deleted media successfully!") }
                                            }.toList()
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // viewer dialog (full-screen)
        viewerItemIndex?.let { idx ->
            val safeIndex = idx.coerceIn(0, items.lastIndex)
            val current = items[safeIndex]
            FullScreenMediaViewer(
                item = current,
                onClose = { viewerItemIndex = null }
            )
        }

        // metadata editor dialog
        showMetadataEditorFor?.let { item ->
            MediaMetadataDialog(
                initial = item,
                onDismiss = { showMetadataEditorFor = null },
                onSave = { updated ->
                    items = items.map { if (it.id == updated.id) updated else it }.toMutableList()
                    showMetadataEditorFor = null
                    scope.launch { snackbarHostState.showSnackbar("Metadata saved") }
                }
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewMediaAttachments() {
    MaterialTheme {
//        MediaAttachmentsScreen(mode = ScreenMode.ATTACHMENTS)
        MediaAttachmentsScreen(mode = ScreenMode.MEDIA_EVIDENCES)
    }
}