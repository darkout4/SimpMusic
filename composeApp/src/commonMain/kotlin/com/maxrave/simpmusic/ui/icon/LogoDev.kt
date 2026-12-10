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
val SimpIcons.LogoDev: ImageVector
  get() {
    if (_LogoDev != null) {
      return _LogoDev!!
    }
    _LogoDev =
      ImageVector.Builder(
          name = "LogoDev",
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
            moveTo(6f, 4.5f)
            lineTo(18f, 4.5f)
            quadTo(20f, 4.5f, 20f, 6.5f)
            lineTo(20f, 17.5f)
            quadTo(20f, 19.5f, 18f, 19.5f)
            lineTo(6f, 19.5f)
            quadTo(4f, 19.5f, 4f, 17.5f)
            lineTo(4f, 6.5f)
            quadTo(4f, 4.5f, 6f, 4.5f)
            close()
            moveTo(9.2f, 9.8f)
            lineTo(7f, 12f)
            lineTo(9.2f, 14.2f)
            moveTo(13f, 9f)
            lineTo(11f, 15f)
            moveTo(14.8f, 9.8f)
            lineTo(17f, 12f)
            lineTo(14.8f, 14.2f)
          }
        }
        .buildSimpIcon()
    return _LogoDev!!
  }

private var _LogoDev: ImageVector? = null
