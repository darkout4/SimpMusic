package com.maxrave.simpmusic.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import com.maxrave.simpmusic.ui.theme.LocalForceDarkText
import com.maxrave.simpmusic.ui.theme.LocalIsDarkTheme
import kotlin.math.min

private const val ICON_RADIUS_RATIO = 0.22f

/**
 * Theme-aware Spotify artwork placeholder that fills whatever frame it is drawn in.
 */
@Composable
fun rememberHolderPainter(square: Boolean = false): Painter {
    val dark = LocalForceDarkText.current || LocalIsDarkTheme.current
    return remember(dark, square) { HolderPainter(dark = dark, square = square) }
}

private class HolderPainter(
    dark: Boolean,
    square: Boolean,
) : Painter() {
    private val background = if (dark) Color(0xFF282828) else Color(0xFFE6E6E6)
    private val iconColor = if (dark) Color(0xFF535353) else Color(0xFFB3B3B3)

    override val intrinsicSize: Size =
        if (square) Size(512f, 512f) else Size.Unspecified

    override fun DrawScope.onDraw() {
        drawRect(background)

        val radius = min(size.width, size.height) * ICON_RADIUS_RATIO
        if (radius <= 1f) return

        val cx = size.width / 2f
        val cy = size.height / 2f

        // Círculo base do ícone do Spotify
        drawCircle(
            color = iconColor,
            radius = radius,
            center = Offset(cx, cy),
        )

        // 3 ondas características do Spotify recortadas com a cor de fundo
        drawSpotifyWave(
            cx = cx,
            cy = cy,
            radius = radius,
            startX = -0.56f,
            startY = -0.22f,
            ctrlX = -0.02f,
            ctrlY = -0.39f,
            endX = 0.58f,
            endY = -0.14f,
            strokeRatio = 0.17f,
        )
        drawSpotifyWave(
            cx = cx,
            cy = cy,
            radius = radius,
            startX = -0.48f,
            startY = 0.08f,
            ctrlX = -0.02f,
            ctrlY = -0.07f,
            endX = 0.48f,
            endY = 0.15f,
            strokeRatio = 0.14f,
        )
        drawSpotifyWave(
            cx = cx,
            cy = cy,
            radius = radius,
            startX = -0.39f,
            startY = 0.36f,
            ctrlX = -0.02f,
            ctrlY = 0.23f,
            endX = 0.38f,
            endY = 0.42f,
            strokeRatio = 0.115f,
        )
    }

    private fun DrawScope.drawSpotifyWave(
        cx: Float,
        cy: Float,
        radius: Float,
        startX: Float,
        startY: Float,
        ctrlX: Float,
        ctrlY: Float,
        endX: Float,
        endY: Float,
        strokeRatio: Float,
    ) {
        val path =
            Path().apply {
                moveTo(cx + startX * radius, cy + startY * radius)
                quadraticTo(
                    cx + ctrlX * radius,
                    cy + ctrlY * radius,
                    cx + endX * radius,
                    cy + endY * radius,
                )
            }
        drawPath(
            path = path,
            color = background,
            style =
                Stroke(
                    width = radius * strokeRatio,
                    cap = StrokeCap.Round,
                ),
        )
    }
}
