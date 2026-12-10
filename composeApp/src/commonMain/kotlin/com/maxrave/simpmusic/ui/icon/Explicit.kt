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
val SimpIcons.Explicit: ImageVector
  get() {
    if (_Explicit != null) {
      return _Explicit!!
    }
    _Explicit =
      ImageVector.Builder(
          name = "Explicit",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.EvenOdd,
          ) {
            // Quadrado arredondado
            moveTo(6.5f, 4f)
            lineTo(17.5f, 4f)
            quadTo(20f, 4f, 20f, 6.5f)
            lineTo(20f, 17.5f)
            quadTo(20f, 20f, 17.5f, 20f)
            lineTo(6.5f, 20f)
            quadTo(4f, 20f, 4f, 17.5f)
            lineTo(4f, 6.5f)
            quadTo(4f, 4f, 6.5f, 4f)
            close()
            // Letra E recortada
            moveTo(9f, 7.6f)
            lineTo(15.2f, 7.6f)
            lineTo(15.2f, 9.2f)
            lineTo(10.6f, 9.2f)
            lineTo(10.6f, 11.2f)
            lineTo(14.4f, 11.2f)
            lineTo(14.4f, 12.8f)
            lineTo(10.6f, 12.8f)
            lineTo(10.6f, 14.8f)
            lineTo(15.2f, 14.8f)
            lineTo(15.2f, 16.4f)
            lineTo(9f, 16.4f)
            close()
          }
        }
        .buildSimpIcon()
    return _Explicit!!
  }

private var _Explicit: ImageVector? = null
