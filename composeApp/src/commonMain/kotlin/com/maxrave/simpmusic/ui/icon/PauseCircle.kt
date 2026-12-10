package com.maxrave.simpmusic.ui.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
val SimpIcons.PauseCircle: ImageVector
  get() {
    if (_PauseCircle != null) {
      return _PauseCircle!!
    }
    _PauseCircle =
      ImageVector.Builder(
          name = "PauseCircle",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.EvenOdd,
          ) {
            // Círculo sólido
            moveTo(12f, 3f)
            curveTo(16.97f, 3f, 21f, 7.03f, 21f, 12f)
            curveTo(21f, 16.97f, 16.97f, 21f, 12f, 21f)
            curveTo(7.03f, 21f, 3f, 16.97f, 3f, 12f)
            curveTo(3f, 7.03f, 7.03f, 3f, 12f, 3f)
            close()
            // Barra esquerda
            moveTo(9f, 7.8f)
            lineTo(10.5f, 7.8f)
            quadTo(10.9f, 7.8f, 10.9f, 8.2f)
            lineTo(10.9f, 15.8f)
            quadTo(10.9f, 16.2f, 10.5f, 16.2f)
            lineTo(9f, 16.2f)
            quadTo(8.6f, 16.2f, 8.6f, 15.8f)
            lineTo(8.6f, 8.2f)
            quadTo(8.6f, 7.8f, 9f, 7.8f)
            close()
            // Barra direita
            moveTo(13.5f, 7.8f)
            lineTo(15f, 7.8f)
            quadTo(15.4f, 7.8f, 15.4f, 8.2f)
            lineTo(15.4f, 15.8f)
            quadTo(15.4f, 16.2f, 15f, 16.2f)
            lineTo(13.5f, 16.2f)
            quadTo(13.1f, 16.2f, 13.1f, 15.8f)
            lineTo(13.1f, 8.2f)
            quadTo(13.1f, 7.8f, 13.5f, 7.8f)
            close()
          }
        }
        .buildSimpIcon()
    return _PauseCircle!!
  }

private var _PauseCircle: ImageVector? = null
