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
val SimpIcons.Update: ImageVector
  get() {
    if (_Update != null) {
      return _Update!!
    }
    _Update =
      ImageVector.Builder(
          name = "Update",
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
            strokeLineWidth = 1.75f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(17.7f, 17.3f)
            curveTo(16.2f, 18.8f, 14.2f, 19.8f, 12f, 19.8f)
            curveTo(7.69f, 19.8f, 4.2f, 16.31f, 4.2f, 12f)
            curveTo(4.2f, 7.69f, 7.69f, 4.2f, 12f, 4.2f)
            curveTo(15f, 4.2f, 17.6f, 5.9f, 19f, 8.6f)
            moveTo(19.4f, 5.5f)
            lineTo(19f, 8.6f)
            lineTo(15.9f, 8.3f)
            moveTo(12f, 8f)
            lineTo(12f, 12f)
            lineTo(14.7f, 14.2f)
          }
        }
        .buildSimpIcon()
    return _Update!!
  }

private var _Update: ImageVector? = null
