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
val SimpIcons.Headphones: ImageVector
  get() {
    if (_Headphones != null) {
      return _Headphones!!
    }
    _Headphones =
      ImageVector.Builder(
          name = "Headphones",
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
            // Arco
            moveTo(4f, 15.5f)
            lineTo(4f, 12f)
            curveTo(4f, 7.58f, 7.58f, 4f, 12f, 4f)
            curveTo(16.42f, 4f, 20f, 7.58f, 20f, 12f)
            lineTo(20f, 15.5f)
            // Auscultador esquerdo
            moveTo(4f, 15f)
            quadTo(4f, 13.5f, 5.5f, 13.5f)
            lineTo(6.5f, 13.5f)
            quadTo(8f, 13.5f, 8f, 15f)
            lineTo(8f, 18f)
            quadTo(8f, 19.5f, 6.5f, 19.5f)
            lineTo(5.5f, 19.5f)
            quadTo(4f, 19.5f, 4f, 18f)
            close()
            // Auscultador direito
            moveTo(16f, 15f)
            quadTo(16f, 13.5f, 17.5f, 13.5f)
            lineTo(18.5f, 13.5f)
            quadTo(20f, 13.5f, 20f, 15f)
            lineTo(20f, 18f)
            quadTo(20f, 19.5f, 18.5f, 19.5f)
            lineTo(17.5f, 19.5f)
            quadTo(16f, 19.5f, 16f, 18f)
            close()
          }
        }
        .buildSimpIcon()
    return _Headphones!!
  }

private var _Headphones: ImageVector? = null
