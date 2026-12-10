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
val SimpIcons.ArrowForwardIos: ImageVector
  get() {
    if (_ArrowForwardIos != null) {
      return _ArrowForwardIos!!
    }
    _ArrowForwardIos =
      ImageVector.Builder(
          name = "ArrowForwardIos",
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
            moveTo(9.4f, 5f)
            lineTo(16.4f, 12f)
            lineTo(9.4f, 19f)
            lineTo(8.1f, 17.7f)
            lineTo(13.8f, 12f)
            lineTo(8.1f, 6.3f)
            close()
          }
        }
        .buildSimpIcon()
    return _ArrowForwardIos!!
  }

private var _ArrowForwardIos: ImageVector? = null
