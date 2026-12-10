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
val SimpIcons.AddPhotoAlternate: ImageVector
  get() {
    if (_AddPhotoAlternate != null) {
      return _AddPhotoAlternate!!
    }
    _AddPhotoAlternate =
      ImageVector.Builder(
          name = "AddPhotoAlternate",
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
            moveTo(13f, 6.5f)
            lineTo(6f, 6.5f)
            quadTo(4.5f, 6.5f, 4.5f, 8f)
            lineTo(4.5f, 18f)
            quadTo(4.5f, 19.5f, 6f, 19.5f)
            lineTo(16f, 19.5f)
            quadTo(17.5f, 19.5f, 17.5f, 18f)
            lineTo(17.5f, 11f)
            moveTo(4.5f, 16.5f)
            lineTo(8.5f, 12.5f)
            lineTo(11.5f, 15.5f)
            lineTo(14f, 13.5f)
            lineTo(17.5f, 17f)
            moveTo(17.5f, 4.5f)
            lineTo(17.5f, 8.5f)
            moveTo(15.5f, 6.5f)
            lineTo(19.5f, 6.5f)
          }
        }
        .buildSimpIcon()
    return _AddPhotoAlternate!!
  }

private var _AddPhotoAlternate: ImageVector? = null
