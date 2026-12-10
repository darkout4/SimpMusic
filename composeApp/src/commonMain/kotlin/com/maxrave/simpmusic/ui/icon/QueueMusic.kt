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
val SimpIcons.QueueMusic: ImageVector
  get() {
    if (_QueueMusic != null) {
      return _QueueMusic!!
    }
    _QueueMusic =
      ImageVector.Builder(
          name = "QueueMusic",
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
            moveTo(4f, 6.5f)
            lineTo(19f, 6.5f)
            moveTo(4f, 11.5f)
            lineTo(19f, 11.5f)
            moveTo(4f, 16.5f)
            lineTo(11f, 16.5f)
          }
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
            moveTo(14f, 14f)
            quadTo(14f, 13.5f, 14.43f, 13.77f)
            lineTo(19.07f, 16.23f)
            quadTo(19.5f, 16.5f, 19.07f, 16.77f)
            lineTo(14.43f, 19.23f)
            quadTo(14f, 19.5f, 14f, 19f)
            close()
          }
        }
        .buildSimpIcon()
    return _QueueMusic!!
  }

private var _QueueMusic: ImageVector? = null
