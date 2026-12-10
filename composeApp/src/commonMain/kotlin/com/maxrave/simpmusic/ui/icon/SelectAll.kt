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
val SimpIcons.SelectAll: ImageVector
  get() {
    if (_SelectAll != null) {
      return _SelectAll!!
    }
    _SelectAll =
      ImageVector.Builder(
          name = "SelectAll",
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
            // Cantos
            moveTo(4.5f, 8f)
            lineTo(4.5f, 5.7f)
            quadTo(4.5f, 4.5f, 5.7f, 4.5f)
            lineTo(8f, 4.5f)
            moveTo(16f, 4.5f)
            lineTo(18.3f, 4.5f)
            quadTo(19.5f, 4.5f, 19.5f, 5.7f)
            lineTo(19.5f, 8f)
            moveTo(19.5f, 16f)
            lineTo(19.5f, 18.3f)
            quadTo(19.5f, 19.5f, 18.3f, 19.5f)
            lineTo(16f, 19.5f)
            moveTo(8f, 19.5f)
            lineTo(5.7f, 19.5f)
            quadTo(4.5f, 19.5f, 4.5f, 18.3f)
            lineTo(4.5f, 16f)
            // Traços médios
            moveTo(11f, 4.5f)
            lineTo(13f, 4.5f)
            moveTo(19.5f, 11f)
            lineTo(19.5f, 13f)
            moveTo(11f, 19.5f)
            lineTo(13f, 19.5f)
            moveTo(4.5f, 11f)
            lineTo(4.5f, 13f)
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
            moveTo(9.7f, 8.5f)
            lineTo(14.3f, 8.5f)
            quadTo(15.5f, 8.5f, 15.5f, 9.7f)
            lineTo(15.5f, 14.3f)
            quadTo(15.5f, 15.5f, 14.3f, 15.5f)
            lineTo(9.7f, 15.5f)
            quadTo(8.5f, 15.5f, 8.5f, 14.3f)
            lineTo(8.5f, 9.7f)
            quadTo(8.5f, 8.5f, 9.7f, 8.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _SelectAll!!
  }

private var _SelectAll: ImageVector? = null
