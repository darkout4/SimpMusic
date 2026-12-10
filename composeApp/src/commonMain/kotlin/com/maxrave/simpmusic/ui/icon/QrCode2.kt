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
val SimpIcons.QrCode2: ImageVector
  get() {
    if (_QrCode2 != null) {
      return _QrCode2!!
    }
    _QrCode2 =
      ImageVector.Builder(
          name = "QrCode2",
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
            // Canto superior esquerdo
            moveTo(5f, 4f)
            lineTo(9.5f, 4f)
            quadTo(10.5f, 4f, 10.5f, 5f)
            lineTo(10.5f, 9.5f)
            quadTo(10.5f, 10.5f, 9.5f, 10.5f)
            lineTo(5f, 10.5f)
            quadTo(4f, 10.5f, 4f, 9.5f)
            lineTo(4f, 5f)
            quadTo(4f, 4f, 5f, 4f)
            close()
            // Canto superior direito
            moveTo(14.5f, 4f)
            lineTo(19f, 4f)
            quadTo(20f, 4f, 20f, 5f)
            lineTo(20f, 9.5f)
            quadTo(20f, 10.5f, 19f, 10.5f)
            lineTo(14.5f, 10.5f)
            quadTo(13.5f, 10.5f, 13.5f, 9.5f)
            lineTo(13.5f, 5f)
            quadTo(13.5f, 4f, 14.5f, 4f)
            close()
            // Canto inferior esquerdo
            moveTo(5f, 13.5f)
            lineTo(9.5f, 13.5f)
            quadTo(10.5f, 13.5f, 10.5f, 14.5f)
            lineTo(10.5f, 19f)
            quadTo(10.5f, 20f, 9.5f, 20f)
            lineTo(5f, 20f)
            quadTo(4f, 20f, 4f, 19f)
            lineTo(4f, 14.5f)
            quadTo(4f, 13.5f, 5f, 13.5f)
            close()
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
            // Centros dos 3 cantos
            moveTo(6.4f, 6.4f)
            lineTo(8.1f, 6.4f)
            lineTo(8.1f, 8.1f)
            lineTo(6.4f, 8.1f)
            close()
            moveTo(15.9f, 6.4f)
            lineTo(17.6f, 6.4f)
            lineTo(17.6f, 8.1f)
            lineTo(15.9f, 8.1f)
            close()
            moveTo(6.4f, 15.9f)
            lineTo(8.1f, 15.9f)
            lineTo(8.1f, 17.6f)
            lineTo(6.4f, 17.6f)
            close()
            // Módulos inferiores direitos
            moveTo(13.5f, 13.5f)
            lineTo(15.7f, 13.5f)
            lineTo(15.7f, 15.7f)
            lineTo(13.5f, 15.7f)
            close()
            moveTo(17.8f, 13.5f)
            lineTo(20f, 13.5f)
            lineTo(20f, 15.7f)
            lineTo(17.8f, 15.7f)
            close()
            moveTo(15.7f, 15.7f)
            lineTo(17.8f, 15.7f)
            lineTo(17.8f, 17.8f)
            lineTo(15.7f, 17.8f)
            close()
            moveTo(13.5f, 17.8f)
            lineTo(15.7f, 17.8f)
            lineTo(15.7f, 20f)
            lineTo(13.5f, 20f)
            close()
            moveTo(17.8f, 17.8f)
            lineTo(20f, 17.8f)
            lineTo(20f, 20f)
            lineTo(17.8f, 20f)
            close()
          }
        }
        .buildSimpIcon()
    return _QrCode2!!
  }

private var _QrCode2: ImageVector? = null
