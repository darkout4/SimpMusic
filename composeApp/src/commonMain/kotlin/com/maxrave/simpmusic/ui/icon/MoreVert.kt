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
val SimpIcons.MoreVert: ImageVector
  get() {
    if (_MoreVert != null) {
      return _MoreVert!!
    }
    _MoreVert =
      ImageVector.Builder(
          name = "MoreVert",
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
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(12f, 4.05f)
            curveTo(12.8f, 4.05f, 13.45f, 4.7f, 13.45f, 5.5f)
            curveTo(13.45f, 6.3f, 12.8f, 6.95f, 12f, 6.95f)
            curveTo(11.2f, 6.95f, 10.55f, 6.3f, 10.55f, 5.5f)
            curveTo(10.55f, 4.7f, 11.2f, 4.05f, 12f, 4.05f)
            close()
            moveTo(12f, 10.55f)
            curveTo(12.8f, 10.55f, 13.45f, 11.2f, 13.45f, 12f)
            curveTo(13.45f, 12.8f, 12.8f, 13.45f, 12f, 13.45f)
            curveTo(11.2f, 13.45f, 10.55f, 12.8f, 10.55f, 12f)
            curveTo(10.55f, 11.2f, 11.2f, 10.55f, 12f, 10.55f)
            close()
            moveTo(12f, 17.05f)
            curveTo(12.8f, 17.05f, 13.45f, 17.7f, 13.45f, 18.5f)
            curveTo(13.45f, 19.3f, 12.8f, 19.95f, 12f, 19.95f)
            curveTo(11.2f, 19.95f, 10.55f, 19.3f, 10.55f, 18.5f)
            curveTo(10.55f, 17.7f, 11.2f, 17.05f, 12f, 17.05f)
            close()
          }
        }
        .buildSimpIcon()
    return _MoreVert!!
  }

private var _MoreVert: ImageVector? = null
