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
val SimpIcons.Speed: ImageVector
  get() {
    if (_Speed != null) {
      return _Speed!!
    }
    _Speed =
      ImageVector.Builder(
          name = "Speed",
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
            moveTo(5.07f, 17f)
            curveTo(4.37f, 15.79f, 4f, 14.4f, 4f, 13f)
            curveTo(4f, 8.58f, 7.58f, 5f, 12f, 5f)
            curveTo(16.42f, 5f, 20f, 8.58f, 20f, 13f)
            curveTo(20f, 14.4f, 19.63f, 15.79f, 18.93f, 17f)
            moveTo(12.9f, 13.2f)
            lineTo(16.2f, 9.8f)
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
            moveTo(12f, 12.85f)
            curveTo(12.75f, 12.85f, 13.35f, 13.45f, 13.35f, 14.2f)
            curveTo(13.35f, 14.95f, 12.75f, 15.55f, 12f, 15.55f)
            curveTo(11.25f, 15.55f, 10.65f, 14.95f, 10.65f, 14.2f)
            curveTo(10.65f, 13.45f, 11.25f, 12.85f, 12f, 12.85f)
            close()
          }
        }
        .buildSimpIcon()
    return _Speed!!
  }

private var _Speed: ImageVector? = null
