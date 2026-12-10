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
val SimpIcons.VolumeOff: ImageVector
  get() {
    if (_VolumeOff != null) {
      return _VolumeOff!!
    }
    _VolumeOff =
      ImageVector.Builder(
          name = "VolumeOff",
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
            strokeLineWidth = 1.75f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Altifalante
            moveTo(4f, 10.5f)
            quadTo(4f, 9.5f, 5f, 9.5f)
            lineTo(7.5f, 9.5f)
            lineTo(11.8f, 5.8f)
            quadTo(12.5f, 5.2f, 12.5f, 6.1f)
            lineTo(12.5f, 17.9f)
            quadTo(12.5f, 18.8f, 11.8f, 18.2f)
            lineTo(7.5f, 14.5f)
            lineTo(5f, 14.5f)
            quadTo(4f, 14.5f, 4f, 13.5f)
            close()
            // Cruz de silêncio
            moveTo(15.5f, 9.75f)
            lineTo(20f, 14.25f)
            moveTo(20f, 9.75f)
            lineTo(15.5f, 14.25f)
          }
        }
        .buildSimpIcon()
    return _VolumeOff!!
  }

private var _VolumeOff: ImageVector? = null
