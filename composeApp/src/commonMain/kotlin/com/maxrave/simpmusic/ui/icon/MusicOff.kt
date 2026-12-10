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
val SimpIcons.MusicOff: ImageVector
  get() {
    if (_MusicOff != null) {
      return _MusicOff!!
    }
    _MusicOff =
      ImageVector.Builder(
          name = "MusicOff",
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
            moveTo(9.5f, 14f)
            curveTo(11.27f, 14f, 12.7f, 15.43f, 12.7f, 17.2f)
            curveTo(12.7f, 18.97f, 11.27f, 20.4f, 9.5f, 20.4f)
            curveTo(7.73f, 20.4f, 6.3f, 18.97f, 6.3f, 17.2f)
            curveTo(6.3f, 15.43f, 7.73f, 14f, 9.5f, 14f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 1.9f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(11.75f, 17.2f)
            lineTo(11.75f, 4.6f)
            curveTo(13.5f, 4.8f, 16.5f, 6f, 17.5f, 8.8f)
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _MusicOff!!
  }

private var _MusicOff: ImageVector? = null
