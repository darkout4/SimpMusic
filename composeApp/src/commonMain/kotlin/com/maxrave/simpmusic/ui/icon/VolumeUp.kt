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
val SimpIcons.VolumeUp: ImageVector
  get() {
    if (_VolumeUp != null) {
      return _VolumeUp!!
    }
    _VolumeUp =
      ImageVector.Builder(
          name = "VolumeUp",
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
            // Ondas sonoras
            moveTo(15.6f, 8.8f)
            curveTo(17.2f, 10.6f, 17.2f, 13.4f, 15.6f, 15.2f)
            moveTo(18.2f, 6.2f)
            curveTo(20.9f, 9.4f, 20.9f, 14.6f, 18.2f, 17.8f)
          }
        }
        .buildSimpIcon()
    return _VolumeUp!!
  }

private var _VolumeUp: ImageVector? = null
