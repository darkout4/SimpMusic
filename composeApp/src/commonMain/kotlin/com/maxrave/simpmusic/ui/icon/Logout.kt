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
val SimpIcons.Logout: ImageVector
  get() {
    if (_Logout != null) {
      return _Logout!!
    }
    _Logout =
      ImageVector.Builder(
          name = "Logout",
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
            moveTo(10.5f, 4.5f)
            lineTo(6.5f, 4.5f)
            quadTo(4.5f, 4.5f, 4.5f, 6.5f)
            lineTo(4.5f, 17.5f)
            quadTo(4.5f, 19.5f, 6.5f, 19.5f)
            lineTo(10.5f, 19.5f)
            moveTo(10f, 12f)
            lineTo(19.5f, 12f)
            moveTo(15.5f, 8f)
            lineTo(19.5f, 12f)
            lineTo(15.5f, 16f)
          }
        }
        .buildSimpIcon()
    return _Logout!!
  }

private var _Logout: ImageVector? = null
