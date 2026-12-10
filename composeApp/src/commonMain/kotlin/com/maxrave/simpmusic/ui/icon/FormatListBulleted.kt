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
val SimpIcons.FormatListBulleted: ImageVector
  get() {
    if (_FormatListBulleted != null) {
      return _FormatListBulleted!!
    }
    _FormatListBulleted =
      ImageVector.Builder(
          name = "FormatListBulleted",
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
            moveTo(5f, 5.4f)
            curveTo(5.61f, 5.4f, 6.1f, 5.89f, 6.1f, 6.5f)
            curveTo(6.1f, 7.11f, 5.61f, 7.6f, 5f, 7.6f)
            curveTo(4.39f, 7.6f, 3.9f, 7.11f, 3.9f, 6.5f)
            curveTo(3.9f, 5.89f, 4.39f, 5.4f, 5f, 5.4f)
            close()
            moveTo(5f, 10.9f)
            curveTo(5.61f, 10.9f, 6.1f, 11.39f, 6.1f, 12f)
            curveTo(6.1f, 12.61f, 5.61f, 13.1f, 5f, 13.1f)
            curveTo(4.39f, 13.1f, 3.9f, 12.61f, 3.9f, 12f)
            curveTo(3.9f, 11.39f, 4.39f, 10.9f, 5f, 10.9f)
            close()
            moveTo(5f, 16.4f)
            curveTo(5.61f, 16.4f, 6.1f, 16.89f, 6.1f, 17.5f)
            curveTo(6.1f, 18.11f, 5.61f, 18.6f, 5f, 18.6f)
            curveTo(4.39f, 18.6f, 3.9f, 18.11f, 3.9f, 17.5f)
            curveTo(3.9f, 16.89f, 4.39f, 16.4f, 5f, 16.4f)
            close()
          }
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
            moveTo(9f, 6.5f)
            lineTo(20f, 6.5f)
            moveTo(9f, 12f)
            lineTo(20f, 12f)
            moveTo(9f, 17.5f)
            lineTo(20f, 17.5f)
          }
        }
        .buildSimpIcon()
    return _FormatListBulleted!!
  }

private var _FormatListBulleted: ImageVector? = null
