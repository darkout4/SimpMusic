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
val SimpIcons.PictureInPictureAlt: ImageVector
  get() {
    if (_PictureInPictureAlt != null) {
      return _PictureInPictureAlt!!
    }
    _PictureInPictureAlt =
      ImageVector.Builder(
          name = "PictureInPictureAlt",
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
            moveTo(5.5f, 5f)
            lineTo(18.5f, 5f)
            quadTo(20.5f, 5f, 20.5f, 7f)
            lineTo(20.5f, 17f)
            quadTo(20.5f, 19f, 18.5f, 19f)
            lineTo(5.5f, 19f)
            quadTo(3.5f, 19f, 3.5f, 17f)
            lineTo(3.5f, 7f)
            quadTo(3.5f, 5f, 5.5f, 5f)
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
            moveTo(12.5f, 11.5f)
            lineTo(17f, 11.5f)
            quadTo(18f, 11.5f, 18f, 12.5f)
            lineTo(18f, 15.5f)
            quadTo(18f, 16.5f, 17f, 16.5f)
            lineTo(12.5f, 16.5f)
            quadTo(11.5f, 16.5f, 11.5f, 15.5f)
            lineTo(11.5f, 12.5f)
            quadTo(11.5f, 11.5f, 12.5f, 11.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _PictureInPictureAlt!!
  }

private var _PictureInPictureAlt: ImageVector? = null
