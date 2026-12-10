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
val SimpIcons.QrCodeScanner: ImageVector
  get() {
    if (_QrCodeScanner != null) {
      return _QrCodeScanner!!
    }
    _QrCodeScanner =
      ImageVector.Builder(
          name = "QrCodeScanner",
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
            // Moldura dos 4 cantos
            moveTo(4f, 8.5f)
            lineTo(4f, 5.5f)
            quadTo(4f, 4f, 5.5f, 4f)
            lineTo(8.5f, 4f)
            moveTo(15.5f, 4f)
            lineTo(18.5f, 4f)
            quadTo(20f, 4f, 20f, 5.5f)
            lineTo(20f, 8.5f)
            moveTo(20f, 15.5f)
            lineTo(20f, 18.5f)
            quadTo(20f, 20f, 18.5f, 20f)
            lineTo(15.5f, 20f)
            moveTo(8.5f, 20f)
            lineTo(5.5f, 20f)
            quadTo(4f, 20f, 4f, 18.5f)
            lineTo(4f, 15.5f)
            // Quadrados interiores
            moveTo(7.5f, 7.5f)
            lineTo(10.8f, 7.5f)
            lineTo(10.8f, 10.8f)
            lineTo(7.5f, 10.8f)
            close()
            moveTo(13.2f, 7.5f)
            lineTo(16.5f, 7.5f)
            lineTo(16.5f, 10.8f)
            lineTo(13.2f, 10.8f)
            close()
            moveTo(7.5f, 13.2f)
            lineTo(10.8f, 13.2f)
            lineTo(10.8f, 16.5f)
            lineTo(7.5f, 16.5f)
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
            moveTo(13.6f, 13.6f)
            lineTo(16.1f, 13.6f)
            lineTo(16.1f, 16.1f)
            lineTo(13.6f, 16.1f)
            close()
          }
        }
        .buildSimpIcon()
    return _QrCodeScanner!!
  }

private var _QrCodeScanner: ImageVector? = null
