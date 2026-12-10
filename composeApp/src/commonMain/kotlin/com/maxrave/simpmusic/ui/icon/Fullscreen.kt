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
val SimpIcons.Fullscreen: ImageVector
  get() {
    if (_Fullscreen != null) {
      return _Fullscreen!!
    }
    _Fullscreen =
      ImageVector.Builder(
          name = "Fullscreen",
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
            moveTo(4.5f, 9f)
            lineTo(4.5f, 5.5f)
            quadTo(4.5f, 4.5f, 5.5f, 4.5f)
            lineTo(9f, 4.5f)
            moveTo(15f, 4.5f)
            lineTo(18.5f, 4.5f)
            quadTo(19.5f, 4.5f, 19.5f, 5.5f)
            lineTo(19.5f, 9f)
            moveTo(19.5f, 15f)
            lineTo(19.5f, 18.5f)
            quadTo(19.5f, 19.5f, 18.5f, 19.5f)
            lineTo(15f, 19.5f)
            moveTo(9f, 19.5f)
            lineTo(5.5f, 19.5f)
            quadTo(4.5f, 19.5f, 4.5f, 18.5f)
            lineTo(4.5f, 15f)
          }
        }
        .buildSimpIcon()
    return _Fullscreen!!
  }

private var _Fullscreen: ImageVector? = null
