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
val SimpIcons.VolumeDown: ImageVector
  get() {
    if (_VolumeDown != null) {
      return _VolumeDown!!
    }
    _VolumeDown =
      ImageVector.Builder(
          name = "VolumeDown",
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
            // Onda sonora
            moveTo(15.6f, 8.8f)
            curveTo(17.2f, 10.6f, 17.2f, 13.4f, 15.6f, 15.2f)
          }
        }
        .buildSimpIcon()
    return _VolumeDown!!
  }

private var _VolumeDown: ImageVector? = null
