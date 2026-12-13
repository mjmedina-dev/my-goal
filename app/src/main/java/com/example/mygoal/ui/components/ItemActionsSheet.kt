package com.example.mygoal.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.ItemRef
import com.example.mygoal.ui.theme.LocalAppColors
import kotlinx.coroutines.launch

/** iOS-style action sheet for a phase, topic, or subtopic. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemActionsSheet(
    ref: ItemRef,
    title: String,
    canMoveBack: Boolean,
    canMoveForward: Boolean,
    onRename: () -> Unit,
    onAddSubtopic: (() -> Unit)?,
    onNote: () -> Unit,
    onReminder: () -> Unit,
    onMove: (Int) -> Unit,
    onDelete: () -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    // Let the sheet slide away before the next overlay appears.
    fun after(action: () -> Unit) {
        scope.launch { sheetState.hide() }.invokeOnCompletion { action() }
    }
    val isPhase = ref is ItemRef.Phase
    val kind = when (ref) {
        is ItemRef.Phase -> "Phase"
        is ItemRef.Topic -> "Topic"
        is ItemRef.Subtopic -> "Subtopic"
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = LocalAppColors.current.sheetBackground,
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .navigationBarsPadding()
                .padding(bottom = 12.dp),
        ) {
            Text(
                kind.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp),
            )
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp, bottom = 14.dp),
            )
            GroupCard {
                ActionRow(Icons.Outlined.Edit, "Rename", { after(onRename) })
                Separator()
                if (onAddSubtopic != null) {
                    ActionRow(Icons.Filled.Add, "Add subtopic", { after(onAddSubtopic) })
                    Separator()
                }
                ActionRow(Icons.Outlined.Create, if (isPhase) "Phase notes" else "Note", { after(onNote) })
                Separator()
                ActionRow(Icons.Outlined.Notifications, "Set reminder", { after(onReminder) })
            }
            Spacer(Modifier.height(12.dp))
            GroupCard {
                ActionRow(
                    icon = if (isPhase) Icons.AutoMirrored.Filled.KeyboardArrowLeft else Icons.Filled.KeyboardArrowUp,
                    label = if (isPhase) "Move left" else "Move up",
                    onClick = { after { onMove(-1) } },
                    enabled = canMoveBack,
                )
                Separator()
                ActionRow(
                    icon = if (isPhase) Icons.AutoMirrored.Filled.KeyboardArrowRight else Icons.Filled.KeyboardArrowDown,
                    label = if (isPhase) "Move right" else "Move down",
                    onClick = { after { onMove(1) } },
                    enabled = canMoveForward,
                )
            }
            Spacer(Modifier.height(12.dp))
            GroupCard {
                ActionRow(Icons.Outlined.Delete, "Delete $kind".lowercase().replaceFirstChar { it.uppercase() }, { after(onDelete) }, destructive = true)
            }
        }
    }
}
