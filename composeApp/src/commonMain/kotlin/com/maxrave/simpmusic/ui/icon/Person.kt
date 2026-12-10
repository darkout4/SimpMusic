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
val SimpIcons.Person: ImageVector
  get() {
    if (_Person != null) {
      return _Person!!
    }
    _Person =
      ImageVector.Builder(
          name = "Person",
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
            moveTo(12f, 4.5f)
            curveTo(13.93f, 4.5f, 15.5f, 6.07f, 15.5f, 8f)
            curveTo(15.5f, 9.93f, 13.93f, 11.5f, 12f, 11.5f)
            curveTo(10.07f, 11.5f, 8.5f, 9.93f, 8.5f, 8f)
            curveTo(8.5f, 6.07f, 10.07f, 4.5f, 12f, 4.5f)
            close()
            moveTo(5f, 19.5f)
            curveTo(5f, 16f, 8f, 14.2f, 12f, 14.2f)
            curveTo(16f, 14.2f, 19f, 16f, 19f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _Person!!
  }

private var _Person: ImageVector? = null
