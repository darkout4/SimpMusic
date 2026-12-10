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
val SimpIcons.Shuffle: ImageVector
  get() {
    if (_Shuffle != null) {
      return _Shuffle!!
    }
    _Shuffle =
      ImageVector.Builder(
          name = "Shuffle",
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
            // Seta que sobe para a direita
            moveTo(4f, 17f)
            lineTo(6.5f, 17f)
            curveTo(10.5f, 17f, 13.5f, 7f, 17.5f, 7f)
            lineTo(19.5f, 7f)
            moveTo(16.5f, 4.5f)
            lineTo(19.5f, 7f)
            lineTo(16.5f, 9.5f)
            // Seta que desce para a direita
            moveTo(4f, 7f)
            lineTo(6.5f, 7f)
            curveTo(10.5f, 7f, 13.5f, 17f, 17.5f, 17f)
            lineTo(19.5f, 17f)
            moveTo(16.5f, 14.5f)
            lineTo(19.5f, 17f)
            lineTo(16.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _Shuffle!!
  }

private var _Shuffle: ImageVector? = null
