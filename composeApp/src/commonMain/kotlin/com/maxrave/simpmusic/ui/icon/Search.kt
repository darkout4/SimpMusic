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
val SimpIcons.Search: ImageVector
  get() {
    if (_Search != null) {
      return _Search!!
    }
    _Search =
      ImageVector.Builder(
          name = "Search",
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
            // Anel exterior
            moveTo(10.5f, 3.5f)
            curveTo(14.37f, 3.5f, 17.5f, 6.63f, 17.5f, 10.5f)
            curveTo(17.5f, 14.37f, 14.37f, 17.5f, 10.5f, 17.5f)
            curveTo(6.63f, 17.5f, 3.5f, 14.37f, 3.5f, 10.5f)
            curveTo(3.5f, 6.63f, 6.63f, 3.5f, 10.5f, 3.5f)
            close()
            // Recorte interior
            moveTo(10.5f, 5.5f)
            curveTo(7.74f, 5.5f, 5.5f, 7.74f, 5.5f, 10.5f)
            curveTo(5.5f, 13.26f, 7.74f, 15.5f, 10.5f, 15.5f)
            curveTo(13.26f, 15.5f, 15.5f, 13.26f, 15.5f, 10.5f)
            curveTo(15.5f, 7.74f, 13.26f, 5.5f, 10.5f, 5.5f)
            close()
            // Cabo
            moveTo(15.51f, 14.09f)
            lineTo(20f, 18.58f)
            quadTo(20.7f, 19.29f, 20f, 20f)
            quadTo(19.29f, 20.7f, 18.58f, 20f)
            lineTo(14.09f, 15.51f)
            close()
          }
        }
        .buildSimpIcon()
    return _Search!!
  }

private var _Search: ImageVector? = null
