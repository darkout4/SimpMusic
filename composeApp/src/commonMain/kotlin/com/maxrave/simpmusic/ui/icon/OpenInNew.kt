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
val SimpIcons.OpenInNew: ImageVector
  get() {
    if (_OpenInNew != null) {
      return _OpenInNew!!
    }
    _OpenInNew =
      ImageVector.Builder(
          name = "OpenInNew",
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
            moveTo(11f, 6.5f)
            lineTo(6.5f, 6.5f)
            quadTo(4.5f, 6.5f, 4.5f, 8.5f)
            lineTo(4.5f, 17.5f)
            quadTo(4.5f, 19.5f, 6.5f, 19.5f)
            lineTo(15.5f, 19.5f)
            quadTo(17.5f, 19.5f, 17.5f, 17.5f)
            lineTo(17.5f, 13f)
            moveTo(11.5f, 12.5f)
            lineTo(19.5f, 4.5f)
            moveTo(14.5f, 4.5f)
            lineTo(19.5f, 4.5f)
            lineTo(19.5f, 9.5f)
          }
        }
        .buildSimpIcon()
    return _OpenInNew!!
  }

private var _OpenInNew: ImageVector? = null
