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
val SimpIcons.SkipPrevious: ImageVector
  get() {
    if (_SkipPrevious != null) {
      return _SkipPrevious!!
    }
    _SkipPrevious =
      ImageVector.Builder(
          name = "SkipPrevious",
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
            moveTo(6f, 5.5f)
            lineTo(7f, 5.5f)
            quadTo(7.5f, 5.5f, 7.5f, 6f)
            lineTo(7.5f, 18f)
            quadTo(7.5f, 18.5f, 7f, 18.5f)
            lineTo(6f, 18.5f)
            quadTo(5.5f, 18.5f, 5.5f, 18f)
            lineTo(5.5f, 6f)
            quadTo(5.5f, 5.5f, 6f, 5.5f)
            close()
            moveTo(18.5f, 6.3f)
            lineTo(18.5f, 17.7f)
            quadTo(18.5f, 18.5f, 17.83f, 18.06f)
            lineTo(9.17f, 12.44f)
            quadTo(8.5f, 12f, 9.17f, 11.56f)
            lineTo(17.83f, 5.94f)
            quadTo(18.5f, 5.5f, 18.5f, 6.3f)
            close()
          }
        }
        .buildSimpIcon()
    return _SkipPrevious!!
  }

private var _SkipPrevious: ImageVector? = null
