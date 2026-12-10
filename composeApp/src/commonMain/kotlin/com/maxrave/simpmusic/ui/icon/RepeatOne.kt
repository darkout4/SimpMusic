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
val SimpIcons.RepeatOne: ImageVector
  get() {
    if (_RepeatOne != null) {
      return _RepeatOne!!
    }
    _RepeatOne =
      ImageVector.Builder(
          name = "RepeatOne",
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
            strokeLineWidth = 1.75f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Seta superior
            moveTo(4f, 11f)
            lineTo(4f, 8.5f)
            quadTo(4f, 6f, 6.5f, 6f)
            lineTo(19.5f, 6f)
            moveTo(16.5f, 3.5f)
            lineTo(19.5f, 6f)
            lineTo(16.5f, 8.5f)
            // Seta inferior
            moveTo(20f, 13f)
            lineTo(20f, 15.5f)
            quadTo(20f, 18f, 17.5f, 18f)
            lineTo(4.5f, 18f)
            moveTo(7.5f, 15.5f)
            lineTo(4.5f, 18f)
            lineTo(7.5f, 20.5f)
            // Número 1 central
            moveTo(10.6f, 10.6f)
            lineTo(12.3f, 9.2f)
            lineTo(12.3f, 14.8f)
            moveTo(10.8f, 14.8f)
            lineTo(13.6f, 14.8f)
          }
        }
        .buildSimpIcon()
    return _RepeatOne!!
  }

private var _RepeatOne: ImageVector? = null
