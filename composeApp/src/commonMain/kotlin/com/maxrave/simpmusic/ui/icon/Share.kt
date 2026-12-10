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
val SimpIcons.Share: ImageVector
  get() {
    if (_Share != null) {
      return _Share!!
    }
    _Share =
      ImageVector.Builder(
          name = "Share",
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
            // Nó superior direito
            moveTo(17f, 3.7f)
            curveTo(18.27f, 3.7f, 19.3f, 4.73f, 19.3f, 6f)
            curveTo(19.3f, 7.27f, 18.27f, 8.3f, 17f, 8.3f)
            curveTo(15.73f, 8.3f, 14.7f, 7.27f, 14.7f, 6f)
            curveTo(14.7f, 4.73f, 15.73f, 3.7f, 17f, 3.7f)
            close()
            // Nó esquerdo
            moveTo(6.5f, 9.7f)
            curveTo(7.77f, 9.7f, 8.8f, 10.73f, 8.8f, 12f)
            curveTo(8.8f, 13.27f, 7.77f, 14.3f, 6.5f, 14.3f)
            curveTo(5.23f, 14.3f, 4.2f, 13.27f, 4.2f, 12f)
            curveTo(4.2f, 10.73f, 5.23f, 9.7f, 6.5f, 9.7f)
            close()
            // Nó inferior direito
            moveTo(17f, 15.7f)
            curveTo(18.27f, 15.7f, 19.3f, 16.73f, 19.3f, 18f)
            curveTo(19.3f, 19.27f, 18.27f, 20.3f, 17f, 20.3f)
            curveTo(15.73f, 20.3f, 14.7f, 19.27f, 14.7f, 18f)
            curveTo(14.7f, 16.73f, 15.73f, 15.7f, 17f, 15.7f)
            close()
            // Ligações
            moveTo(8.5f, 10.86f)
            lineTo(15f, 7.14f)
            moveTo(8.5f, 13.14f)
            lineTo(15f, 16.86f)
          }
        }
        .buildSimpIcon()
    return _Share!!
  }

private var _Share: ImageVector? = null
