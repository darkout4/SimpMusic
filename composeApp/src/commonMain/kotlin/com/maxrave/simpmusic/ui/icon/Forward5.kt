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
val SimpIcons.Forward5: ImageVector
  get() {
    if (_Forward5 != null) {
      return _Forward5!!
    }
    _Forward5 =
      ImageVector.Builder(
          name = "Forward5",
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
            // Arco circular
            moveTo(19.2f, 13f)
            curveTo(19.2f, 16.98f, 15.98f, 20.2f, 12f, 20.2f)
            curveTo(8.02f, 20.2f, 4.8f, 16.98f, 4.8f, 13f)
            curveTo(4.8f, 9.02f, 8.02f, 5.8f, 12f, 5.8f)
            lineTo(13.6f, 5.8f)
            // Ponta da seta
            moveTo(11.3f, 3.6f)
            lineTo(13.7f, 5.8f)
            lineTo(11.3f, 8f)
            // Número 5 central
            moveTo(13.6f, 10.5f)
            lineTo(10.5f, 10.5f)
            lineTo(10.3f, 13f)
            quadTo(11.3f, 12.6f, 12.3f, 12.7f)
            curveTo(13.9f, 12.9f, 14f, 15.7f, 12f, 15.9f)
            quadTo(10.8f, 16f, 10.2f, 15.3f)
          }
        }
        .buildSimpIcon()
    return _Forward5!!
  }

private var _Forward5: ImageVector? = null
