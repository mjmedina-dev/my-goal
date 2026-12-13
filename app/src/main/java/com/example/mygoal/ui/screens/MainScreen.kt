package com.example.mygoal.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mygoal.alarm.NotificationHelper
import com.example.mygoal.alarm.SystemSettings
import com.example.mygoal.model.ItemRef
import com.example.mygoal.model.moveAvailability
import com.example.mygoal.model.noteOf
import com.example.mygoal.model.titleOf
import com.example.mygoal.ui.components.ConfirmDialog
import com.example.mygoal.ui.components.ItemActionsSheet
import com.example.mygoal.ui.components.NoteEditorSheet
import com.example.mygoal.ui.components.PageIndicator
import com.example.mygoal.ui.components.ReminderEditorSheet
import com.example.mygoal.ui.components.RoadmapActions
import com.example.mygoal.ui.components.TextInputDialog
import com.example.mygoal.ui.theme.Motion
import com.example.mygoal.ui.viewmodel.MainUiState
import com.example.mygoal.ui.viewmodel.MainViewModel
import com.example.mygoal.ui.viewmodel.Overlay
import com.example.mygoal.ui.viewmodel.UiEvent
import kotlinx.coroutines.launch

@Composable
fun MainScreen(viewModel: MainViewModel = viewModel(factory = MainViewModel.Factory)) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val pagerState = rememberPagerState { state.phases.size }
    var pendingScrollPhaseId by rememberSaveable { mutableStateOf<Long?>(null) }

    // Permission state is re-read on resume (the user may have changed it in Settings).
    var exactAlarmsAllowed by remember { mutableStateOf(viewModel.canScheduleExactAlarms()) }
    var notificationsAllowed by remember { mutableStateOf(NotificationHelper.canPost(context)) }
    LifecycleResumeEffect(Unit) {
        exactAlarmsAllowed = viewModel.canScheduleExactAlarms()
        notificationsAllowed = NotificationHelper.canPost(context)
        onPauseOrDispose { }
    }
    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { notificationsAllowed = NotificationHelper.canPost(context) }

    fun needsRuntimeNotificationPermission() =
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED

    /** Asked in context — the first time a reminder is saved — rather than on launch. */
    fun askForNotificationsIfNeeded() {
        if (needsRuntimeNotificationPermission()) {
            notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is UiEvent.Undoable -> scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    val result = snackbarHostState.showSnackbar(
                        message = event.message,
                        actionLabel = "Undo",
                        duration = SnackbarDuration.Short,
                    )
                    if (result == SnackbarResult.ActionPerformed) viewModel.undoDelete()
                }
                is UiEvent.Message -> scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(event.text)
                }
                is UiEvent.ScrollToPhase -> pendingScrollPhaseId = event.phaseId
            }
        }
    }

    // Jump to a newly created phase once it shows up in the list.
    LaunchedEffect(pendingScrollPhaseId, state.phases.size) {
        val id = pendingScrollPhaseId ?: return@LaunchedEffect
        val index = state.phases.indexOfFirst { it.id == id }
        if (index >= 0) {
            pagerState.animateScrollToPage(index)
            pendingScrollPhaseId = null
        }
    }

    val actions = remember(viewModel) {
        RoadmapActions(
            onToggle = viewModel::toggleDone,
            onExpand = viewModel::toggleExpanded,
            onOpenActions = { viewModel.push(Overlay.Actions(it)) },
            onOpenNote = { viewModel.push(Overlay.Note(it)) },
            onAddTopic = { viewModel.push(Overlay.AddTopic(it)) },
            onAddSubtopic = { viewModel.push(Overlay.AddSubtopic(it)) },
        )
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0),
        snackbarHost = { SnackbarHost(snackbarHostState, Modifier.navigationBarsPadding()) },
        floatingActionButton = {
            AnimatedVisibility(
                visible = state.phases.isNotEmpty(),
                enter = scaleIn(Motion.bouncy()) + fadeIn(),
                exit = scaleOut(Motion.smooth()) + fadeOut(),
            ) {
                FloatingActionButton(
                    onClick = {
                        state.phases.getOrNull(pagerState.currentPage)?.let { viewModel.push(Overlay.AddTopic(it.id)) }
                    },
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.navigationBarsPadding(),
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "New topic")
                }
            }
        },
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding(),
        ) {
            TopBar(
                state = state,
                pagerState = pagerState,
                onPageClick = { scope.launch { pagerState.animateScrollToPage(it) } },
                onPhases = { viewModel.push(Overlay.ManagePhases) },
                onReminders = { viewModel.push(Overlay.Reminders) },
                onNewPhase = { viewModel.push(Overlay.AddPhase) },
                onLoadSample = viewModel::loadSampleRoadmap,
            )
            Box(Modifier.weight(1f)) {
                if (!state.isLoading) {
                    AnimatedContent(
                        targetState = state.phases.isEmpty(),
                        transitionSpec = { fadeIn(tween(260)) togetherWith fadeOut(tween(160)) },
                        label = "emptyOrContent",
                    ) { isEmpty ->
                        if (isEmpty) {
                            EmptyState(
                                onLoadSample = viewModel::loadSampleRoadmap,
                                onStartFromScratch = viewModel::startFromScratch,
                            )
                        } else {
                            HorizontalPager(
                                state = pagerState,
                                modifier = Modifier.fillMaxSize(),
                                key = { page -> state.phases.getOrNull(page)?.id ?: -page },
                                beyondViewportPageCount = 1,
                            ) { page ->
                                val phase = state.phases.getOrNull(page) ?: return@HorizontalPager
                                PhasePage(
                                    phase = phase,
                                    index = page,
                                    count = state.phases.size,
                                    expandedTopicIds = state.expandedTopicIds,
                                    actions = actions,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Every overlay in the stack is shown, so e.g. the reminder editor opens on top of the list.
    state.overlays.forEachIndexed { index, overlay ->
        key(index, overlay) {
            OverlayHost(
                overlay = overlay,
                state = state,
                viewModel = viewModel,
                pagerState = pagerState,
                exactAlarmsAllowed = exactAlarmsAllowed,
                notificationsAllowed = notificationsAllowed,
                onSaveReminderSideEffect = ::askForNotificationsIfNeeded,
                onAllowNotifications = {
                    if (needsRuntimeNotificationPermission()) {
                        notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        SystemSettings.openNotificationSettings(context)
                    }
                },
            )
        }
    }
}

@Composable
private fun TopBar(
    state: MainUiState,
    pagerState: PagerState,
    onPageClick: (Int) -> Unit,
    onPhases: () -> Unit,
    onReminders: () -> Unit,
    onNewPhase: () -> Unit,
    onLoadSample: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    var menuOpen by remember { mutableStateOf(false) }
    Row(
        Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onPhases, enabled = state.phases.isNotEmpty()) {
            Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Phases", tint = colors.primary)
        }
        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
            PageIndicator(pagerState = pagerState, pageCount = state.phases.size, onPageClick = onPageClick)
        }
        IconButton(onClick = onReminders) {
            BadgedBox(
                badge = {
                    if (state.upcomingReminderCount > 0) {
                        Badge(containerColor = colors.primary, contentColor = colors.onPrimary) {
                            Text("${state.upcomingReminderCount}")
                        }
                    }
                },
            ) {
                Icon(Icons.Outlined.Notifications, contentDescription = "Reminders", tint = colors.primary)
            }
        }
        Box {
            IconButton(onClick = { menuOpen = true }) {
                Icon(Icons.Filled.MoreVert, contentDescription = "More", tint = colors.primary)
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                DropdownMenuItem(text = { Text("New phase") }, onClick = { menuOpen = false; onNewPhase() })
                DropdownMenuItem(
                    text = { Text("Manage phases") },
                    enabled = state.phases.isNotEmpty(),
                    onClick = { menuOpen = false; onPhases() },
                )
                DropdownMenuItem(text = { Text("Add sample roadmap") }, onClick = { menuOpen = false; onLoadSample() })
            }
        }
    }
}

@Composable
private fun OverlayHost(
    overlay: Overlay,
    state: MainUiState,
    viewModel: MainViewModel,
    pagerState: PagerState,
    exactAlarmsAllowed: Boolean,
    notificationsAllowed: Boolean,
    onSaveReminderSideEffect: () -> Unit,
    onAllowNotifications: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    when (overlay) {
        Overlay.AddPhase -> TextInputDialog(
            title = "New phase",
            initialValue = "Phase ${state.phases.size + 1}",
            placeholder = "Phase name",
            confirmLabel = "Add",
            onConfirm = viewModel::addPhase,
            onDismiss = viewModel::pop,
        )

        is Overlay.AddTopic -> TextInputDialog(
            title = "New topic",
            initialValue = "",
            placeholder = "e.g. Git & GitHub",
            confirmLabel = "Add",
            onConfirm = { viewModel.addTopic(overlay.phaseId, it) },
            onDismiss = viewModel::pop,
        )

        is Overlay.AddSubtopic -> TextInputDialog(
            title = "New subtopic",
            initialValue = "",
            placeholder = "e.g. Resolving merge conflicts",
            confirmLabel = "Add",
            onConfirm = { viewModel.addSubtopic(overlay.topicId, it) },
            onDismiss = viewModel::pop,
        )

        is Overlay.Rename -> TextInputDialog(
            title = "Rename",
            initialValue = overlay.current,
            placeholder = "Title",
            confirmLabel = "Save",
            onConfirm = { viewModel.rename(overlay.ref, it) },
            onDismiss = viewModel::pop,
        )

        is Overlay.Actions -> {
            val ref = overlay.ref
            val title = state.phases.titleOf(ref)
            if (title == null) {
                LaunchedEffect(ref) { viewModel.pop() } // Item vanished (e.g. deleted elsewhere).
                return
            }
            val (canBack, canForward) = state.phases.moveAvailability(ref)
            ItemActionsSheet(
                ref = ref,
                title = title,
                canMoveBack = canBack,
                canMoveForward = canForward,
                onRename = { viewModel.replaceTop(Overlay.Rename(ref, title)) },
                onAddSubtopic = (ref as? ItemRef.Topic)?.let { topic -> { viewModel.replaceTop(Overlay.AddSubtopic(topic.id)) } },
                onNote = { viewModel.replaceTop(Overlay.Note(ref)) },
                onReminder = { viewModel.replaceTop(Overlay.ReminderEditor(reminderId = null, target = ref)) },
                onMove = { delta ->
                    viewModel.pop()
                    viewModel.move(ref, delta)
                    if (ref is ItemRef.Phase) {
                        val target = (pagerState.currentPage + delta).coerceIn(0, state.phases.lastIndex)
                        scope.launch { pagerState.animateScrollToPage(target) }
                    }
                },
                onDelete = {
                    if (ref is ItemRef.Phase) {
                        viewModel.replaceTop(Overlay.ConfirmDeletePhase(ref.id, title))
                    } else {
                        viewModel.pop()
                        viewModel.delete(ref)
                    }
                },
                onDismiss = viewModel::pop,
            )
        }

        is Overlay.Note -> {
            val ref = overlay.ref
            val title = state.phases.titleOf(ref)
            if (title == null) {
                LaunchedEffect(ref) { viewModel.pop() }
                return
            }
            NoteEditorSheet(
                title = title,
                subtitle = when (ref) {
                    is ItemRef.Phase -> "Phase notes"
                    is ItemRef.Topic -> "Topic note"
                    is ItemRef.Subtopic -> "Subtopic note"
                },
                initialText = state.phases.noteOf(ref).orEmpty(),
                onTextChange = { viewModel.onNoteChanged(ref, it) },
                onClose = { viewModel.onNoteClosed(ref, it) },
            )
        }

        is Overlay.ReminderEditor -> {
            val existing = overlay.reminderId?.let { id -> state.reminders.firstOrNull { it.id == id } }
            val target = existing?.target ?: overlay.target
            ReminderEditorSheet(
                existing = existing,
                targetTitle = existing?.targetTitle ?: target?.let(state.phases::titleOf),
                exactAlarmsAllowed = exactAlarmsAllowed,
                onRequestExactAlarms = { SystemSettings.openExactAlarmSettings(context) },
                onSave = { label, triggerAt ->
                    onSaveReminderSideEffect()
                    viewModel.saveReminder(overlay.reminderId, target, label, triggerAt)
                },
                onDelete = existing?.let { reminder ->
                    {
                        viewModel.pop()
                        viewModel.deleteReminder(reminder.id)
                    }
                },
                onDismiss = viewModel::pop,
            )
        }

        Overlay.Reminders -> RemindersSheet(
            reminders = state.reminders,
            notificationsAllowed = notificationsAllowed,
            onAllowNotifications = onAllowNotifications,
            onNew = { viewModel.push(Overlay.ReminderEditor(reminderId = null, target = null)) },
            onEdit = { viewModel.push(Overlay.ReminderEditor(reminderId = it.id, target = it.target)) },
            onToggle = { reminder, enabled -> viewModel.setReminderEnabled(reminder.id, enabled) },
            onDelete = { viewModel.deleteReminder(it.id) },
            onDismiss = viewModel::pop,
        )

        Overlay.ManagePhases -> ManagePhasesSheet(
            phases = state.phases,
            currentIndex = pagerState.currentPage,
            onSelect = { index ->
                viewModel.pop()
                scope.launch { pagerState.animateScrollToPage(index) }
            },
            onAdd = { viewModel.push(Overlay.AddPhase) },
            onRename = { viewModel.push(Overlay.Rename(ItemRef.Phase(it.id), it.title)) },
            onMove = { phase, delta -> viewModel.move(ItemRef.Phase(phase.id), delta) },
            onDelete = { viewModel.push(Overlay.ConfirmDeletePhase(it.id, it.title)) },
            onDismiss = viewModel::pop,
        )

        is Overlay.ConfirmDeletePhase -> ConfirmDialog(
            title = "Delete “${overlay.title}”?",
            message = "This removes the phase with all of its topics, subtopics, notes, and reminders. It can't be undone.",
            confirmLabel = "Delete",
            destructive = true,
            onConfirm = { viewModel.deletePhase(overlay.phaseId) },
            onDismiss = viewModel::pop,
        )
    }
}
