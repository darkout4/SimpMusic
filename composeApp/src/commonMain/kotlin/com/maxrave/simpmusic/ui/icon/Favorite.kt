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
val SimpIcons.Favorite: ImageVector
  get() {
    if (_Favorite != null) {
      return _Favorite!!
    }
    _Favorite =
      ImageVector.Builder(
          name = "Favorite",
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
            moveTo(12f, 6.8f)
            curveTo(14.5f, 3.6f, 20.5f, 4.5f, 20.5f, 9.2f)
            curveTo(20.5f, 13.5f, 15.8f, 16.6f, 12f, 19.6f)
            curveTo(8.2f, 16.6f, 3.5f, 13.5f, 3.5f, 9.2f)
            curveTo(3.5f, 4.5f, 9.5f, 3.6f, 12f, 6.8f)
            close()
          }
        }
        .buildSimpIcon()
    return _Favorite!!
  }

private var _Favorite: ImageVector? = null
