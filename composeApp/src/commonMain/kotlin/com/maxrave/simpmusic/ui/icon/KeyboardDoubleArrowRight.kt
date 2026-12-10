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
val SimpIcons.KeyboardDoubleArrowRight: ImageVector
  get() {
    if (_KeyboardDoubleArrowRight != null) {
      return _KeyboardDoubleArrowRight!!
    }
    _KeyboardDoubleArrowRight =
      ImageVector.Builder(
          name = "KeyboardDoubleArrowRight",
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
            moveTo(6.2f, 6.5f)
            lineTo(11.7f, 12f)
            lineTo(6.2f, 17.5f)
            moveTo(12.3f, 6.5f)
            lineTo(17.8f, 12f)
            lineTo(12.3f, 17.5f)
          }
        }
        .buildSimpIcon()
    return _KeyboardDoubleArrowRight!!
  }

private var _KeyboardDoubleArrowRight: ImageVector? = null
