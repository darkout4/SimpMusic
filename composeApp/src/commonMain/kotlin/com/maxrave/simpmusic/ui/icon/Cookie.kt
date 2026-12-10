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
val SimpIcons.Cookie: ImageVector
  get() {
    if (_Cookie != null) {
      return _Cookie!!
    }
    _Cookie =
      ImageVector.Builder(
          name = "Cookie",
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
            moveTo(12f, 3.5f)
            curveTo(7.31f, 3.5f, 3.5f, 7.31f, 3.5f, 12f)
            curveTo(3.5f, 16.69f, 7.31f, 20.5f, 12f, 20.5f)
            curveTo(16.69f, 20.5f, 20.5f, 16.69f, 20.5f, 12f)
            quadTo(17.5f, 12f, 16f, 9.2f)
            quadTo(13.2f, 8f, 12f, 3.5f)
            close()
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
            // Pepita 1
            moveTo(8.5f, 8.5f)
            curveTo(9.05f, 8.5f, 9.5f, 8.95f, 9.5f, 9.5f)
            curveTo(9.5f, 10.05f, 9.05f, 10.5f, 8.5f, 10.5f)
            curveTo(7.95f, 10.5f, 7.5f, 10.05f, 7.5f, 9.5f)
            curveTo(7.5f, 8.95f, 7.95f, 8.5f, 8.5f, 8.5f)
            close()
            // Pepita 2
            moveTo(9f, 14f)
            curveTo(9.55f, 14f, 10f, 14.45f, 10f, 15f)
            curveTo(10f, 15.55f, 9.55f, 16f, 9f, 16f)
            curveTo(8.45f, 16f, 8f, 15.55f, 8f, 15f)
            curveTo(8f, 14.45f, 8.45f, 14f, 9f, 14f)
            close()
            // Pepita 3
            moveTo(14.5f, 13.5f)
            curveTo(15.05f, 13.5f, 15.5f, 13.95f, 15.5f, 14.5f)
            curveTo(15.5f, 15.05f, 15.05f, 15.5f, 14.5f, 15.5f)
            curveTo(13.95f, 15.5f, 13.5f, 15.05f, 13.5f, 14.5f)
            curveTo(13.5f, 13.95f, 13.95f, 13.5f, 14.5f, 13.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _Cookie!!
  }

private var _Cookie: ImageVector? = null
