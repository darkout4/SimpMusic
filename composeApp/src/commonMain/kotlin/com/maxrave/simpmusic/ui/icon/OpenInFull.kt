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
val SimpIcons.OpenInFull: ImageVector
  get() {
    if (_OpenInFull != null) {
      return _OpenInFull!!
    }
    _OpenInFull =
      ImageVector.Builder(
          name = "OpenInFull",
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
            moveTo(14f, 10f)
            lineTo(19.5f, 4.5f)
            moveTo(14.5f, 4.5f)
            lineTo(19.5f, 4.5f)
            lineTo(19.5f, 9.5f)
            moveTo(10f, 14f)
            lineTo(4.5f, 19.5f)
            moveTo(4.5f, 14.5f)
            lineTo(4.5f, 19.5f)
            lineTo(9.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _OpenInFull!!
  }

private var _OpenInFull: ImageVector? = null
