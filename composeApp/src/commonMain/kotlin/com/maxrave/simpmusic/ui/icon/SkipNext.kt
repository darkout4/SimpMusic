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
val SimpIcons.SkipNext: ImageVector
  get() {
    if (_SkipNext != null) {
      return _SkipNext!!
    }
    _SkipNext =
      ImageVector.Builder(
          name = "SkipNext",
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
            moveTo(5.5f, 6.3f)
            quadTo(5.5f, 5.5f, 6.17f, 5.94f)
            lineTo(14.83f, 11.56f)
            quadTo(15.5f, 12f, 14.83f, 12.44f)
            lineTo(6.17f, 18.06f)
            quadTo(5.5f, 18.5f, 5.5f, 17.7f)
            close()
            moveTo(17f, 5.5f)
            lineTo(18f, 5.5f)
            quadTo(18.5f, 5.5f, 18.5f, 6f)
            lineTo(18.5f, 18f)
            quadTo(18.5f, 18.5f, 18f, 18.5f)
            lineTo(17f, 18.5f)
            quadTo(16.5f, 18.5f, 16.5f, 18f)
            lineTo(16.5f, 6f)
            quadTo(16.5f, 5.5f, 17f, 5.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _SkipNext!!
  }

private var _SkipNext: ImageVector? = null
