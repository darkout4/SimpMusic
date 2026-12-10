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
val SimpIcons.Speaker: ImageVector
  get() {
    if (_Speaker != null) {
      return _Speaker!!
    }
    _Speaker =
      ImageVector.Builder(
          name = "Speaker",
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
            // Caixa da coluna
            moveTo(8.5f, 3.5f)
            lineTo(15.5f, 3.5f)
            quadTo(17.5f, 3.5f, 17.5f, 5.5f)
            lineTo(17.5f, 18.5f)
            quadTo(17.5f, 20.5f, 15.5f, 20.5f)
            lineTo(8.5f, 20.5f)
            quadTo(6.5f, 20.5f, 6.5f, 18.5f)
            lineTo(6.5f, 5.5f)
            quadTo(6.5f, 3.5f, 8.5f, 3.5f)
            close()
            // Altifalante inferior
            moveTo(12f, 11.2f)
            curveTo(13.66f, 11.2f, 15f, 12.54f, 15f, 14.2f)
            curveTo(15f, 15.86f, 13.66f, 17.2f, 12f, 17.2f)
            curveTo(10.34f, 17.2f, 9f, 15.86f, 9f, 14.2f)
            curveTo(9f, 12.54f, 10.34f, 11.2f, 12f, 11.2f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Tweeter superior
            moveTo(12f, 6.1f)
            curveTo(12.61f, 6.1f, 13.1f, 6.59f, 13.1f, 7.2f)
            curveTo(13.1f, 7.81f, 12.61f, 8.3f, 12f, 8.3f)
            curveTo(11.39f, 8.3f, 10.9f, 7.81f, 10.9f, 7.2f)
            curveTo(10.9f, 6.59f, 11.39f, 6.1f, 12f, 6.1f)
            close()
          }
        }
        .buildSimpIcon()
    return _Speaker!!
  }

private var _Speaker: ImageVector? = null
