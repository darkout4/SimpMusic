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
val SimpIcons.FullscreenExit: ImageVector
  get() {
    if (_FullscreenExit != null) {
      return _FullscreenExit!!
    }
    _FullscreenExit =
      ImageVector.Builder(
          name = "FullscreenExit",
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
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(4.5f, 8.5f)
            lineTo(7.5f, 8.5f)
            quadTo(8.5f, 8.5f, 8.5f, 7.5f)
            lineTo(8.5f, 4.5f)
            moveTo(15.5f, 4.5f)
            lineTo(15.5f, 7.5f)
            quadTo(15.5f, 8.5f, 16.5f, 8.5f)
            lineTo(19.5f, 8.5f)
            moveTo(19.5f, 15.5f)
            lineTo(16.5f, 15.5f)
            quadTo(15.5f, 15.5f, 15.5f, 16.5f)
            lineTo(15.5f, 19.5f)
            moveTo(8.5f, 19.5f)
            lineTo(8.5f, 16.5f)
            quadTo(8.5f, 15.5f, 7.5f, 15.5f)
            lineTo(4.5f, 15.5f)
          }
        }
        .buildSimpIcon()
    return _FullscreenExit!!
  }

private var _FullscreenExit: ImageVector? = null
