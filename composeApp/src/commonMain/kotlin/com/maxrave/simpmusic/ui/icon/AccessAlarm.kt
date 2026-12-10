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
val SimpIcons.AccessAlarm: ImageVector
  get() {
    if (_AccessAlarm != null) {
      return _AccessAlarm!!
    }
    _AccessAlarm =
      ImageVector.Builder(
          name = "AccessAlarm",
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
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Aro exterior do relógio
            moveTo(12f, 6f)
            curveTo(15.87f, 6f, 19f, 9.13f, 19f, 13f)
            curveTo(19f, 16.87f, 15.87f, 20f, 12f, 20f)
            curveTo(8.13f, 20f, 5f, 16.87f, 5f, 13f)
            curveTo(5f, 9.13f, 8.13f, 6f, 12f, 6f)
            close()
            // Recorte interior
            moveTo(12f, 7.8f)
            curveTo(9.13f, 7.8f, 6.8f, 10.13f, 6.8f, 13f)
            curveTo(6.8f, 15.87f, 9.13f, 18.2f, 12f, 18.2f)
            curveTo(14.87f, 18.2f, 17.2f, 15.87f, 17.2f, 13f)
            curveTo(17.2f, 10.13f, 14.87f, 7.8f, 12f, 7.8f)
            close()
            // Ponteiros
            moveTo(11.2f, 9.5f)
            lineTo(12.8f, 9.5f)
            lineTo(12.8f, 12.6f)
            lineTo(15.2f, 14.1f)
            lineTo(14.35f, 15.45f)
            lineTo(11.2f, 13.5f)
            close()
            // Campainha esquerda
            moveTo(4.2f, 6.4f)
            lineTo(6.8f, 3.8f)
            lineTo(8f, 5f)
            lineTo(5.4f, 7.6f)
            close()
            // Campainha direita
            moveTo(19.8f, 6.4f)
            lineTo(18.6f, 7.6f)
            lineTo(16f, 5f)
            lineTo(17.2f, 3.8f)
            close()
          }
        }
        .buildSimpIcon()
    return _AccessAlarm!!
  }

private var _AccessAlarm: ImageVector? = null
