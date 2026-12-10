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
val SimpIcons.PersonAdd: ImageVector
  get() {
    if (_PersonAdd != null) {
      return _PersonAdd!!
    }
    _PersonAdd =
      ImageVector.Builder(
          name = "PersonAdd",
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
            moveTo(9.5f, 4.8f)
            curveTo(11.27f, 4.8f, 12.7f, 6.23f, 12.7f, 8f)
            curveTo(12.7f, 9.77f, 11.27f, 11.2f, 9.5f, 11.2f)
            curveTo(7.73f, 11.2f, 6.3f, 9.77f, 6.3f, 8f)
            curveTo(6.3f, 6.23f, 7.73f, 4.8f, 9.5f, 4.8f)
            close()
            moveTo(3.8f, 19.5f)
            curveTo(3.8f, 16f, 6.2f, 14.2f, 9.5f, 14.2f)
            curveTo(12.8f, 14.2f, 15.2f, 16f, 15.2f, 19.5f)
            moveTo(18f, 7f)
            lineTo(18f, 12f)
            moveTo(15.5f, 9.5f)
            lineTo(20.5f, 9.5f)
          }
        }
        .buildSimpIcon()
    return _PersonAdd!!
  }

private var _PersonAdd: ImageVector? = null
