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
val SimpIcons.Star: ImageVector
  get() {
    if (_Star != null) {
      return _Star!!
    }
    _Star =
      ImageVector.Builder(
          name = "Star",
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
            moveTo(12f, 3.4f)
            lineTo(14.41f, 9.08f)
            lineTo(20.56f, 9.62f)
            lineTo(15.9f, 13.67f)
            lineTo(17.29f, 19.68f)
            lineTo(12f, 16.5f)
            lineTo(6.71f, 19.68f)
            lineTo(8.1f, 13.67f)
            lineTo(3.44f, 9.62f)
            lineTo(9.59f, 9.08f)
            close()
          }
        }
        .buildSimpIcon()
    return _Star!!
  }

private var _Star: ImageVector? = null
