package com.example.mygoal.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.mygoal.ui.theme.LocalAppColors
import com.example.mygoal.ui.theme.Motion

val CardShape = RoundedCornerShape(14.dp)

/** Title that fades to the secondary colour and gets struck through when completed. */
@Composable
fun ItemTitle(text: String, done: Boolean, style: TextStyle, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val color by animateColorAsState(
        targetValue = if (done) colors.onSurfaceVariant else colors.onSurface,
        animationSpec = tween(220),
        label = "titleColor",
    )
    Text(
        text = text,
        style = style,
        color = color,
        textDecoration = if (done) TextDecoration.LineThrough else null,
        modifier = modifier,
    )
}

/** Uppercase section label, like grouped table headers on iOS. */
@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 16.dp, top = 12.dp, bottom = 6.dp),
    )
}

@Composable
fun Separator(modifier: Modifier = Modifier, startIndent: Dp = 16.dp) {
    HorizontalDivider(
        modifier = modifier.padding(start = startIndent),
        thickness = 0.5.dp,
        color = LocalAppColors.current.separator,
    )
}

/** A "+ Add …" row in the accent colour. */
@Composable
fun AddRow(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, startPadding: Dp = 16.dp) {
    val accent = MaterialTheme.colorScheme.primary
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick)
            .padding(start = startPadding, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Filled.Add, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge, color = accent)
    }
}

/** Rounded container for grouped rows inside sheets. */
@Composable
fun GroupCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier = modifier.fillMaxWidth(), shape = CardShape, color = LocalAppColors.current.sheetCard) {
        Column(content = content)
    }
}

/** A tappable row with an icon and label, used in action sheets. */
@Composable
fun ActionRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    destructive: Boolean = false,
    enabled: Boolean = true,
) {
    val tint: Color = when {
        !enabled -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        destructive -> LocalAppColors.current.destructive
        else -> MaterialTheme.colorScheme.onSurface
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, color = tint, modifier = Modifier.weight(1f))
        Icon(icon, contentDescription = null, tint = if (destructive || !enabled) tint else MaterialTheme.colorScheme.primary)
    }
}

/** Sheet header: optional leading text button, centred title, optional trailing text button. */
@Composable
fun SheetHeader(
    title: String,
    modifier: Modifier = Modifier,
    leadingLabel: String? = null,
    onLeading: () -> Unit = {},
    trailingLabel: String? = null,
    onTrailing: () -> Unit = {},
    trailingEnabled: Boolean = true,
) {
    Box(modifier.fillMaxWidth().height(52.dp)) {
        if (leadingLabel != null) {
            TextButton(onClick = onLeading, modifier = Modifier.align(Alignment.CenterStart)) {
                Text(leadingLabel, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.align(Alignment.Center).padding(horizontal = 96.dp),
        )
        if (trailingLabel != null) {
            TextButton(
                onClick = onTrailing,
                enabled = trailingEnabled,
                modifier = Modifier.align(Alignment.CenterEnd),
            ) {
                Text(
                    trailingLabel,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = if (trailingEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** Thin progress bar; the animated value is only read while drawing. */
@Composable
fun ProgressBar(progress: Float, modifier: Modifier = Modifier) {
    val track = MaterialTheme.colorScheme.outlineVariant
    val fill = MaterialTheme.colorScheme.primary
    val animated = animateFloatAsState(progress.coerceIn(0f, 1f), Motion.smooth(), label = "progress")
    Spacer(
        modifier
            .fillMaxWidth()
            .height(4.dp)
            .drawBehind {
                val radius = CornerRadius(size.height / 2)
                drawRoundRect(track, cornerRadius = radius)
                val width = size.width * animated.value
                if (width > 0f) drawRoundRect(fill, size = Size(width, size.height), cornerRadius = radius)
            },
    )
}

@Composable
fun EmptyHint(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(PaddingValues(horizontal = 16.dp, vertical = 14.dp)),
    )
}
