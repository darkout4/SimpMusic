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
val SimpIcons.AddCircleOutline: ImageVector
  get() {
    if (_AddCircleOutline != null) {
      return _AddCircleOutline!!
    }
    _AddCircleOutline =
      ImageVector.Builder(
          name = "AddCircleOutline",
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
            // Círculo exterior
            moveTo(12f, 3f)
            curveTo(16.97f, 3f, 21f, 7.03f, 21f, 12f)
            curveTo(21f, 16.97f, 16.97f, 21f, 12f, 21f)
            curveTo(7.03f, 21f, 3f, 16.97f, 3f, 12f)
            curveTo(3f, 7.03f, 7.03f, 3f, 12f, 3f)
            close()
            // Recorte interior
            moveTo(12f, 4.7f)
            curveTo(7.97f, 4.7f, 4.7f, 7.97f, 4.7f, 12f)
            curveTo(4.7f, 16.03f, 7.97f, 19.3f, 12f, 19.3f)
            curveTo(16.03f, 19.3f, 19.3f, 16.03f, 19.3f, 12f)
            curveTo(19.3f, 7.97f, 16.03f, 4.7f, 12f, 4.7f)
            close()
            // Sinal + central
            moveTo(11.15f, 7.8f)
            lineTo(12.85f, 7.8f)
            lineTo(12.85f, 11.15f)
            lineTo(16.2f, 11.15f)
            lineTo(16.2f, 12.85f)
            lineTo(12.85f, 12.85f)
            lineTo(12.85f, 16.2f)
            lineTo(11.15f, 16.2f)
            lineTo(11.15f, 12.85f)
            lineTo(7.8f, 12.85f)
            lineTo(7.8f, 11.15f)
            lineTo(11.15f, 11.15f)
            close()
          }
        }
        .buildSimpIcon()
    return _AddCircleOutline!!
  }

private var _AddCircleOutline: ImageVector? = null
