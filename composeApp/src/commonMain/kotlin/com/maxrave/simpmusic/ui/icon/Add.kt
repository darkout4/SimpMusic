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
val SimpIcons.Add: ImageVector
  get() {
    if (_Add != null) {
      return _Add!!
    }
    _Add =
      ImageVector.Builder(
          name = "Add",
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
            moveTo(11.1f, 4.5f)
            lineTo(12.9f, 4.5f)
            lineTo(12.9f, 11.1f)
            lineTo(19.5f, 11.1f)
            lineTo(19.5f, 12.9f)
            lineTo(12.9f, 12.9f)
            lineTo(12.9f, 19.5f)
            lineTo(11.1f, 19.5f)
            lineTo(11.1f, 12.9f)
            lineTo(4.5f, 12.9f)
            lineTo(4.5f, 11.1f)
            lineTo(11.1f, 11.1f)
            close()
          }
        }
        .buildSimpIcon()
    return _Add!!
  }

private var _Add: ImageVector? = null
