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
val SimpIcons.Sensors: ImageVector
  get() {
    if (_Sensors != null) {
      return _Sensors!!
    }
    _Sensors =
      ImageVector.Builder(
          name = "Sensors",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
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
            moveTo(12f, 10.5f)
            curveTo(12.83f, 10.5f, 13.5f, 11.17f, 13.5f, 12f)
            curveTo(13.5f, 12.83f, 12.83f, 13.5f, 12f, 13.5f)
            curveTo(11.17f, 13.5f, 10.5f, 12.83f, 10.5f, 12f)
            curveTo(10.5f, 11.17f, 11.17f, 10.5f, 12f, 10.5f)
            close()
          }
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
            // Ondas interiores
            moveTo(15.18f, 8.82f)
            curveTo(16.94f, 10.58f, 16.94f, 13.42f, 15.18f, 15.18f)
            moveTo(8.82f, 8.82f)
            curveTo(7.06f, 10.58f, 7.06f, 13.42f, 8.82f, 15.18f)
            // Ondas exteriores
            moveTo(17.35f, 6.06f)
            curveTo(20.6f, 9.35f, 20.6f, 14.65f, 17.35f, 17.94f)
            moveTo(6.65f, 6.06f)
            curveTo(3.4f, 9.35f, 3.4f, 14.65f, 6.65f, 17.94f)
          }
        }
        .buildSimpIcon()
    return _Sensors!!
  }

private var _Sensors: ImageVector? = null
