package com.example.mygoal.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.ItemRef
import com.example.mygoal.model.SubtopicUi
import com.example.mygoal.model.TopicUi
import com.example.mygoal.ui.theme.Motion

/** Callbacks for list items, created once per screen so rows stay skippable. */
@Stable
class RoadmapActions(
    val onToggle: (ItemRef, Boolean) -> Unit,
    val onExpand: (Long) -> Unit,
    val onOpenActions: (ItemRef) -> Unit,
    val onOpenNote: (ItemRef) -> Unit,
    val onAddTopic: (Long) -> Unit,
    val onAddSubtopic: (Long) -> Unit,
)

@Composable
fun TopicCard(
    topic: TopicUi,
    expanded: Boolean,
    actions: RoadmapActions,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val ref = ItemRef.Topic(topic.id)
    Surface(modifier = modifier.fillMaxWidth(), shape = CardShape, color = colors.surface) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(
                        onClickLabel = if (expanded) "Collapse" else "Expand",
                        onLongClickLabel = "More options",
                        onLongClick = { actions.onOpenActions(ref) },
                        onClick = { actions.onExpand(topic.id) },
                    )
                    .padding(start = 2.dp, end = 0.dp, top = 2.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RoundCheckbox(
                    checked = topic.done,
                    onCheckedChange = { actions.onToggle(ref, it) },
                    contentDescription = "Complete ${topic.title}",
                )
                Column(
                    modifier = Modifier.weight(1f).padding(vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    ItemTitle(topic.title, topic.done, MaterialTheme.typography.bodyLarge)
                    ItemMeta(
                        progressText = if (topic.subtopics.isEmpty()) null
                        else "${topic.completedSubtopics} of ${topic.subtopics.size}",
                        hasNote = topic.note.isNotBlank(),
                        hasReminder = topic.hasReminder,
                    )
                }
                val rotation = animateFloatAsState(
                    targetValue = if (expanded) 90f else 0f,
                    animationSpec = Motion.snappy(),
                    label = "chevron",
                )
                Icon(
                    Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = colors.onSurfaceVariant,
                    modifier = Modifier.graphicsLayer { rotationZ = rotation.value },
                )
                IconButton(onClick = { actions.onOpenActions(ref) }) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "Options for ${topic.title}", tint = colors.onSurfaceVariant)
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(Motion.smooth(IntSize.VisibilityThreshold)) + fadeIn(tween(180, delayMillis = 40)),
                exit = shrinkVertically(Motion.smooth(IntSize.VisibilityThreshold)) + fadeOut(tween(120)),
            ) {
                Column(Modifier.animateContentSize(Motion.smooth(IntSize.VisibilityThreshold))) {
                    Separator(startIndent = 54.dp)
                    if (topic.note.isNotBlank()) {
                        NotePreview(note = topic.note, onClick = { actions.onOpenNote(ref) })
                    }
                    topic.subtopics.forEach { subtopic ->
                        key(subtopic.id) {
                            SubtopicRow(subtopic, actions)
                        }
                    }
                    AddRow(label = "Add subtopic", onClick = { actions.onAddSubtopic(topic.id) }, startPadding = 56.dp)
                }
            }
        }
    }
}

@Composable
private fun SubtopicRow(subtopic: SubtopicUi, actions: RoadmapActions) {
    val ref = ItemRef.Subtopic(subtopic.id)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClickLabel = "Options") { actions.onOpenActions(ref) }
            .padding(start = 30.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RoundCheckbox(
            checked = subtopic.done,
            onCheckedChange = { actions.onToggle(ref, it) },
            diameter = 20.dp,
            contentDescription = "Complete ${subtopic.title}",
        )
        Column(Modifier.weight(1f).padding(vertical = 10.dp)) {
            ItemTitle(subtopic.title, subtopic.done, MaterialTheme.typography.bodyMedium)
            if (subtopic.note.isNotBlank()) {
                Text(
                    subtopic.note.lineSequence().first(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        if (subtopic.hasReminder) {
            Icon(
                Icons.Outlined.Notifications,
                contentDescription = "Has reminder",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun NotePreview(note: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClickLabel = "Edit note", onClick = onClick)
            .padding(start = 56.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            Icons.Outlined.Create,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp).padding(top = 2.dp),
        )
        Spacer(Modifier.width(8.dp))
        Text(
            note,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** "2 of 5 · ✎ · 🔔" line under a title. Renders nothing when there's nothing to show. */
@Composable
fun ItemMeta(progressText: String?, hasNote: Boolean, hasReminder: Boolean, modifier: Modifier = Modifier) {
    if (progressText == null && !hasNote && !hasReminder) return
    val secondary = MaterialTheme.colorScheme.onSurfaceVariant
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        if (progressText != null) {
            Text(progressText, style = MaterialTheme.typography.bodySmall, color = secondary)
        }
        if (hasNote) {
            Icon(Icons.Outlined.Create, contentDescription = "Has note", tint = secondary, modifier = Modifier.size(14.dp))
        }
        if (hasReminder) {
            Icon(
                Icons.Outlined.Notifications,
                contentDescription = "Has reminder",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(14.dp),
            )
        }
    }
}
