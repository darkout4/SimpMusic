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
val SimpIcons.DownloadForOffline: ImageVector
  get() {
    if (_DownloadForOffline != null) {
      return _DownloadForOffline!!
    }
    _DownloadForOffline =
      ImageVector.Builder(
          name = "DownloadForOffline",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.EvenOdd,
          ) {
            // Círculo sólido
            moveTo(12f, 3f)
            curveTo(16.97f, 3f, 21f, 7.03f, 21f, 12f)
            curveTo(21f, 16.97f, 16.97f, 21f, 12f, 21f)
            curveTo(7.03f, 21f, 3f, 16.97f, 3f, 12f)
            curveTo(3f, 7.03f, 7.03f, 3f, 12f, 3f)
            close()
            // Seta recortada
            moveTo(11.15f, 6.8f)
            lineTo(12.85f, 6.8f)
            lineTo(12.85f, 11.4f)
            lineTo(14.7f, 9.55f)
            lineTo(15.9f, 10.75f)
            lineTo(12f, 14.65f)
            lineTo(8.1f, 10.75f)
            lineTo(9.3f, 9.55f)
            lineTo(11.15f, 11.4f)
            close()
            // Barra inferior recortada
            moveTo(8.2f, 15.8f)
            lineTo(15.8f, 15.8f)
            lineTo(15.8f, 17.3f)
            lineTo(8.2f, 17.3f)
            close()
          }
        }
        .buildSimpIcon()
    return _DownloadForOffline!!
  }

private var _DownloadForOffline: ImageVector? = null
