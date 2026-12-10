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
val SimpIcons.Home: ImageVector
  get() {
    if (_Home != null) {
      return _Home!!
    }
    _Home =
      ImageVector.Builder(
          name = "Home",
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
            moveTo(12f, 3f)
            lineTo(4f, 9.3f)
            lineTo(4f, 20f)
            lineTo(9.5f, 20f)
            lineTo(9.5f, 13.5f)
            lineTo(14.5f, 13.5f)
            lineTo(14.5f, 20f)
            lineTo(20f, 20f)
            lineTo(20f, 9.3f)
            close()
          }
        }
        .buildSimpIcon()
    return _Home!!
  }

private var _Home: ImageVector? = null
