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
val SimpIcons.Album: ImageVector
  get() {
    if (_Album != null) {
      return _Album!!
    }
    _Album =
      ImageVector.Builder(
          name = "Album",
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
            // Aro exterior
            moveTo(12f, 3f)
            curveTo(16.97f, 3f, 21f, 7.03f, 21f, 12f)
            curveTo(21f, 16.97f, 16.97f, 21f, 12f, 21f)
            curveTo(7.03f, 21f, 3f, 16.97f, 3f, 12f)
            curveTo(3f, 7.03f, 7.03f, 3f, 12f, 3f)
            close()
            moveTo(12f, 4.7f)
            curveTo(7.97f, 4.7f, 4.7f, 7.97f, 4.7f, 12f)
            curveTo(4.7f, 16.03f, 7.97f, 19.3f, 12f, 19.3f)
            curveTo(16.03f, 19.3f, 19.3f, 16.03f, 19.3f, 12f)
            curveTo(19.3f, 7.97f, 16.03f, 4.7f, 12f, 4.7f)
            close()
            // Centro do disco
            moveTo(12f, 8.5f)
            curveTo(13.93f, 8.5f, 15.5f, 10.07f, 15.5f, 12f)
            curveTo(15.5f, 13.93f, 13.93f, 15.5f, 12f, 15.5f)
            curveTo(10.07f, 15.5f, 8.5f, 13.93f, 8.5f, 12f)
            curveTo(8.5f, 10.07f, 10.07f, 8.5f, 12f, 8.5f)
            close()
            moveTo(12f, 10.4f)
            curveTo(11.12f, 10.4f, 10.4f, 11.12f, 10.4f, 12f)
            curveTo(10.4f, 12.88f, 11.12f, 13.6f, 12f, 13.6f)
            curveTo(12.88f, 13.6f, 13.6f, 12.88f, 13.6f, 12f)
            curveTo(13.6f, 11.12f, 12.88f, 10.4f, 12f, 10.4f)
            close()
          }
        }
        .buildSimpIcon()
    return _Album!!
  }

private var _Album: ImageVector? = null
