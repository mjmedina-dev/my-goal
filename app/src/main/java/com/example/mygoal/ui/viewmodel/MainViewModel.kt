package com.example.mygoal.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mygoal.MyGoalApp
import com.example.mygoal.alarm.AlarmScheduler
import com.example.mygoal.data.entity.ReminderEntity
import com.example.mygoal.data.repository.DeletedItem
import com.example.mygoal.data.repository.ReminderRepository
import com.example.mygoal.data.repository.RoadmapRepository
import com.example.mygoal.model.ItemRef
import com.example.mygoal.model.PhaseUi
import com.example.mygoal.model.ReminderUi
import com.example.mygoal.model.mapRoadmap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Sheets and dialogs. Kept as a stack in the ViewModel so they survive rotation. */
sealed interface Overlay {
    data object AddPhase : Overlay
    data class AddTopic(val phaseId: Long) : Overlay
    data class AddSubtopic(val topicId: Long) : Overlay
    data class Rename(val ref: ItemRef, val current: String) : Overlay
    data class Actions(val ref: ItemRef) : Overlay
    data class Note(val ref: ItemRef) : Overlay
    data class ReminderEditor(val reminderId: Long?, val target: ItemRef?) : Overlay
    data object Reminders : Overlay
    data object ManagePhases : Overlay
    data class ConfirmDeletePhase(val phaseId: Long, val title: String) : Overlay
}

sealed interface UiEvent {
    data class Undoable(val message: String) : UiEvent
    data class Message(val text: String) : UiEvent
    data class ScrollToPhase(val phaseId: Long) : UiEvent
}

data class MainUiState(
    val isLoading: Boolean = true,
    val phases: List<PhaseUi> = emptyList(),
    val reminders: List<ReminderUi> = emptyList(),
    val expandedTopicIds: Set<Long> = emptySet(),
    val overlays: List<Overlay> = emptyList(),
) {
    val upcomingReminderCount: Int get() = reminders.count { it.isUpcoming }
}

class MainViewModel(
    private val roadmapRepository: RoadmapRepository,
    private val reminderRepository: ReminderRepository,
    private val alarmScheduler: AlarmScheduler,
    private val appScope: CoroutineScope,
) : ViewModel() {

    private val expanded = MutableStateFlow<Set<Long>>(emptySet())
    private val overlays = MutableStateFlow<List<Overlay>>(emptyList())

    /** Ticks so reminders flip from "upcoming" to "past" without user interaction. */
    private val clock: Flow<Long> = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(CLOCK_TICK_MS)
        }
    }

    private val content = combine(
        roadmapRepository.roadmap,
        reminderRepository.reminders,
        clock,
    ) { phases, reminders, now -> mapRoadmap(phases, reminders, now) }
        .flowOn(Dispatchers.Default)

    val uiState: StateFlow<MainUiState> = combine(content, expanded, overlays) { mapped, exp, stack ->
        MainUiState(
            isLoading = false,
            phases = mapped.phases,
            reminders = mapped.reminders,
            expandedTopicIds = exp,
            overlays = stack,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MainUiState())

    private val _events = Channel<UiEvent>(Channel.BUFFERED)
    val events: Flow<UiEvent> = _events.receiveAsFlow()

    private var lastDeleted: DeletedItem? = null

    // ------------------------------------------------------------ Overlays

    fun push(overlay: Overlay) = overlays.update { it + overlay }
    fun replaceTop(overlay: Overlay) = overlays.update { it.dropLast(1) + overlay }
    fun pop() = overlays.update { it.dropLast(1) }

    fun toggleExpanded(topicId: Long) {
        expanded.update { if (topicId in it) it - topicId else it + topicId }
    }

    // --------------------------------------------------------- First run

    fun loadSampleRoadmap() {
        viewModelScope.launch { roadmapRepository.loadSampleRoadmap() }
    }

    fun startFromScratch() {
        viewModelScope.launch { roadmapRepository.addPhase("Phase 1") }
    }

    // ------------------------------------------------------- Phase / items

    fun addPhase(title: String) {
        pop()
        viewModelScope.launch {
            val id = roadmapRepository.addPhase(title.trim())
            _events.send(UiEvent.ScrollToPhase(id))
        }
    }

    fun addTopic(phaseId: Long, title: String) {
        pop()
        viewModelScope.launch { roadmapRepository.addTopic(phaseId, title.trim()) }
    }

    fun addSubtopic(topicId: Long, title: String) {
        pop()
        expanded.update { it + topicId }
        viewModelScope.launch { roadmapRepository.addSubtopic(topicId, title.trim()) }
    }

    fun rename(ref: ItemRef, title: String) {
        pop()
        val clean = title.trim()
        viewModelScope.launch {
            when (ref) {
                is ItemRef.Phase -> roadmapRepository.renamePhase(ref.id, clean)
                is ItemRef.Topic -> roadmapRepository.renameTopic(ref.id, clean)
                is ItemRef.Subtopic -> roadmapRepository.renameSubtopic(ref.id, clean)
            }
        }
    }

    fun toggleDone(ref: ItemRef, done: Boolean) {
        viewModelScope.launch {
            when (ref) {
                is ItemRef.Topic -> roadmapRepository.setTopicDone(ref.id, done)
                is ItemRef.Subtopic -> roadmapRepository.setSubtopicDone(ref.id, done)
                is ItemRef.Phase -> Unit
            }
        }
    }

    fun move(ref: ItemRef, delta: Int) {
        viewModelScope.launch {
            when (ref) {
                is ItemRef.Phase -> roadmapRepository.movePhase(ref.id, delta)
                is ItemRef.Topic -> roadmapRepository.moveTopic(ref.id, delta)
                is ItemRef.Subtopic -> roadmapRepository.moveSubtopic(ref.id, delta)
            }
        }
    }

    /** Topics and subtopics: deleted immediately with an Undo snackbar. */
    fun delete(ref: ItemRef) {
        viewModelScope.launch {
            val deleted = when (ref) {
                is ItemRef.Topic -> roadmapRepository.deleteTopic(ref.id)
                is ItemRef.Subtopic -> roadmapRepository.deleteSubtopic(ref.id)
                is ItemRef.Phase -> null // Phases go through ConfirmDeletePhase instead.
            } ?: return@launch
            lastDeleted = deleted
            _events.send(UiEvent.Undoable("Deleted “${deleted.title}”"))
        }
    }

    fun undoDelete() {
        val item = lastDeleted ?: return
        lastDeleted = null
        viewModelScope.launch { roadmapRepository.restore(item) }
    }

    fun deletePhase(phaseId: Long) {
        pop()
        viewModelScope.launch { roadmapRepository.deletePhase(phaseId) }
    }

    // --------------------------------------------------------------- Notes

    private val noteDrafts = mutableMapOf<ItemRef, String>()
    private val noteJobs = mutableMapOf<ItemRef, Job>()

    /** Debounced auto-save while typing. */
    fun onNoteChanged(ref: ItemRef, text: String) {
        noteDrafts[ref] = text
        noteJobs[ref]?.cancel()
        noteJobs[ref] = viewModelScope.launch {
            delay(NOTE_SAVE_DEBOUNCE_MS)
            flushNote(ref)
        }
    }

    /** Saves right away on close, in a scope that outlives the screen. */
    fun onNoteClosed(ref: ItemRef, text: String) {
        noteJobs.remove(ref)?.cancel()
        noteDrafts.remove(ref)
        pop()
        appScope.launch { saveNote(ref, text) }
    }

    private suspend fun flushNote(ref: ItemRef) {
        val text = noteDrafts.remove(ref) ?: return
        saveNote(ref, text)
    }

    private suspend fun saveNote(ref: ItemRef, text: String) = when (ref) {
        is ItemRef.Phase -> roadmapRepository.updatePhaseNote(ref.id, text)
        is ItemRef.Topic -> roadmapRepository.updateTopicNote(ref.id, text)
        is ItemRef.Subtopic -> roadmapRepository.updateSubtopicNote(ref.id, text)
    }

    override fun onCleared() {
        // Don't lose the last few keystrokes if the screen goes away mid-debounce.
        val pending = noteDrafts.toMap()
        noteDrafts.clear()
        if (pending.isNotEmpty()) {
            appScope.launch { pending.forEach { (ref, text) -> saveNote(ref, text) } }
        }
    }

    // ----------------------------------------------------------- Reminders

    fun canScheduleExactAlarms(): Boolean = alarmScheduler.canScheduleExactAlarms()

    fun saveReminder(reminderId: Long?, target: ItemRef?, label: String, triggerAt: Long) {
        pop()
        viewModelScope.launch {
            val existing = reminderId?.let { reminderRepository.get(it) }
            val entity = existing?.copy(label = label.trim(), triggerAt = triggerAt, enabled = true)
                ?: ReminderEntity(
                    label = label.trim(),
                    triggerAt = triggerAt,
                    enabled = true,
                    phaseId = (target as? ItemRef.Phase)?.id,
                    topicId = (target as? ItemRef.Topic)?.id,
                    subtopicId = (target as? ItemRef.Subtopic)?.id,
                )
            reminderRepository.save(entity)
            _events.send(UiEvent.Message(if (existing == null) "Reminder set" else "Reminder updated"))
        }
    }

    fun setReminderEnabled(id: Long, enabled: Boolean) {
        viewModelScope.launch { reminderRepository.setEnabled(id, enabled) }
    }

    fun deleteReminder(id: Long) {
        viewModelScope.launch { reminderRepository.delete(id) }
    }

    companion object {
        private const val CLOCK_TICK_MS = 30_000L
        private const val NOTE_SAVE_DEBOUNCE_MS = 400L

        val Factory = viewModelFactory {
            initializer {
                val container = (this[APPLICATION_KEY] as MyGoalApp).container
                MainViewModel(
                    roadmapRepository = container.roadmapRepository,
                    reminderRepository = container.reminderRepository,
                    alarmScheduler = container.alarmScheduler,
                    appScope = container.appScope,
                )
            }
        }
    }
}
