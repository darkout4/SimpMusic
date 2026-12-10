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
val SimpIcons.Repeat: ImageVector
  get() {
    if (_Repeat != null) {
      return _Repeat!!
    }
    _Repeat =
      ImageVector.Builder(
          name = "Repeat",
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
          }
        }
        .buildSimpIcon()
    return _Repeat!!
  }

private var _Repeat: ImageVector? = null
