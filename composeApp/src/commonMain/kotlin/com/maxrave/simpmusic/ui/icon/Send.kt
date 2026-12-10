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
val SimpIcons.Send: ImageVector
  get() {
    if (_Send != null) {
      return _Send!!
    }
    _Send =
      ImageVector.Builder(
          name = "Send",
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
            moveTo(19.5f, 4.5f)
            lineTo(14f, 19.5f)
            lineTo(10.8f, 13.2f)
            lineTo(4.5f, 10f)
            close()
            moveTo(10.8f, 13.2f)
            lineTo(19.5f, 4.5f)
          }
        }
        .buildSimpIcon()
    return _Send!!
  }

private var _Send: ImageVector? = null
