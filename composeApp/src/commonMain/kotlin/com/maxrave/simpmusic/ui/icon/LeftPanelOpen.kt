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
val SimpIcons.LeftPanelOpen: ImageVector
  get() {
    if (_LeftPanelOpen != null) {
      return _LeftPanelOpen!!
    }
    _LeftPanelOpen =
      ImageVector.Builder(
          name = "LeftPanelOpen",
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
            moveTo(6f, 4.5f)
            lineTo(18f, 4.5f)
            quadTo(20f, 4.5f, 20f, 6.5f)
            lineTo(20f, 17.5f)
            quadTo(20f, 19.5f, 18f, 19.5f)
            lineTo(6f, 19.5f)
            quadTo(4f, 19.5f, 4f, 17.5f)
            lineTo(4f, 6.5f)
            quadTo(4f, 4.5f, 6f, 4.5f)
            close()
            moveTo(9.5f, 4.5f)
            lineTo(9.5f, 19.5f)
            moveTo(13.6f, 9.5f)
            lineTo(16.1f, 12f)
            lineTo(13.6f, 14.5f)
          }
        }
        .buildSimpIcon()
    return _LeftPanelOpen!!
  }

private var _LeftPanelOpen: ImageVector? = null
