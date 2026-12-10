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
val SimpIcons.MicOff: ImageVector
  get() {
    if (_MicOff != null) {
      return _MicOff!!
    }
    _MicOff =
      ImageVector.Builder(
          name = "MicOff",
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
            moveTo(12f, 4f)
            quadTo(14.5f, 4f, 14.5f, 6.5f)
            lineTo(14.5f, 10.5f)
            quadTo(14.5f, 13f, 12f, 13f)
            quadTo(9.5f, 13f, 9.5f, 10.5f)
            lineTo(9.5f, 6.5f)
            quadTo(9.5f, 4f, 12f, 4f)
            close()
            moveTo(6.5f, 10.5f)
            curveTo(6.5f, 14f, 8.8f, 16.2f, 12f, 16.2f)
            curveTo(15.2f, 16.2f, 17.5f, 14f, 17.5f, 10.5f)
            moveTo(12f, 16.2f)
            lineTo(12f, 19.5f)
            moveTo(9f, 19.5f)
            lineTo(15f, 19.5f)
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _MicOff!!
  }

private var _MicOff: ImageVector? = null
