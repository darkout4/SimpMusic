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
val SimpIcons.Delete: ImageVector
  get() {
    if (_Delete != null) {
      return _Delete!!
    }
    _Delete =
      ImageVector.Builder(
          name = "Delete",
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
            moveTo(4.5f, 7f)
            lineTo(19.5f, 7f)
            moveTo(9.5f, 7f)
            lineTo(9.5f, 5.2f)
            quadTo(9.5f, 4.2f, 10.5f, 4.2f)
            lineTo(13.5f, 4.2f)
            quadTo(14.5f, 4.2f, 14.5f, 5.2f)
            lineTo(14.5f, 7f)
            moveTo(6.5f, 7f)
            lineTo(7.2f, 18.2f)
            quadTo(7.3f, 19.5f, 8.6f, 19.5f)
            lineTo(15.4f, 19.5f)
            quadTo(16.7f, 19.5f, 16.8f, 18.2f)
            lineTo(17.5f, 7f)
            moveTo(10.2f, 10.5f)
            lineTo(10.2f, 16f)
            moveTo(13.8f, 10.5f)
            lineTo(13.8f, 16f)
          }
        }
        .buildSimpIcon()
    return _Delete!!
  }

private var _Delete: ImageVector? = null
