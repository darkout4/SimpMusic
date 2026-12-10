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
val SimpIcons.Insights: ImageVector
  get() {
    if (_Insights != null) {
      return _Insights!!
    }
    _Insights =
      ImageVector.Builder(
          name = "Insights",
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
            moveTo(4f, 17.5f)
            lineTo(9.5f, 12f)
            lineTo(14f, 15.5f)
            lineTo(20f, 8.5f)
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
            // Estrela superior esquerda
            moveTo(6.5f, 4.2f)
            lineTo(7.15f, 5.85f)
            lineTo(8.8f, 6.5f)
            lineTo(7.15f, 7.15f)
            lineTo(6.5f, 8.8f)
            lineTo(5.85f, 7.15f)
            lineTo(4.2f, 6.5f)
            lineTo(5.85f, 5.85f)
            close()
            // Estrela inferior direita
            moveTo(17.5f, 14.7f)
            lineTo(18f, 16f)
            lineTo(19.3f, 16.5f)
            lineTo(18f, 17f)
            lineTo(17.5f, 18.3f)
            lineTo(17f, 17f)
            lineTo(15.7f, 16.5f)
            lineTo(17f, 16f)
            close()
          }
        }
        .buildSimpIcon()
    return _Insights!!
  }

private var _Insights: ImageVector? = null
