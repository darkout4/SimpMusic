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
val SimpIcons.Replay: ImageVector
  get() {
    if (_Replay != null) {
      return _Replay!!
    }
    _Replay =
      ImageVector.Builder(
          name = "Replay",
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
            moveTo(4.8f, 13f)
            curveTo(4.8f, 16.98f, 8.02f, 20.2f, 12f, 20.2f)
            curveTo(15.98f, 20.2f, 19.2f, 16.98f, 19.2f, 13f)
            curveTo(19.2f, 9.02f, 15.98f, 5.8f, 12f, 5.8f)
            lineTo(10.4f, 5.8f)
            moveTo(12.7f, 3.6f)
            lineTo(10.3f, 5.8f)
            lineTo(12.7f, 8f)
          }
        }
        .buildSimpIcon()
    return _Replay!!
  }

private var _Replay: ImageVector? = null
