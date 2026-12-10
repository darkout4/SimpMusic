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
val SimpIcons.IosShare: ImageVector
  get() {
    if (_IosShare != null) {
      return _IosShare!!
    }
    _IosShare =
      ImageVector.Builder(
          name = "IosShare",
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
            moveTo(12f, 3.8f)
            lineTo(12f, 14f)
            moveTo(8.5f, 7.3f)
            lineTo(12f, 3.8f)
            lineTo(15.5f, 7.3f)
            moveTo(8.5f, 10.5f)
            lineTo(6.8f, 10.5f)
            quadTo(5f, 10.5f, 5f, 12.3f)
            lineTo(5f, 18.4f)
            quadTo(5f, 20.2f, 6.8f, 20.2f)
            lineTo(17.2f, 20.2f)
            quadTo(19f, 20.2f, 19f, 18.4f)
            lineTo(19f, 12.3f)
            quadTo(19f, 10.5f, 17.2f, 10.5f)
            lineTo(15.5f, 10.5f)
          }
        }
        .buildSimpIcon()
    return _IosShare!!
  }

private var _IosShare: ImageVector? = null
