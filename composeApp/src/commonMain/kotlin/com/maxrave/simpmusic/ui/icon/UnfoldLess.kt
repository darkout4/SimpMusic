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
val SimpIcons.UnfoldLess: ImageVector
  get() {
    if (_UnfoldLess != null) {
      return _UnfoldLess!!
    }
    _UnfoldLess =
      ImageVector.Builder(
          name = "UnfoldLess",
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
            moveTo(7.5f, 5f)
            lineTo(12f, 9.5f)
            lineTo(16.5f, 5f)
            moveTo(7.5f, 19f)
            lineTo(12f, 14.5f)
            lineTo(16.5f, 19f)
          }
        }
        .buildSimpIcon()
    return _UnfoldLess!!
  }

private var _UnfoldLess: ImageVector? = null
