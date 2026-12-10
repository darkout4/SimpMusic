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
val SimpIcons.ReceiptLong: ImageVector
  get() {
    if (_ReceiptLong != null) {
      return _ReceiptLong!!
    }
    _ReceiptLong =
      ImageVector.Builder(
          name = "ReceiptLong",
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
            moveTo(5.5f, 19.5f)
            lineTo(5.5f, 6f)
            quadTo(5.5f, 4f, 7.5f, 4f)
            lineTo(16.5f, 4f)
            quadTo(18.5f, 4f, 18.5f, 6f)
            lineTo(18.5f, 19.5f)
            lineTo(16.33f, 17.8f)
            lineTo(14.17f, 19.5f)
            lineTo(12f, 17.8f)
            lineTo(9.83f, 19.5f)
            lineTo(7.67f, 17.8f)
            close()
            moveTo(8.5f, 8.5f)
            lineTo(15.5f, 8.5f)
            moveTo(8.5f, 12f)
            lineTo(15.5f, 12f)
            moveTo(8.5f, 15.2f)
            lineTo(12.5f, 15.2f)
          }
        }
        .buildSimpIcon()
    return _ReceiptLong!!
  }

private var _ReceiptLong: ImageVector? = null
