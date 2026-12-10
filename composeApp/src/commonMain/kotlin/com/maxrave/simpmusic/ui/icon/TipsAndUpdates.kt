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
val SimpIcons.TipsAndUpdates: ImageVector
  get() {
    if (_TipsAndUpdates != null) {
      return _TipsAndUpdates!!
    }
    _TipsAndUpdates =
      ImageVector.Builder(
          name = "TipsAndUpdates",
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
            // Lâmpada
            moveTo(7.8f, 14.8f)
            curveTo(6.3f, 13.5f, 5.3f, 11.7f, 5.3f, 9.5f)
            curveTo(5.3f, 6.63f, 7.63f, 4.3f, 10.5f, 4.3f)
            curveTo(13.37f, 4.3f, 15.7f, 6.63f, 15.7f, 9.5f)
            curveTo(15.7f, 11.7f, 14.7f, 13.5f, 13.2f, 14.8f)
            close()
            moveTo(8.3f, 17.3f)
            lineTo(12.7f, 17.3f)
            moveTo(9f, 19.6f)
            lineTo(12f, 19.6f)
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
            // Estrela superior direita
            moveTo(18.5f, 3.3f)
            lineTo(19.15f, 4.85f)
            lineTo(20.7f, 5.5f)
            lineTo(19.15f, 6.15f)
            lineTo(18.5f, 7.7f)
            lineTo(17.85f, 6.15f)
            lineTo(16.3f, 5.5f)
            lineTo(17.85f, 4.85f)
            close()
          }
        }
        .buildSimpIcon()
    return _TipsAndUpdates!!
  }

private var _TipsAndUpdates: ImageVector? = null
