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
val SimpIcons.History: ImageVector
  get() {
    if (_History != null) {
      return _History!!
    }
    _History =
      ImageVector.Builder(
          name = "History",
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
            moveTo(4.75f, 8.62f)
            curveTo(6.3f, 5.7f, 9f, 4f, 12f, 4f)
            curveTo(16.42f, 4f, 20f, 7.58f, 20f, 12f)
            curveTo(20f, 16.42f, 16.42f, 20f, 12f, 20f)
            curveTo(9.4f, 20f, 7.3f, 18.8f, 6.1f, 17.3f)
            moveTo(4.4f, 5.5f)
            lineTo(4.75f, 8.62f)
            lineTo(7.9f, 8.3f)
            moveTo(12f, 7.8f)
            lineTo(12f, 12f)
            lineTo(14.8f, 14.3f)
          }
        }
        .buildSimpIcon()
    return _History!!
  }

private var _History: ImageVector? = null
