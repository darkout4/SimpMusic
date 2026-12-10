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
val SimpIcons.ThumbUpOutline: ImageVector
  get() {
    if (_ThumbUpOutline != null) {
      return _ThumbUpOutline!!
    }
    _ThumbUpOutline =
      ImageVector.Builder(
          name = "ThumbUpOutline",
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
            // Punho
            moveTo(4.5f, 10.5f)
            lineTo(7.5f, 10.5f)
            lineTo(7.5f, 20f)
            lineTo(4.5f, 20f)
            quadTo(4f, 20f, 4f, 19.5f)
            lineTo(4f, 11f)
            quadTo(4f, 10.5f, 4.5f, 10.5f)
            close()
            // Mão e polegar
            moveTo(7.5f, 10.5f)
            lineTo(11.3f, 4.6f)
            quadTo(12f, 3.6f, 13.1f, 4.1f)
            quadTo(14.1f, 4.6f, 13.7f, 5.8f)
            lineTo(12.6f, 9.5f)
            lineTo(18.2f, 9.5f)
            quadTo(20f, 9.5f, 19.7f, 11.4f)
            lineTo(18.6f, 18.2f)
            quadTo(18.3f, 20f, 16.5f, 20f)
            lineTo(7.5f, 20f)
          }
        }
        .buildSimpIcon()
    return _ThumbUpOutline!!
  }

private var _ThumbUpOutline: ImageVector? = null
