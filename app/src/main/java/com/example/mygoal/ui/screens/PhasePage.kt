package com.example.mygoal.ui.screens

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.ItemRef
import com.example.mygoal.model.PhaseUi
import com.example.mygoal.ui.components.AddRow
import com.example.mygoal.ui.components.CardShape
import com.example.mygoal.ui.components.EmptyHint
import com.example.mygoal.ui.components.ProgressBar
import com.example.mygoal.ui.components.RoadmapActions
import com.example.mygoal.ui.components.SectionLabel
import com.example.mygoal.ui.components.TopicCard
import com.example.mygoal.ui.theme.Motion

/** One pager page: large title + progress, phase notes, then the topic checklist. */
@Composable
fun PhasePage(
    phase: PhaseUi,
    index: Int,
    count: Int,
    expandedTopicIds: Set<Long>,
    actions: RoadmapActions,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(key = "header", contentType = "header") {
            PhaseHeader(phase, index, count, onTitleClick = { actions.onOpenActions(ItemRef.Phase(phase.id)) })
        }
        item(key = "note", contentType = "note") {
            PhaseNoteCard(note = phase.note, onClick = { actions.onOpenNote(ItemRef.Phase(phase.id)) })
        }
        item(key = "topics-label", contentType = "label") {
            SectionLabel("Topics", Modifier.padding(top = 6.dp))
        }
        if (phase.topics.isEmpty()) {
            item(key = "empty", contentType = "empty") {
                Surface(shape = CardShape, color = MaterialTheme.colorScheme.surface, modifier = Modifier.animateItem()) {
                    EmptyHint("No topics yet. Add your first one to start tracking progress.")
                }
            }
        }
        items(phase.topics, key = { it.id }, contentType = { "topic" }) { topic ->
            TopicCard(
                topic = topic,
                expanded = topic.id in expandedTopicIds,
                actions = actions,
                modifier = Modifier.animateItem(
                    fadeInSpec = tween(220),
                    placementSpec = Motion.smooth(IntOffset.VisibilityThreshold),
                    fadeOutSpec = tween(160),
                ),
            )
        }
        item(key = "add-topic", contentType = "add") {
            Surface(shape = CardShape, color = MaterialTheme.colorScheme.surface, modifier = Modifier.animateItem()) {
                AddRow(label = "New topic", onClick = { actions.onAddTopic(phase.id) })
            }
        }
    }
}

@Composable
private fun PhaseHeader(phase: PhaseUi, index: Int, count: Int, onTitleClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "PHASE ${index + 1} OF $count",
                style = MaterialTheme.typography.labelMedium,
                color = colors.onSurfaceVariant,
            )
            if (phase.hasReminder) {
                Spacer(Modifier.width(6.dp))
                Icon(
                    Icons.Outlined.Notifications,
                    contentDescription = "Phase has a reminder",
                    tint = colors.primary,
                    modifier = Modifier.size(14.dp),
                )
            }
        }
        Text(
            phase.title,
            style = MaterialTheme.typography.headlineLarge,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(top = 2.dp)
                .clickable(onClickLabel = "Phase options", onClick = onTitleClick),
        )
        Spacer(Modifier.height(12.dp))
        ProgressBar(phase.progress)
        Spacer(Modifier.height(6.dp))
        Text(
            text = if (phase.total == 0) "Nothing to track yet"
            else "${phase.completed} of ${phase.total} completed · ${(phase.progress * 100).toInt()}%",
            style = MaterialTheme.typography.bodySmall,
            color = colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun PhaseNoteCard(note: String, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Surface(shape = CardShape, color = colors.surface, modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .clickable(onClickLabel = "Edit phase notes", onClick = onClick)
                .padding(16.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Icon(Icons.Outlined.Create, contentDescription = null, tint = colors.primary, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Notes", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(2.dp))
                Text(
                    text = note.ifBlank { "Tap to jot down goals, takeaways, or links for this phase." },
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
