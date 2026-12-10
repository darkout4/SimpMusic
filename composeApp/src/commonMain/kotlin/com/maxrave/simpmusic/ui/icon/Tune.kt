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
val SimpIcons.Tune: ImageVector
  get() {
    if (_Tune != null) {
      return _Tune!!
    }
    _Tune =
      ImageVector.Builder(
          name = "Tune",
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
            strokeLineWidth = 1.75f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Linha 1
            moveTo(4f, 6.5f)
            lineTo(13f, 6.5f)
            moveTo(17f, 6.5f)
            lineTo(20f, 6.5f)
            moveTo(15f, 4.5f)
            curveTo(16.11f, 4.5f, 17f, 5.39f, 17f, 6.5f)
            curveTo(17f, 7.61f, 16.11f, 8.5f, 15f, 8.5f)
            curveTo(13.89f, 8.5f, 13f, 7.61f, 13f, 6.5f)
            curveTo(13f, 5.39f, 13.89f, 4.5f, 15f, 4.5f)
            close()
            // Linha 2
            moveTo(4f, 12f)
            lineTo(7f, 12f)
            moveTo(11f, 12f)
            lineTo(20f, 12f)
            moveTo(9f, 10f)
            curveTo(10.11f, 10f, 11f, 10.89f, 11f, 12f)
            curveTo(11f, 13.11f, 10.11f, 14f, 9f, 14f)
            curveTo(7.89f, 14f, 7f, 13.11f, 7f, 12f)
            curveTo(7f, 10.89f, 7.89f, 10f, 9f, 10f)
            close()
            // Linha 3
            moveTo(4f, 17.5f)
            lineTo(13f, 17.5f)
            moveTo(17f, 17.5f)
            lineTo(20f, 17.5f)
            moveTo(15f, 15.5f)
            curveTo(16.11f, 15.5f, 17f, 16.39f, 17f, 17.5f)
            curveTo(17f, 18.61f, 16.11f, 19.5f, 15f, 19.5f)
            curveTo(13.89f, 19.5f, 13f, 18.61f, 13f, 17.5f)
            curveTo(13f, 16.39f, 13.89f, 15.5f, 15f, 15.5f)
            close()
          }
        }
        .buildSimpIcon()
    return _Tune!!
  }

private var _Tune: ImageVector? = null
