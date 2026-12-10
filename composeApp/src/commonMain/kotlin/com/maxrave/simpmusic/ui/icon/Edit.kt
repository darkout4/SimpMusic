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
val SimpIcons.Edit: ImageVector
  get() {
    if (_Edit != null) {
      return _Edit!!
    }
    _Edit =
      ImageVector.Builder(
          name = "Edit",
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
            moveTo(4.5f, 19.5f)
            lineTo(5.2f, 16.2f)
            lineTo(16.2f, 5.2f)
            quadTo(17.5f, 3.9f, 18.8f, 5.2f)
            quadTo(20.1f, 6.5f, 18.8f, 7.8f)
            lineTo(7.8f, 18.8f)
            close()
            moveTo(13.8f, 7.6f)
            lineTo(16.4f, 10.2f)
          }
        }
        .buildSimpIcon()
    return _Edit!!
  }

private var _Edit: ImageVector? = null
