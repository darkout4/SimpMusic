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
val SimpIcons.MusicCast: ImageVector
  get() {
    if (_MusicCast != null) {
      return _MusicCast!!
    }
    _MusicCast =
      ImageVector.Builder(
          name = "MusicCast",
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
            // Moldura
            moveTo(4f, 9.2f)
            lineTo(4f, 7f)
            quadTo(4f, 5f, 6f, 5f)
            lineTo(18f, 5f)
            quadTo(20f, 5f, 20f, 7f)
            lineTo(20f, 17f)
            quadTo(20f, 19f, 18f, 19f)
            lineTo(13.8f, 19f)
            // Ondas de transmissão
            moveTo(4f, 15.4f)
            curveTo(5.99f, 15.4f, 7.6f, 17.01f, 7.6f, 19f)
            moveTo(4f, 12.4f)
            curveTo(7.65f, 12.4f, 10.6f, 15.35f, 10.6f, 19f)
            // Haste da nota
            moveTo(14.5f, 13.5f)
            lineTo(14.5f, 8.5f)
            lineTo(17f, 9.2f)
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
            // Ponto do canto
            moveTo(4.6f, 17.5f)
            curveTo(5.1f, 17.5f, 5.5f, 17.9f, 5.5f, 18.4f)
            curveTo(5.5f, 18.9f, 5.1f, 19.3f, 4.6f, 19.3f)
            curveTo(4.1f, 19.3f, 3.7f, 18.9f, 3.7f, 18.4f)
            curveTo(3.7f, 17.9f, 4.1f, 17.5f, 4.6f, 17.5f)
            close()
            // Cabeça da nota
            moveTo(13.3f, 12.55f)
            curveTo(13.99f, 12.55f, 14.55f, 13.11f, 14.55f, 13.8f)
            curveTo(14.55f, 14.49f, 13.99f, 15.05f, 13.3f, 15.05f)
            curveTo(12.61f, 15.05f, 12.05f, 14.49f, 12.05f, 13.8f)
            curveTo(12.05f, 13.11f, 12.61f, 12.55f, 13.3f, 12.55f)
            close()
          }
        }
        .buildSimpIcon()
    return _MusicCast!!
  }

private var _MusicCast: ImageVector? = null
