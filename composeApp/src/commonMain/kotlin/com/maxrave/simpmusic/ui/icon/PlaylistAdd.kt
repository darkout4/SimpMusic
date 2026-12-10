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
val SimpIcons.PlaylistAdd: ImageVector
  get() {
    if (_PlaylistAdd != null) {
      return _PlaylistAdd!!
    }
    _PlaylistAdd =
      ImageVector.Builder(
          name = "PlaylistAdd",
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
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(4f, 6.5f)
            lineTo(17f, 6.5f)
            moveTo(4f, 11.5f)
            lineTo(17f, 11.5f)
            moveTo(4f, 16.5f)
            lineTo(11f, 16.5f)
            moveTo(16.5f, 13.5f)
            lineTo(16.5f, 19.5f)
            moveTo(13.5f, 16.5f)
            lineTo(19.5f, 16.5f)
          }
        }
        .buildSimpIcon()
    return _PlaylistAdd!!
  }

private var _PlaylistAdd: ImageVector? = null
