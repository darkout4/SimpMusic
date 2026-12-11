package com.maxrave.simpmusic.ui.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.highlight.Highlight
import com.materialkolor.hct.Hct
import com.materialkolor.ktx.toColor
import com.materialkolor.ktx.toHct
import com.maxrave.simpmusic.expect.ui.PlatformBackdrop
import com.maxrave.simpmusic.ui.theme.LocalLiquidGlassEnabled

@Composable
fun Chip(
    isAnimated: Boolean = false,
    isSelected: Boolean = false,
    text: String,
    backdrop: PlatformBackdrop? = null,
    compact: Boolean = false,
    onClick: () -> Unit,
) {
    val glassOn = LocalLiquidGlassEnabled.current
    val glassBackdrop = backdrop?.takeIf { glassOn && !isSelected }
    ChipFrame(isAnimated = isAnimated && isSelected) {
        ChipBody(
            text = text,
            selected = isSelected,
            modifier = if (glassBackdrop != null) Modifier.liquidGlass(glassBackdrop, highlight = Highlight(width = 1.dp)) else Modifier,
            borderColor = Color.Transparent,
            onClick = onClick,
            compact = compact,
        )
    }
}

@Composable
fun ExpandableChip(
    text: String,
    options: List<String>,
    selectedIndex: Int?,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSelect: (Int) -> Unit,
    isAnimated: Boolean = false,
    backdrop: PlatformBackdrop? = null,
) {
    val picked = selectedIndex?.let(options::getOrNull)
    var lastPicked by remember { mutableStateOf(picked) }
    SideEffect { if (picked != null) lastPicked = picked }
    val pickedLabel = picked ?: lastPicked.orEmpty()

    val folded = !expanded && picked != null
    val active = expanded || picked != null
    val colorScheme = MaterialTheme.colorScheme
    val isDark = colorScheme.background.luminance() < 0.5f
    val unselectedFill = if (isDark) Color(0xFF2A2A2A) else colorScheme.surfaceContainerHigh
    val unselectedLabel = if (isDark) Color.White else colorScheme.onSurface
    val glassOn = LocalLiquidGlassEnabled.current
    val glassBackdrop = backdrop?.takeIf { glassOn }

    val primaryHct = colorScheme.primary.toHct()
    val foldedFill = Hct.from(primaryHct.hue, primaryHct.chroma, (primaryHct.tone - 20).coerceAtLeast(0.0)).toColor()
    val fill by animateColorAsState(if (folded) foldedFill else unselectedFill)
    val outline by animateColorAsState(Color.Transparent)
    val headFill by animateColorAsState(if (active) colorScheme.primary else unselectedFill)
    val headLabel by animateColorAsState(if (active) colorScheme.onPrimary else unselectedLabel)

    ChipFrame(isAnimated = isAnimated && picked != null) {
        Row(
            modifier =
                Modifier
                    .then(
                        if (glassBackdrop != null) {
                            Modifier.liquidGlass(
                                glassBackdrop,
                                interactive = !active,
                                highlight = Highlight(width = 1.dp, alpha = 0f),
                            )
                        } else {
                            Modifier.clip(CircleShape)
                        },
                    ).background(fill, CircleShape)
                    .border(1.dp, outline, CircleShape),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ChipBody(
                text = text,
                selected = active,
                containerColor = headFill,
                labelColor = headLabel,
                borderColor = Color.Transparent,
                onClick = { onExpandedChange(!expanded) },
            )
            androidx.compose.animation.AnimatedVisibility(
                visible = expanded,
                enter = expandHorizontally() + fadeIn(),
                exit = fadeOut() + shrinkHorizontally(),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    options.forEachIndexed { index, option ->
                        val isPicked = index == selectedIndex
                        ChipBody(
                            text = option,
                            selected = false,
                            containerColor = if (isPicked) Color.White.copy(alpha = 0.16f) else Color.Transparent,
                            labelColor = if (isPicked) unselectedLabel else unselectedLabel.copy(alpha = 0.78f),
                            borderColor = Color.Transparent,
                            onClick = { onSelect(index) },
                        )
                    }
                }
            }
            androidx.compose.animation.AnimatedVisibility(
                visible = folded,
                enter = expandHorizontally() + fadeIn(),
                exit = fadeOut() + shrinkHorizontally(),
            ) {
                ChipBody(
                    text = pickedLabel,
                    selected = false,
                    containerColor = Color.Transparent,
                    labelColor = colorScheme.onPrimary,
                    borderColor = Color.Transparent,
                    onClick = { onExpandedChange(true) },
                )
            }
        }
    }
}

@Composable
private fun ChipFrame(
    isAnimated: Boolean,
    content: @Composable () -> Unit,
) {
    InfiniteBorderAnimationView(
        isAnimated = isAnimated,
        brush = Brush.sweepGradient(listOf(Color.Gray, Color.White)),
        backgroundColor = Color.Transparent,
        contentPadding = 0.dp,
        borderWidth = 1.dp,
        shape = CircleShape,
        oneCircleDurationMillis = 2500,
        content = content,
    )
}

@Composable
private fun ChipBody(
    text: String,
    selected: Boolean,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color? = null,
    labelColor: Color? = null,
    compact: Boolean = false,
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val defaultContainer = if (isDark) Color(0xFF2A2A2A) else MaterialTheme.colorScheme.surfaceContainerHigh
    val defaultLabel = if (isDark) Color.White else MaterialTheme.colorScheme.onSurface
    val resolvedContainer =
        if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            containerColor ?: defaultContainer
        }
    val resolvedLabel =
        if (selected) {
            MaterialTheme.colorScheme.onPrimary
        } else {
            labelColor ?: defaultLabel
        }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Box(
            modifier =
                modifier
                    .height(if (compact) 28.dp else 32.dp)
                    .clip(CircleShape)
                    .background(resolvedContainer)
                    .border(1.dp, borderColor, CircleShape)
                    .clickable(onClick = onClick)
                    .padding(horizontal = if (compact) 12.dp else 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = text,
                maxLines = 1,
                color = resolvedLabel,
                style =
                    if (compact) {
                        LocalTextStyle.current.copy(
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                        )
                    } else {
                        LocalTextStyle.current.copy(
                            fontSize = 13.sp,
                            lineHeight = 16.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                        )
                    },
            )
        }
    }
}
