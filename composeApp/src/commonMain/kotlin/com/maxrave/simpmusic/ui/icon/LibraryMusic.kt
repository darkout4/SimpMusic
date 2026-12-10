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
val SimpIcons.LibraryMusic: ImageVector
  get() {
    if (_LibraryMusic != null) {
      return _LibraryMusic!!
    }
    _LibraryMusic =
      ImageVector.Builder(
          name = "LibraryMusic",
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
            strokeLineWidth = 1.9f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(5.2f, 4.5f)
            lineTo(5.2f, 19.5f)
            moveTo(10f, 4.5f)
            lineTo(10f, 19.5f)
            moveTo(14.2f, 4.8f)
            lineTo(18.8f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _LibraryMusic!!
  }

private var _LibraryMusic: ImageVector? = null
