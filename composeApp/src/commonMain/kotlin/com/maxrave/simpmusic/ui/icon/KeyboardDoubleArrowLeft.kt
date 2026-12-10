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
val SimpIcons.KeyboardDoubleArrowLeft: ImageVector
  get() {
    if (_KeyboardDoubleArrowLeft != null) {
      return _KeyboardDoubleArrowLeft!!
    }
    _KeyboardDoubleArrowLeft =
      ImageVector.Builder(
          name = "KeyboardDoubleArrowLeft",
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
            moveTo(11.7f, 6.5f)
            lineTo(6.2f, 12f)
            lineTo(11.7f, 17.5f)
            moveTo(17.8f, 6.5f)
            lineTo(12.3f, 12f)
            lineTo(17.8f, 17.5f)
          }
        }
        .buildSimpIcon()
    return _KeyboardDoubleArrowLeft!!
  }

private var _KeyboardDoubleArrowLeft: ImageVector? = null
