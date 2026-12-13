package com.example.mygoal.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlin.math.abs

private const val MAX_DOTS = 10

/**
 * Pill-style page dots that stretch continuously with the swipe. Pager offset is read inside the
 * draw lambda, so dragging only redraws this canvas instead of recomposing anything.
 */
@Composable
fun PageIndicator(
    pagerState: PagerState,
    pageCount: Int,
    onPageClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (pageCount <= 1) return
    if (pageCount > MAX_DOTS) {
        Text(
            text = "${pagerState.currentPage + 1} / $pageCount",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier,
        )
        return
    }
    val active = MaterialTheme.colorScheme.primary
    val inactive = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    val dot = 7.dp
    val activeWidth = 20.dp
    val gap = 6.dp
    val totalWidth = activeWidth + (dot + gap) * (pageCount - 1)

    Canvas(
        modifier
            .size(width = totalWidth, height = 24.dp)
            .semantics { contentDescription = "Phase ${pagerState.currentPage + 1} of $pageCount" }
            .pointerInput(pageCount) {
                detectTapGestures { offset ->
                    val index = (offset.x / size.width * pageCount).toInt().coerceIn(0, pageCount - 1)
                    onPageClick(index)
                }
            },
    ) {
        val position = pagerState.currentPage + pagerState.currentPageOffsetFraction
        val dotPx = dot.toPx()
        val activePx = activeWidth.toPx()
        val gapPx = gap.toPx()
        val top = size.height / 2 - dotPx / 2
        var x = 0f
        for (i in 0 until pageCount) {
            val t = (1f - abs(position - i)).coerceIn(0f, 1f)
            val width = dotPx + (activePx - dotPx) * t
            drawRoundRect(
                color = lerp(inactive, active, t),
                topLeft = Offset(x, top),
                size = Size(width, dotPx),
                cornerRadius = CornerRadius(dotPx / 2),
            )
            x += width + gapPx
        }
    }
}
