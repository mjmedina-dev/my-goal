package com.example.mygoal.ui.screens

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.mygoal.model.PhaseUi
import com.example.mygoal.ui.components.AddRow
import com.example.mygoal.ui.components.CardShape
import com.example.mygoal.ui.components.SheetHeader
import com.example.mygoal.ui.theme.LocalAppColors
import com.example.mygoal.ui.theme.Motion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManagePhasesSheet(
    phases: List<PhaseUi>,
    currentIndex: Int,
    onSelect: (Int) -> Unit,
    onAdd: () -> Unit,
    onRename: (PhaseUi) -> Unit,
    onMove: (PhaseUi, Int) -> Unit,
    onDelete: (PhaseUi) -> Unit,
    onDismiss: () -> Unit,
) {
    val appColors = LocalAppColors.current
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = appColors.sheetBackground,
    ) {
        Column(Modifier.fillMaxWidth().fillMaxHeight(0.85f).padding(horizontal = 16.dp)) {
            SheetHeader(title = "Phases")
            LazyColumn(
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                itemsIndexed(phases, key = { _, phase -> phase.id }) { index, phase ->
                    Surface(
                        shape = CardShape,
                        color = appColors.sheetCard,
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem(placementSpec = Motion.smooth(IntOffset.VisibilityThreshold)),
                    ) {
                        Row(
                            Modifier
                                .clickable(onClickLabel = "Go to phase") { onSelect(index) }
                                .padding(start = 14.dp, top = 6.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(
                                Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (index == currentIndex) MaterialTheme.colorScheme.primary else Color.Transparent),
                            )
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(phase.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(
                                    "${phase.completed} of ${phase.total} done",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            IconButton(onClick = { onMove(phase, -1) }, enabled = index > 0) {
                                Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Move ${phase.title} earlier")
                            }
                            IconButton(onClick = { onMove(phase, 1) }, enabled = index < phases.lastIndex) {
                                Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Move ${phase.title} later")
                            }
                            IconButton(onClick = { onRename(phase) }) {
                                Icon(Icons.Outlined.Edit, contentDescription = "Rename ${phase.title}", tint = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = { onDelete(phase) }) {
                                Icon(Icons.Outlined.Delete, contentDescription = "Delete ${phase.title}", tint = appColors.destructive)
                            }
                        }
                    }
                }
                item(key = "add") {
                    Surface(shape = CardShape, color = appColors.sheetCard, modifier = Modifier.fillMaxWidth()) {
                        AddRow(label = "New phase", onClick = onAdd)
                    }
                }
            }
        }
    }
}
