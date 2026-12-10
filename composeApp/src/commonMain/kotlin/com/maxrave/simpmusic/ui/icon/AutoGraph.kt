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
val SimpIcons.AutoGraph: ImageVector
  get() {
    if (_AutoGraph != null) {
      return _AutoGraph!!
    }
    _AutoGraph =
      ImageVector.Builder(
          name = "AutoGraph",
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
            moveTo(4.5f, 17f)
            lineTo(9.5f, 11f)
            lineTo(14f, 14.5f)
            lineTo(19.5f, 7.5f)
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(6.5f, 4f)
            lineTo(7.2f, 5.8f)
            lineTo(9f, 6.5f)
            lineTo(7.2f, 7.2f)
            lineTo(6.5f, 9f)
            lineTo(5.8f, 7.2f)
            lineTo(4f, 6.5f)
            lineTo(5.8f, 5.8f)
            close()
          }
        }
        .buildSimpIcon()
    return _AutoGraph!!
  }

private var _AutoGraph: ImageVector? = null
