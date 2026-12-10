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
val SimpIcons.MovieOff: ImageVector
  get() {
    if (_MovieOff != null) {
      return _MovieOff!!
    }
    _MovieOff =
      ImageVector.Builder(
          name = "MovieOff",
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
            strokeLineWidth = 1.7f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(6f, 5f)
            lineTo(18f, 5f)
            quadTo(20f, 5f, 20f, 7f)
            lineTo(20f, 17f)
            quadTo(20f, 19f, 18f, 19f)
            lineTo(6f, 19f)
            quadTo(4f, 19f, 4f, 17f)
            lineTo(4f, 7f)
            quadTo(4f, 5f, 6f, 5f)
            close()
            moveTo(4f, 9f)
            lineTo(20f, 9f)
            moveTo(9.5f, 5f)
            lineTo(8f, 9f)
            moveTo(15f, 5f)
            lineTo(13.5f, 9f)
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _MovieOff!!
  }

private var _MovieOff: ImageVector? = null
