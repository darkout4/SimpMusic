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
val SimpIcons.ThumbDown: ImageVector
  get() {
    if (_ThumbDown != null) {
      return _ThumbDown!!
    }
    _ThumbDown =
      ImageVector.Builder(
          name = "ThumbDown",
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
            // Punho
            moveTo(4.6f, 4f)
            lineTo(6.2f, 4f)
            quadTo(6.8f, 4f, 6.8f, 4.6f)
            lineTo(6.8f, 12.9f)
            quadTo(6.8f, 13.5f, 6.2f, 13.5f)
            lineTo(4.6f, 13.5f)
            quadTo(4f, 13.5f, 4f, 12.9f)
            lineTo(4f, 4.6f)
            quadTo(4f, 4f, 4.6f, 4f)
            close()
            // Mão e polegar
            moveTo(8.2f, 13.5f)
            lineTo(11.3f, 19.4f)
            quadTo(12f, 20.4f, 13.1f, 19.9f)
            quadTo(14.1f, 19.4f, 13.7f, 18.2f)
            lineTo(12.6f, 14.5f)
            lineTo(18.2f, 14.5f)
            quadTo(20f, 14.5f, 19.7f, 12.6f)
            lineTo(18.6f, 5.8f)
            quadTo(18.3f, 4f, 16.5f, 4f)
            lineTo(8.2f, 4f)
            close()
          }
        }
        .buildSimpIcon()
    return _ThumbDown!!
  }

private var _ThumbDown: ImageVector? = null
