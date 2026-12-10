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
val SimpIcons.Settings: ImageVector
  get() {
    if (_Settings != null) {
      return _Settings!!
    }
    _Settings =
      ImageVector.Builder(
          name = "Settings",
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
            strokeLineWidth = 1.6f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            // Contorno dos 8 dentes
            moveTo(10.61f, 3.21f)
            lineTo(13.39f, 3.21f)
            lineTo(13.65f, 5.61f)
            lineTo(15.35f, 6.31f)
            lineTo(17.23f, 4.8f)
            lineTo(19.2f, 6.77f)
            lineTo(17.69f, 8.65f)
            lineTo(18.39f, 10.35f)
            lineTo(20.79f, 10.61f)
            lineTo(20.79f, 13.39f)
            lineTo(18.39f, 13.65f)
            lineTo(17.69f, 15.35f)
            lineTo(19.2f, 17.23f)
            lineTo(17.23f, 19.2f)
            lineTo(15.35f, 17.69f)
            lineTo(13.65f, 18.39f)
            lineTo(13.39f, 20.79f)
            lineTo(10.61f, 20.79f)
            lineTo(10.35f, 18.39f)
            lineTo(8.65f, 17.69f)
            lineTo(6.77f, 19.2f)
            lineTo(4.8f, 17.23f)
            lineTo(6.31f, 15.35f)
            lineTo(5.61f, 13.65f)
            lineTo(3.21f, 13.39f)
            lineTo(3.21f, 10.61f)
            lineTo(5.61f, 10.35f)
            lineTo(6.31f, 8.65f)
            lineTo(4.8f, 6.77f)
            lineTo(6.77f, 4.8f)
            lineTo(8.65f, 6.31f)
            lineTo(10.35f, 5.61f)
            close()
            // Círculo interior
            moveTo(12f, 9.2f)
            curveTo(13.55f, 9.2f, 14.8f, 10.45f, 14.8f, 12f)
            curveTo(14.8f, 13.55f, 13.55f, 14.8f, 12f, 14.8f)
            curveTo(10.45f, 14.8f, 9.2f, 13.55f, 9.2f, 12f)
            curveTo(9.2f, 10.45f, 10.45f, 9.2f, 12f, 9.2f)
            close()
          }
        }
        .buildSimpIcon()
    return _Settings!!
  }

private var _Settings: ImageVector? = null
