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
val SimpIcons.KeyboardDoubleArrowDown: ImageVector
  get() {
    if (_KeyboardDoubleArrowDown != null) {
      return _KeyboardDoubleArrowDown!!
    }
    _KeyboardDoubleArrowDown =
      ImageVector.Builder(
          name = "KeyboardDoubleArrowDown",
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
            moveTo(6.5f, 6.2f)
            lineTo(12f, 11.7f)
            lineTo(17.5f, 6.2f)
            moveTo(6.5f, 12.3f)
            lineTo(12f, 17.8f)
            lineTo(17.5f, 12.3f)
          }
        }
        .buildSimpIcon()
    return _KeyboardDoubleArrowDown!!
  }

private var _KeyboardDoubleArrowDown: ImageVector? = null
