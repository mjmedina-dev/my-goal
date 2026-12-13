package com.example.mygoal.ui.screens

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.ReminderUi
import com.example.mygoal.model.TimeUtils
import com.example.mygoal.ui.components.CardShape
import com.example.mygoal.ui.components.EmptyHint
import com.example.mygoal.ui.components.GroupCard
import com.example.mygoal.ui.components.SectionLabel
import com.example.mygoal.ui.components.SheetHeader
import com.example.mygoal.ui.theme.LocalAppColors
import com.example.mygoal.ui.theme.Motion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemindersSheet(
    reminders: List<ReminderUi>,
    notificationsAllowed: Boolean,
    onAllowNotifications: () -> Unit,
    onNew: () -> Unit,
    onEdit: (ReminderUi) -> Unit,
    onToggle: (ReminderUi, Boolean) -> Unit,
    onDelete: (ReminderUi) -> Unit,
    onDismiss: () -> Unit,
) {
    val upcoming = reminders.filter { it.isUpcoming }
    val inactive = reminders.filterNot { it.isUpcoming }.sortedByDescending { it.triggerAt }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = LocalAppColors.current.sheetBackground,
    ) {
        Column(Modifier.fillMaxWidth().fillMaxHeight(0.9f).padding(horizontal = 16.dp)) {
            SheetHeader(title = "Reminders", trailingLabel = "New", onTrailing = onNew)
            LazyColumn(
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (!notificationsAllowed) {
                    item(key = "permission") {
                        GroupCard {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Outlined.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("Notifications are off, so reminders can't alert you.", style = MaterialTheme.typography.bodyMedium)
                                    TextButton(onClick = onAllowNotifications, contentPadding = PaddingValues(0.dp)) {
                                        Text("Turn on notifications", color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                }
                if (reminders.isEmpty()) {
                    item(key = "empty") {
                        GroupCard { EmptyHint("No reminders yet. Tap New, or set one from any phase or topic.") }
                    }
                }
                if (upcoming.isNotEmpty()) {
                    item(key = "upcoming-label") { SectionLabel("Upcoming") }
                    items(upcoming, key = { it.id }) { reminder ->
                        ReminderRow(reminder, onEdit, onToggle, onDelete, Modifier.animateItem(placementSpec = Motion.smooth(IntOffset.VisibilityThreshold)))
                    }
                }
                if (inactive.isNotEmpty()) {
                    item(key = "past-label") { SectionLabel("Past & off") }
                    items(inactive, key = { it.id }) { reminder ->
                        ReminderRow(reminder, onEdit, onToggle, onDelete, Modifier.animateItem(placementSpec = Motion.smooth(IntOffset.VisibilityThreshold)))
                    }
                }
            }
        }
    }
}

@Composable
private fun ReminderRow(
    reminder: ReminderUi,
    onEdit: (ReminderUi) -> Unit,
    onToggle: (ReminderUi, Boolean) -> Unit,
    onDelete: (ReminderUi) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val isPast = reminder.triggerAt <= System.currentTimeMillis()
    androidx.compose.material3.Surface(shape = CardShape, color = LocalAppColors.current.sheetCard, modifier = modifier.fillMaxWidth()) {
        Row(
            Modifier
                .clickable(onClickLabel = "Edit reminder") { onEdit(reminder) }
                .padding(start = 16.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    TimeUtils.formatDayTime(context, reminder.triggerAt),
                    style = MaterialTheme.typography.titleMedium,
                    color = if (reminder.isUpcoming) colors.onSurface else colors.onSurfaceVariant,
                )
                val label = reminder.label.ifBlank { "Study reminder" }
                Text(label, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (reminder.targetTitle != null) {
                    Text(
                        "For: ${reminder.targetTitle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Switch(
                checked = reminder.isUpcoming,
                // A reminder in the past can only be re-enabled by picking a new time.
                onCheckedChange = { on -> if (on && isPast) onEdit(reminder) else onToggle(reminder, on) },
                colors = SwitchDefaults.colors(checkedTrackColor = colors.primary, checkedThumbColor = colors.onPrimary),
            )
            IconButton(onClick = { onDelete(reminder) }) {
                Icon(Icons.Outlined.Delete, contentDescription = "Delete reminder", tint = colors.onSurfaceVariant)
            }
        }
    }
}
