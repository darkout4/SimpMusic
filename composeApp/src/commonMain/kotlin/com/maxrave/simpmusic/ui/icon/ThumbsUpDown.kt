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
val SimpIcons.ThumbsUpDown: ImageVector
  get() {
    if (_ThumbsUpDown != null) {
      return _ThumbsUpDown!!
    }
    _ThumbsUpDown =
      ImageVector.Builder(
          name = "ThumbsUpDown",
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
            strokeLineWidth = 1.6f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Gosto (superior esquerdo)
            moveTo(3f, 7f)
            lineTo(5f, 7f)
            lineTo(5f, 12f)
            lineTo(3f, 12f)
            close()
            moveTo(5f, 7f)
            lineTo(7f, 3.6f)
            quadTo(7.6f, 3f, 8.2f, 3.6f)
            lineTo(7.8f, 6.4f)
            lineTo(10.3f, 6.4f)
            quadTo(11.2f, 6.4f, 11f, 7.5f)
            lineTo(10.4f, 11f)
            quadTo(10.2f, 12f, 9.2f, 12f)
            lineTo(5f, 12f)
            // Não gosto (inferior direito)
            moveTo(21f, 17f)
            lineTo(19f, 17f)
            lineTo(19f, 12f)
            lineTo(21f, 12f)
            close()
            moveTo(19f, 17f)
            lineTo(17f, 20.4f)
            quadTo(16.4f, 21f, 15.8f, 20.4f)
            lineTo(16.2f, 17.6f)
            lineTo(13.7f, 17.6f)
            quadTo(12.8f, 17.6f, 13f, 16.5f)
            lineTo(13.6f, 13f)
            quadTo(13.8f, 12f, 14.8f, 12f)
            lineTo(19f, 12f)
          }
        }
        .buildSimpIcon()
    return _ThumbsUpDown!!
  }

private var _ThumbsUpDown: ImageVector? = null
