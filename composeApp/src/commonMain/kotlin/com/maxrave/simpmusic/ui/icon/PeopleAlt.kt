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
val SimpIcons.PeopleAlt: ImageVector
  get() {
    if (_PeopleAlt != null) {
      return _PeopleAlt!!
    }
    _PeopleAlt =
      ImageVector.Builder(
          name = "PeopleAlt",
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
            // Pessoa principal
            moveTo(9.2f, 5.1f)
            curveTo(10.8f, 5.1f, 12.1f, 6.4f, 12.1f, 8f)
            curveTo(12.1f, 9.6f, 10.8f, 10.9f, 9.2f, 10.9f)
            curveTo(7.6f, 10.9f, 6.3f, 9.6f, 6.3f, 8f)
            curveTo(6.3f, 6.4f, 7.6f, 5.1f, 9.2f, 5.1f)
            close()
            moveTo(4f, 19f)
            curveTo(4f, 15.5f, 6.2f, 13.6f, 9.2f, 13.6f)
            curveTo(12.2f, 13.6f, 14.4f, 15.5f, 14.4f, 19f)
            // Segunda pessoa
            moveTo(15.8f, 6.3f)
            curveTo(17.07f, 6.3f, 18.1f, 7.33f, 18.1f, 8.6f)
            curveTo(18.1f, 9.87f, 17.07f, 10.9f, 15.8f, 10.9f)
            curveTo(14.53f, 10.9f, 13.5f, 9.87f, 13.5f, 8.6f)
            curveTo(13.5f, 7.33f, 14.53f, 6.3f, 15.8f, 6.3f)
            close()
            moveTo(15.2f, 14f)
            curveTo(17.9f, 14.2f, 20f, 15.8f, 20f, 19f)
          }
        }
        .buildSimpIcon()
    return _PeopleAlt!!
  }

private var _PeopleAlt: ImageVector? = null
