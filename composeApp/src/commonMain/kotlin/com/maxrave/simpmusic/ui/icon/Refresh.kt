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
val SimpIcons.Refresh: ImageVector
  get() {
    if (_Refresh != null) {
      return _Refresh!!
    }
    _Refresh =
      ImageVector.Builder(
          name = "Refresh",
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
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(19.07f, 15.3f)
            curveTo(17.7f, 18.1f, 15.1f, 19.8f, 12f, 19.8f)
            curveTo(7.69f, 19.8f, 4.2f, 16.31f, 4.2f, 12f)
            curveTo(4.2f, 7.69f, 7.69f, 4.2f, 12f, 4.2f)
            curveTo(14.3f, 4.2f, 16.3f, 5.2f, 17.8f, 7f)
            moveTo(14.6f, 7f)
            lineTo(17.8f, 7f)
            lineTo(17.8f, 3.8f)
          }
        }
        .buildSimpIcon()
    return _Refresh!!
  }

private var _Refresh: ImageVector? = null
