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
val SimpIcons.PlayCircle: ImageVector
  get() {
    if (_PlayCircle != null) {
      return _PlayCircle!!
    }
    _PlayCircle =
      ImageVector.Builder(
          name = "PlayCircle",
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
            // Triângulo de Play recortado
            moveTo(9.2f, 8.3f)
            quadTo(9.2f, 7.7f, 9.71f, 8.01f)
            lineTo(15.89f, 11.69f)
            quadTo(16.4f, 12f, 15.89f, 12.31f)
            lineTo(9.71f, 15.99f)
            quadTo(9.2f, 16.3f, 9.2f, 15.7f)
            close()
          }
        }
        .buildSimpIcon()
    return _PlayCircle!!
  }

private var _PlayCircle: ImageVector? = null
