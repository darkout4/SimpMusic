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
val SimpIcons.Help: ImageVector
  get() {
    if (_Help != null) {
      return _Help!!
    }
    _Help =
      ImageVector.Builder(
          name = "Help",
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
            moveTo(12f, 3f)
            curveTo(16.97f, 3f, 21f, 7.03f, 21f, 12f)
            curveTo(21f, 16.97f, 16.97f, 21f, 12f, 21f)
            curveTo(7.03f, 21f, 3f, 16.97f, 3f, 12f)
            curveTo(3f, 7.03f, 7.03f, 3f, 12f, 3f)
            close()
            moveTo(9.6f, 9.3f)
            curveTo(9.8f, 7.6f, 11.2f, 6.8f, 12.6f, 7.1f)
            curveTo(14.1f, 7.4f, 14.8f, 8.8f, 14.2f, 10.1f)
            curveTo(13.7f, 11.1f, 12f, 11.6f, 12f, 12.9f)
            lineTo(12f, 13.4f)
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
            moveTo(12f, 15.45f)
            curveTo(12.52f, 15.45f, 12.95f, 15.88f, 12.95f, 16.4f)
            curveTo(12.95f, 16.92f, 12.52f, 17.35f, 12f, 17.35f)
            curveTo(11.48f, 17.35f, 11.05f, 16.92f, 11.05f, 16.4f)
            curveTo(11.05f, 15.88f, 11.48f, 15.45f, 12f, 15.45f)
            close()
          }
        }
        .buildSimpIcon()
    return _Help!!
  }

private var _Help: ImageVector? = null
