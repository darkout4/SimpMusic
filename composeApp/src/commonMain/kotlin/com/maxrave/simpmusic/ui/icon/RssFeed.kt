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
val SimpIcons.RssFeed: ImageVector
  get() {
    if (_RssFeed != null) {
      return _RssFeed!!
    }
    _RssFeed =
      ImageVector.Builder(
          name = "RssFeed",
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
            moveTo(6.2f, 16.2f)
            curveTo(7.08f, 16.2f, 7.8f, 16.92f, 7.8f, 17.8f)
            curveTo(7.8f, 18.68f, 7.08f, 19.4f, 6.2f, 19.4f)
            curveTo(5.32f, 19.4f, 4.6f, 18.68f, 4.6f, 17.8f)
            curveTo(4.6f, 16.92f, 5.32f, 16.2f, 6.2f, 16.2f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 1.9f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(5.5f, 12f)
            curveTo(9.09f, 12f, 12f, 14.91f, 12f, 18.5f)
            moveTo(5.5f, 5.5f)
            curveTo(12.68f, 5.5f, 18.5f, 11.32f, 18.5f, 18.5f)
          }
        }
        .buildSimpIcon()
    return _RssFeed!!
  }

private var _RssFeed: ImageVector? = null
