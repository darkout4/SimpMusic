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
val SimpIcons.CalendarToday: ImageVector
  get() {
    if (_CalendarToday != null) {
      return _CalendarToday!!
    }
    _CalendarToday =
      ImageVector.Builder(
          name = "CalendarToday",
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
            moveTo(6.5f, 5.5f)
            lineTo(17.5f, 5.5f)
            quadTo(19.5f, 5.5f, 19.5f, 7.5f)
            lineTo(19.5f, 17.5f)
            quadTo(19.5f, 19.5f, 17.5f, 19.5f)
            lineTo(6.5f, 19.5f)
            quadTo(4.5f, 19.5f, 4.5f, 17.5f)
            lineTo(4.5f, 7.5f)
            quadTo(4.5f, 5.5f, 6.5f, 5.5f)
            close()
            moveTo(8.5f, 3.8f)
            lineTo(8.5f, 7f)
            moveTo(15.5f, 3.8f)
            lineTo(15.5f, 7f)
            moveTo(4.5f, 10f)
            lineTo(19.5f, 10f)
          }
        }
        .buildSimpIcon()
    return _CalendarToday!!
  }

private var _CalendarToday: ImageVector? = null
