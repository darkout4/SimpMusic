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
val SimpIcons.Notifications: ImageVector
  get() {
    if (_Notifications != null) {
      return _Notifications!!
    }
    _Notifications =
      ImageVector.Builder(
          name = "Notifications",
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
            moveTo(12f, 3.3f)
            lineTo(12f, 4.5f)
            moveTo(12f, 4.5f)
            curveTo(15.4f, 4.5f, 17.8f, 6.8f, 17.8f, 10.5f)
            curveTo(17.8f, 13.8f, 19f, 15.3f, 19.8f, 16.5f)
            lineTo(4.2f, 16.5f)
            curveTo(5f, 15.3f, 6.2f, 13.8f, 6.2f, 10.5f)
            curveTo(6.2f, 6.8f, 8.6f, 4.5f, 12f, 4.5f)
            close()
            moveTo(9.8f, 18.2f)
            curveTo(10.3f, 19.3f, 11.1f, 19.8f, 12f, 19.8f)
            curveTo(12.9f, 19.8f, 13.7f, 19.3f, 14.2f, 18.2f)
          }
        }
        .buildSimpIcon()
    return _Notifications!!
  }

private var _Notifications: ImageVector? = null
