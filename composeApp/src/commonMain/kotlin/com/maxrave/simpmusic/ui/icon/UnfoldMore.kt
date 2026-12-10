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
val SimpIcons.UnfoldMore: ImageVector
  get() {
    if (_UnfoldMore != null) {
      return _UnfoldMore!!
    }
    _UnfoldMore =
      ImageVector.Builder(
          name = "UnfoldMore",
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
            moveTo(7.5f, 9.5f)
            lineTo(12f, 5f)
            lineTo(16.5f, 9.5f)
            moveTo(7.5f, 14.5f)
            lineTo(12f, 19f)
            lineTo(16.5f, 14.5f)
          }
        }
        .buildSimpIcon()
    return _UnfoldMore!!
  }

private var _UnfoldMore: ImageVector? = null
