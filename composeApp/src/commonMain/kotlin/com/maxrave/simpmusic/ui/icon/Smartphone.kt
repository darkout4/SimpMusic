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
val SimpIcons.Smartphone: ImageVector
  get() {
    if (_Smartphone != null) {
      return _Smartphone!!
    }
    _Smartphone =
      ImageVector.Builder(
          name = "Smartphone",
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
            moveTo(9f, 3.5f)
            lineTo(15f, 3.5f)
            quadTo(17f, 3.5f, 17f, 5.5f)
            lineTo(17f, 18.5f)
            quadTo(17f, 20.5f, 15f, 20.5f)
            lineTo(9f, 20.5f)
            quadTo(7f, 20.5f, 7f, 18.5f)
            lineTo(7f, 5.5f)
            quadTo(7f, 3.5f, 9f, 3.5f)
            close()
            moveTo(11f, 17.8f)
            lineTo(13f, 17.8f)
          }
        }
        .buildSimpIcon()
    return _Smartphone!!
  }

private var _Smartphone: ImageVector? = null
