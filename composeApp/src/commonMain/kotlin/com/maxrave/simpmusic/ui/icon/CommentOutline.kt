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
val SimpIcons.CommentOutline: ImageVector
  get() {
    if (_CommentOutline != null) {
      return _CommentOutline!!
    }
    _CommentOutline =
      ImageVector.Builder(
          name = "CommentOutline",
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
            moveTo(6f, 4.5f)
            lineTo(18f, 4.5f)
            quadTo(20f, 4.5f, 20f, 6.5f)
            lineTo(20f, 14.5f)
            quadTo(20f, 16.5f, 18f, 16.5f)
            lineTo(8f, 16.5f)
            lineTo(4.5f, 19.5f)
            quadTo(4f, 19.9f, 4f, 19.2f)
            lineTo(4f, 6.5f)
            quadTo(4f, 4.5f, 6f, 4.5f)
            close()
            moveTo(8f, 9f)
            lineTo(16f, 9f)
            moveTo(8f, 12.2f)
            lineTo(13.5f, 12.2f)
          }
        }
        .buildSimpIcon()
    return _CommentOutline!!
  }

private var _CommentOutline: ImageVector? = null
