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
val SimpIcons.ArrowBackIosNew: ImageVector
  get() {
    if (_ArrowBackIosNew != null) {
      return _ArrowBackIosNew!!
    }
    _ArrowBackIosNew =
      ImageVector.Builder(
          name = "ArrowBackIosNew",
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
            moveTo(14.6f, 5f)
            lineTo(15.9f, 6.3f)
            lineTo(10.2f, 12f)
            lineTo(15.9f, 17.7f)
            lineTo(14.6f, 19f)
            lineTo(7.6f, 12f)
            close()
          }
        }
        .buildSimpIcon()
    return _ArrowBackIosNew!!
  }

private var _ArrowBackIosNew: ImageVector? = null
