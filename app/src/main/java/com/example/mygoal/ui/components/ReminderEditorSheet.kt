package com.example.mygoal.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.ReminderUi
import com.example.mygoal.model.TimeUtils
import com.example.mygoal.ui.theme.LocalAppColors
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderEditorSheet(
    existing: ReminderUi?,
    targetTitle: String?,
    exactAlarmsAllowed: Boolean,
    onRequestExactAlarms: () -> Unit,
    onSave: (label: String, triggerAt: Long) -> Unit,
    onDelete: (() -> Unit)?,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val appColors = LocalAppColors.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    var label by rememberSaveable { mutableStateOf(existing?.label.orEmpty()) }
    var triggerAt by rememberSaveable {
        mutableLongStateOf(
            existing?.triggerAt?.takeIf { it > System.currentTimeMillis() } ?: TimeUtils.nextRoundHour(),
        )
    }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var showTimePicker by rememberSaveable { mutableStateOf(false) }
    var triedToSaveInPast by remember { mutableStateOf(false) }

    fun close(after: () -> Unit) {
        scope.launch { sheetState.hide() }.invokeOnCompletion { after() }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = appColors.sheetBackground,
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp),
        ) {
            SheetHeader(
                title = if (existing == null) "New reminder" else "Edit reminder",
                leadingLabel = "Cancel",
                onLeading = { close(onDismiss) },
                trailingLabel = "Save",
                onTrailing = {
                    if (triggerAt <= System.currentTimeMillis()) {
                        triedToSaveInPast = true
                    } else {
                        close { onSave(label, triggerAt) }
                    }
                },
            )
            Spacer(Modifier.height(8.dp))

            GroupCard {
                Box(Modifier.fillMaxWidth().heightIn(min = 52.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.CenterStart) {
                    BasicTextField(
                        value = label,
                        onValueChange = { label = it },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface),
                        cursorBrush = SolidColor(colors.primary),
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                        modifier = Modifier.fillMaxWidth(),
                    )
                    if (label.isEmpty()) {
                        Text(
                            targetTitle?.let { "Label (e.g. Study: $it)" } ?: "Label",
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Separator()
                ValueRow(Icons.Outlined.DateRange, "Date", TimeUtils.formatDay(triggerAt)) { showDatePicker = true }
                Separator()
                ValueRow(Icons.Outlined.Notifications, "Time", TimeUtils.formatTime(context, triggerAt)) { showTimePicker = true }
                if (targetTitle != null) {
                    Separator()
                    ValueRow(Icons.AutoMirrored.Filled.List, "For", targetTitle, onClick = null)
                }
            }

            SectionLabel("Quick picks")
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                QuickPick("In 1 hour") { triggerAt = TimeUtils.plusMinutesRounded(60) }
                if (TimeUtils.dayAt(0, 20) > System.currentTimeMillis()) {
                    QuickPick("Tonight, 8 PM") { triggerAt = TimeUtils.dayAt(0, 20) }
                }
                QuickPick("Tomorrow, 9 AM") { triggerAt = TimeUtils.dayAt(1, 9) }
                QuickPick("In 3 days") { triggerAt = TimeUtils.plusDaysSameTime(triggerAt, 3) }
                QuickPick("Next week") { triggerAt = TimeUtils.plusDaysSameTime(triggerAt, 7) }
            }

            AnimatedVisibility(visible = triedToSaveInPast && triggerAt <= System.currentTimeMillis()) {
                Text(
                    "Pick a time in the future.",
                    style = MaterialTheme.typography.bodySmall,
                    color = appColors.destructive,
                    modifier = Modifier.padding(start = 16.dp, top = 10.dp),
                )
            }

            if (!exactAlarmsAllowed) {
                Spacer(Modifier.height(16.dp))
                GroupCard {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Outlined.Info, contentDescription = null, tint = colors.primary)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                "Exact timing is off, so reminders may arrive a few minutes late.",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            TextButton(onClick = onRequestExactAlarms, contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
                                Text("Allow alarms & reminders", color = colors.primary)
                            }
                        }
                    }
                }
            }

            if (onDelete != null) {
                Spacer(Modifier.height(16.dp))
                GroupCard {
                    ActionRow(Icons.Outlined.Delete, "Delete reminder", { close(onDelete) }, destructive = true)
                }
            }
        }
    }

    if (showDatePicker) {
        val todayUtc = remember { TimeUtils.todayUtcDateMillis() }
        val dateState = rememberDatePickerState(
            initialSelectedDateMillis = TimeUtils.toUtcDateMillis(triggerAt),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long) = utcTimeMillis >= todayUtc
            },
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    dateState.selectedDateMillis?.let { triggerAt = TimeUtils.withUtcDate(triggerAt, it) }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("Cancel") } },
        ) {
            DatePicker(state = dateState)
        }
    }

    if (showTimePicker) {
        val timeState = rememberTimePickerState(
            initialHour = TimeUtils.hourOf(triggerAt),
            initialMinute = TimeUtils.minuteOf(triggerAt),
            is24Hour = android.text.format.DateFormat.is24HourFormat(context),
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    triggerAt = TimeUtils.withTime(triggerAt, timeState.hour, timeState.minute)
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showTimePicker = false }) { Text("Cancel") } },
            text = { TimePicker(state = timeState) },
        )
    }
}

@Composable
private fun ValueRow(icon: ImageVector, label: String, value: String, onClick: (() -> Unit)?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.width(16.dp))
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge,
            color = if (onClick != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
            textAlign = androidx.compose.ui.text.style.TextAlign.End,
        )
    }
}

@Composable
private fun QuickPick(label: String, onClick: () -> Unit) {
    SuggestionChip(
        onClick = onClick,
        label = { Text(label) },
        shape = CardShape,
        colors = SuggestionChipDefaults.suggestionChipColors(
            containerColor = LocalAppColors.current.sheetCard,
            labelColor = MaterialTheme.colorScheme.onSurface,
        ),
        border = null,
    )
}
