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
val SimpIcons.SyncDisabled: ImageVector
  get() {
    if (_SyncDisabled != null) {
      return _SyncDisabled!!
    }
    _SyncDisabled =
      ImageVector.Builder(
          name = "SyncDisabled",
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
            moveTo(5.11f, 8.79f)
            curveTo(6.6f, 5.9f, 9.1f, 4.4f, 12f, 4.4f)
            curveTo(14.8f, 4.4f, 17.1f, 5.8f, 18.58f, 8.2f)
            moveTo(15.4f, 8.1f)
            lineTo(18.6f, 8.2f)
            lineTo(18.7f, 5f)
            moveTo(18.89f, 15.21f)
            curveTo(17.4f, 18.1f, 14.9f, 19.6f, 12f, 19.6f)
            curveTo(9.2f, 19.6f, 6.9f, 18.2f, 5.42f, 15.8f)
            moveTo(8.6f, 15.9f)
            lineTo(5.4f, 15.8f)
            lineTo(5.3f, 19f)
            moveTo(4.5f, 4.5f)
            lineTo(19.5f, 19.5f)
          }
        }
        .buildSimpIcon()
    return _SyncDisabled!!
  }

private var _SyncDisabled: ImageVector? = null
