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
val SimpIcons.Lyrics: ImageVector
  get() {
    if (_Lyrics != null) {
      return _Lyrics!!
    }
    _Lyrics =
      ImageVector.Builder(
          name = "Lyrics",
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
            moveTo(6f, 4.5f)
            lineTo(18f, 4.5f)
            quadTo(20f, 4.5f, 20f, 6.5f)
            lineTo(20f, 14.5f)
            quadTo(20f, 16.5f, 18f, 16.5f)
            lineTo(8f, 16.5f)
            lineTo(4.5f, 19.5f)
            quadTo(4f, 19.9f, 4f, 19.2f)
            lineTo(4f, 6.5f)
            quadTo(4f, 4.5f, 6f, 4.5f)
            close()
            moveTo(7.2f, 9f)
            lineTo(12f, 9f)
            moveTo(7.2f, 12.2f)
            lineTo(11f, 12.2f)
            moveTo(15.5f, 12.2f)
            lineTo(15.5f, 7.8f)
            lineTo(17.5f, 8.5f)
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
            moveTo(14.5f, 11.35f)
            curveTo(15.14f, 11.35f, 15.65f, 11.86f, 15.65f, 12.5f)
            curveTo(15.65f, 13.14f, 15.14f, 13.65f, 14.5f, 13.65f)
            curveTo(13.86f, 13.65f, 13.35f, 13.14f, 13.35f, 12.5f)
            curveTo(13.35f, 11.86f, 13.86f, 11.35f, 14.5f, 11.35f)
            close()
          }
        }
        .buildSimpIcon()
    return _Lyrics!!
  }

private var _Lyrics: ImageVector? = null
