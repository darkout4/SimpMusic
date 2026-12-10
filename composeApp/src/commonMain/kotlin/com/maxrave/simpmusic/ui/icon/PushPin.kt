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
val SimpIcons.PushPin: ImageVector
  get() {
    if (_PushPin != null) {
      return _PushPin!!
    }
    _PushPin =
      ImageVector.Builder(
          name = "PushPin",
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
            moveTo(13.8f, 4.8f)
            lineTo(19.2f, 10.2f)
            lineTo(16.3f, 11.3f)
            lineTo(12.3f, 15.3f)
            lineTo(12.8f, 17.8f)
            lineTo(6.2f, 11.2f)
            lineTo(8.7f, 11.7f)
            lineTo(12.7f, 7.7f)
            close()
            moveTo(9.5f, 14.5f)
            lineTo(4.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _PushPin!!
  }

private var _PushPin: ImageVector? = null
