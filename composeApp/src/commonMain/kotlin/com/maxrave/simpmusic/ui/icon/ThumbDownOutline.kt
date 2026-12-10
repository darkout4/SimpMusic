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
val SimpIcons.ThumbDownOutline: ImageVector
  get() {
    if (_ThumbDownOutline != null) {
      return _ThumbDownOutline!!
    }
    _ThumbDownOutline =
      ImageVector.Builder(
          name = "ThumbDownOutline",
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
            moveTo(4.5f, 4f)
            lineTo(7.5f, 4f)
            lineTo(7.5f, 13.5f)
            lineTo(4.5f, 13.5f)
            quadTo(4f, 13.5f, 4f, 13f)
            lineTo(4f, 4.5f)
            quadTo(4f, 4f, 4.5f, 4f)
            close()
            // Mão e polegar
            moveTo(7.5f, 13.5f)
            lineTo(11.3f, 19.4f)
            quadTo(12f, 20.4f, 13.1f, 19.9f)
            quadTo(14.1f, 19.4f, 13.7f, 18.2f)
            lineTo(12.6f, 14.5f)
            lineTo(18.2f, 14.5f)
            quadTo(20f, 14.5f, 19.7f, 12.6f)
            lineTo(18.6f, 5.8f)
            quadTo(18.3f, 4f, 16.5f, 4f)
            lineTo(7.5f, 4f)
          }
        }
        .buildSimpIcon()
    return _ThumbDownOutline!!
  }

private var _ThumbDownOutline: ImageVector? = null
