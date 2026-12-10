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
val SimpIcons.ContentCopy: ImageVector
  get() {
    if (_ContentCopy != null) {
      return _ContentCopy!!
    }
    _ContentCopy =
      ImageVector.Builder(
          name = "ContentCopy",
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
            moveTo(10.3f, 8.5f)
            lineTo(17.7f, 8.5f)
            quadTo(19.5f, 8.5f, 19.5f, 10.3f)
            lineTo(19.5f, 17.7f)
            quadTo(19.5f, 19.5f, 17.7f, 19.5f)
            lineTo(10.3f, 19.5f)
            quadTo(8.5f, 19.5f, 8.5f, 17.7f)
            lineTo(8.5f, 10.3f)
            quadTo(8.5f, 8.5f, 10.3f, 8.5f)
            close()
            moveTo(5.5f, 15.5f)
            quadTo(4.5f, 15.5f, 4.5f, 14.5f)
            lineTo(4.5f, 6.3f)
            quadTo(4.5f, 4.5f, 6.3f, 4.5f)
            lineTo(14.5f, 4.5f)
            quadTo(15.5f, 4.5f, 15.5f, 5.5f)
          }
        }
        .buildSimpIcon()
    return _ContentCopy!!
  }

private var _ContentCopy: ImageVector? = null
