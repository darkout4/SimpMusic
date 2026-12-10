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
val SimpIcons.TrendingUp: ImageVector
  get() {
    if (_TrendingUp != null) {
      return _TrendingUp!!
    }
    _TrendingUp =
      ImageVector.Builder(
          name = "TrendingUp",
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
            moveTo(4f, 16.5f)
            lineTo(9.5f, 11f)
            lineTo(13.5f, 15f)
            lineTo(20f, 8.5f)
            moveTo(15f, 8.5f)
            lineTo(20f, 8.5f)
            lineTo(20f, 13.5f)
          }
        }
        .buildSimpIcon()
    return _TrendingUp!!
  }

private var _TrendingUp: ImageVector? = null
