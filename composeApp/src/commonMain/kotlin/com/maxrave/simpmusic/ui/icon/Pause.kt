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
val SimpIcons.Pause: ImageVector
  get() {
    if (_Pause != null) {
      return _Pause!!
    }
    _Pause =
      ImageVector.Builder(
          name = "Pause",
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
            moveTo(7f, 4.5f)
            lineTo(9.75f, 4.5f)
            quadTo(10.25f, 4.5f, 10.25f, 5f)
            lineTo(10.25f, 19f)
            quadTo(10.25f, 19.5f, 9.75f, 19.5f)
            lineTo(7f, 19.5f)
            quadTo(6.5f, 19.5f, 6.5f, 19f)
            lineTo(6.5f, 5f)
            quadTo(6.5f, 4.5f, 7f, 4.5f)
            close()
            moveTo(14.25f, 4.5f)
            lineTo(17f, 4.5f)
            quadTo(17.5f, 4.5f, 17.5f, 5f)
            lineTo(17.5f, 19f)
            quadTo(17.5f, 19.5f, 17f, 19.5f)
            lineTo(14.25f, 19.5f)
            quadTo(13.75f, 19.5f, 13.75f, 19f)
            lineTo(13.75f, 5f)
            quadTo(13.75f, 4.5f, 14.25f, 4.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _Pause!!
  }

private var _Pause: ImageVector? = null
