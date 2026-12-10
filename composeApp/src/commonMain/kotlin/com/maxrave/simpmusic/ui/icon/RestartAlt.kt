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
val SimpIcons.RestartAlt: ImageVector
  get() {
    if (_RestartAlt != null) {
      return _RestartAlt!!
    }
    _RestartAlt =
      ImageVector.Builder(
          name = "RestartAlt",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 1.75f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(12f, 19.6f)
            curveTo(16.2f, 19.6f, 19.6f, 16.2f, 19.6f, 12f)
            curveTo(19.6f, 7.8f, 16.2f, 4.4f, 12f, 4.4f)
            lineTo(10.5f, 4.4f)
            moveTo(12.8f, 2.5f)
            lineTo(10.4f, 4.4f)
            lineTo(12.8f, 6.3f)
            // Tracejado esquerdo
            moveTo(4.66f, 10.03f)
            quadTo(4.35f, 11.7f, 4.51f, 13.32f)
            moveTo(5.78f, 16.36f)
            quadTo(6.8f, 17.65f, 8.2f, 18.58f)
          }
        }
        .buildSimpIcon()
    return _RestartAlt!!
  }

private var _RestartAlt: ImageVector? = null
