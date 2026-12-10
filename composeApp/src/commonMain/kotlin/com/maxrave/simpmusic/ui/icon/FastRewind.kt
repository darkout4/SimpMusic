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
val SimpIcons.FastRewind: ImageVector
  get() {
    if (_FastRewind != null) {
      return _FastRewind!!
    }
    _FastRewind =
      ImageVector.Builder(
          name = "FastRewind",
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
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(20.2f, 7.1f)
            lineTo(20.2f, 16.9f)
            quadTo(20.2f, 17.5f, 19.7f, 17.16f)
            lineTo(12.7f, 12.34f)
            quadTo(12.2f, 12f, 12.7f, 11.66f)
            lineTo(19.7f, 6.84f)
            quadTo(20.2f, 6.5f, 20.2f, 7.1f)
            close()
            moveTo(11.8f, 7.1f)
            lineTo(11.8f, 16.9f)
            quadTo(11.8f, 17.5f, 11.3f, 17.16f)
            lineTo(4.3f, 12.34f)
            quadTo(3.8f, 12f, 4.3f, 11.66f)
            lineTo(11.3f, 6.84f)
            quadTo(11.8f, 6.5f, 11.8f, 7.1f)
            close()
          }
        }
        .buildSimpIcon()
    return _FastRewind!!
  }

private var _FastRewind: ImageVector? = null
