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
val SimpIcons.CloudOff: ImageVector
  get() {
    if (_CloudOff != null) {
      return _CloudOff!!
    }
    _CloudOff =
      ImageVector.Builder(
          name = "CloudOff",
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
            moveTo(7.2f, 17.5f)
            curveTo(4.6f, 17.5f, 3.5f, 15.4f, 3.8f, 13.2f)
            curveTo(4f, 11.3f, 5.6f, 10f, 7.4f, 10f)
            curveTo(8.2f, 7.2f, 11.2f, 6f, 13.8f, 7f)
            curveTo(15.7f, 7.7f, 16.9f, 9.4f, 17.1f, 11.2f)
            curveTo(19.2f, 11.4f, 20.5f, 13f, 20.3f, 15f)
            curveTo(20.1f, 16.6f, 18.8f, 17.5f, 17.2f, 17.5f)
            close()
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _CloudOff!!
  }

private var _CloudOff: ImageVector? = null
