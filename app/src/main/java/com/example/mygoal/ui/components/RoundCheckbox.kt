package com.example.mygoal.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.mygoal.ui.theme.Motion

/**
 * iOS Notes–style circular checkbox. The fill grows with a soft spring and the tick draws itself
 * in. All animation is read in the draw phase, so toggling never recomposes the row.
 */
@Composable
fun RoundCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    diameter: Dp = 24.dp,
    contentDescription: String? = null,
) {
    val colors = MaterialTheme.colorScheme
    val accent = colors.primary
    val ring = colors.outline
    val tick = colors.onPrimary
    val progress = animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = Motion.bouncy(),
        label = "checkProgress",
    )
    val haptics = LocalHapticFeedback.current

    Box(
        modifier = modifier
            .size(diameter + 20.dp)
            .toggleable(
                value = checked,
                interactionSource = null,
                indication = ripple(bounded = false, radius = diameter / 2 + 8.dp),
                role = Role.Checkbox,
                onValueChange = {
                    haptics.performHapticFeedback(
                        if (it) HapticFeedbackType.ToggleOn else HapticFeedbackType.ToggleOff,
                    )
                    onCheckedChange(it)
                },
            )
            .semantics { if (contentDescription != null) this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        Spacer(
            Modifier
                .size(diameter)
                .drawWithCache {
                    val ringWidth = 1.5.dp.toPx()
                    val radius = size.minDimension / 2f
                    val tickPath = Path().apply {
                        moveTo(size.width * 0.28f, size.height * 0.52f)
                        lineTo(size.width * 0.44f, size.height * 0.67f)
                        lineTo(size.width * 0.73f, size.height * 0.36f)
                    }
                    val measure = PathMeasure().apply { setPath(tickPath, false) }
                    val segment = Path()
                    val ringStroke = Stroke(width = ringWidth)
                    val tickStroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                    onDrawBehind {
                        val p = progress.value
                        val clamped = p.coerceIn(0f, 1f)
                        drawCircle(lerp(ring, accent, clamped), radius = radius - ringWidth / 2, style = ringStroke)
                        if (p > 0.001f) {
                            drawCircle(accent, radius = radius * p.coerceAtMost(1.06f))
                            segment.reset()
                            measure.getSegment(0f, measure.length * clamped, segment, true)
                            drawPath(segment, tick, style = tickStroke)
                        }
                    }
                },
        )
    }
}
