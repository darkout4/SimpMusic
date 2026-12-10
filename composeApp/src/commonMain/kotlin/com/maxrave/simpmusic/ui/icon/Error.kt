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
val SimpIcons.Error: ImageVector
  get() {
    if (_Error != null) {
      return _Error!!
    }
    _Error =
      ImageVector.Builder(
          name = "Error",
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
            // Traço do !
            moveTo(11.9f, 7f)
            lineTo(12.1f, 7f)
            quadTo(12.9f, 7f, 12.9f, 7.8f)
            lineTo(12.9f, 12.7f)
            quadTo(12.9f, 13.5f, 12.1f, 13.5f)
            lineTo(11.9f, 13.5f)
            quadTo(11.1f, 13.5f, 11.1f, 12.7f)
            lineTo(11.1f, 7.8f)
            quadTo(11.1f, 7f, 11.9f, 7f)
            close()
            // Ponto do !
            moveTo(12f, 15.25f)
            curveTo(12.58f, 15.25f, 13.05f, 15.72f, 13.05f, 16.3f)
            curveTo(13.05f, 16.88f, 12.58f, 17.35f, 12f, 17.35f)
            curveTo(11.42f, 17.35f, 10.95f, 16.88f, 10.95f, 16.3f)
            curveTo(10.95f, 15.72f, 11.42f, 15.25f, 12f, 15.25f)
            close()
          }
        }
        .buildSimpIcon()
    return _Error!!
  }

private var _Error: ImageVector? = null
