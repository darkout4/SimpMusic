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
val SimpIcons.Groups: ImageVector
  get() {
    if (_Groups != null) {
      return _Groups!!
    }
    _Groups =
      ImageVector.Builder(
          name = "Groups",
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
            // Pessoa central
            moveTo(12f, 5.2f)
            curveTo(13.44f, 5.2f, 14.6f, 6.36f, 14.6f, 7.8f)
            curveTo(14.6f, 9.24f, 13.44f, 10.4f, 12f, 10.4f)
            curveTo(10.56f, 10.4f, 9.4f, 9.24f, 9.4f, 7.8f)
            curveTo(9.4f, 6.36f, 10.56f, 5.2f, 12f, 5.2f)
            close()
            moveTo(6.8f, 18.5f)
            curveTo(6.8f, 15.2f, 9f, 13.3f, 12f, 13.3f)
            curveTo(15f, 13.3f, 17.2f, 15.2f, 17.2f, 18.5f)
            // Pessoa esquerda
            moveTo(6.2f, 7.6f)
            curveTo(7.25f, 7.6f, 8.1f, 8.45f, 8.1f, 9.5f)
            curveTo(8.1f, 10.55f, 7.25f, 11.4f, 6.2f, 11.4f)
            curveTo(5.15f, 11.4f, 4.3f, 10.55f, 4.3f, 9.5f)
            curveTo(4.3f, 8.45f, 5.15f, 7.6f, 6.2f, 7.6f)
            close()
            moveTo(3.5f, 17.5f)
            curveTo(3.5f, 15.3f, 4.8f, 14f, 6.8f, 13.8f)
            // Pessoa direita
            moveTo(17.8f, 7.6f)
            curveTo(18.85f, 7.6f, 19.7f, 8.45f, 19.7f, 9.5f)
            curveTo(19.7f, 10.55f, 18.85f, 11.4f, 17.8f, 11.4f)
            curveTo(16.75f, 11.4f, 15.9f, 10.55f, 15.9f, 9.5f)
            curveTo(15.9f, 8.45f, 16.75f, 7.6f, 17.8f, 7.6f)
            close()
            moveTo(20.5f, 17.5f)
            curveTo(20.5f, 15.3f, 19.2f, 14f, 17.2f, 13.8f)
          }
        }
        .buildSimpIcon()
    return _Groups!!
  }

private var _Groups: ImageVector? = null
