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
val SimpIcons.DownloadForOfflineOutlined: ImageVector
  get() {
    if (_DownloadForOfflineOutlined != null) {
      return _DownloadForOfflineOutlined!!
    }
    _DownloadForOfflineOutlined =
      ImageVector.Builder(
          name = "DownloadForOfflineOutlined",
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
            moveTo(12f, 7.5f)
            lineTo(12f, 14f)
            moveTo(9f, 11.5f)
            lineTo(12f, 14.5f)
            lineTo(15f, 11.5f)
            moveTo(8.5f, 16.5f)
            lineTo(15.5f, 16.5f)
          }
        }
        .buildSimpIcon()
    return _DownloadForOfflineOutlined!!
  }

private var _DownloadForOfflineOutlined: ImageVector? = null
