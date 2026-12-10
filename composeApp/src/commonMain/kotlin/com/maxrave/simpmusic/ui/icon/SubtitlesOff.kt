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
val SimpIcons.SubtitlesOff: ImageVector
  get() {
    if (_SubtitlesOff != null) {
      return _SubtitlesOff!!
    }
    _SubtitlesOff =
      ImageVector.Builder(
          name = "SubtitlesOff",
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
            strokeLineWidth = 1.7f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(6f, 5.5f)
            lineTo(18f, 5.5f)
            quadTo(20f, 5.5f, 20f, 7.5f)
            lineTo(20f, 16.5f)
            quadTo(20f, 18.5f, 18f, 18.5f)
            lineTo(6f, 18.5f)
            quadTo(4f, 18.5f, 4f, 16.5f)
            lineTo(4f, 7.5f)
            quadTo(4f, 5.5f, 6f, 5.5f)
            close()
            moveTo(7f, 11f)
            lineTo(11.5f, 11f)
            moveTo(14.5f, 11f)
            lineTo(17f, 11f)
            moveTo(7f, 14.5f)
            lineTo(9.5f, 14.5f)
            moveTo(12.5f, 14.5f)
            lineTo(17f, 14.5f)
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _SubtitlesOff!!
  }

private var _SubtitlesOff: ImageVector? = null
