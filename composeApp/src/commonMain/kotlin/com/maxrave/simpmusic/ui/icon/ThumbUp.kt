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
val SimpIcons.ThumbUp: ImageVector
  get() {
    if (_ThumbUp != null) {
      return _ThumbUp!!
    }
    _ThumbUp =
      ImageVector.Builder(
          name = "ThumbUp",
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
            moveTo(4.6f, 10.5f)
            lineTo(6.2f, 10.5f)
            quadTo(6.8f, 10.5f, 6.8f, 11.1f)
            lineTo(6.8f, 19.4f)
            quadTo(6.8f, 20f, 6.2f, 20f)
            lineTo(4.6f, 20f)
            quadTo(4f, 20f, 4f, 19.4f)
            lineTo(4f, 11.1f)
            quadTo(4f, 10.5f, 4.6f, 10.5f)
            close()
            // Mão e polegar
            moveTo(8.2f, 10.5f)
            lineTo(11.3f, 4.6f)
            quadTo(12f, 3.6f, 13.1f, 4.1f)
            quadTo(14.1f, 4.6f, 13.7f, 5.8f)
            lineTo(12.6f, 9.5f)
            lineTo(18.2f, 9.5f)
            quadTo(20f, 9.5f, 19.7f, 11.4f)
            lineTo(18.6f, 18.2f)
            quadTo(18.3f, 20f, 16.5f, 20f)
            lineTo(8.2f, 20f)
            close()
          }
        }
        .buildSimpIcon()
    return _ThumbUp!!
  }

private var _ThumbUp: ImageVector? = null
