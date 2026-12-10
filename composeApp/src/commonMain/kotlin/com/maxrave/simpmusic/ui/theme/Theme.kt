package com.maxrave.simpmusic.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.materialkolor.PaletteStyle
import com.materialkolor.rememberDynamicColorScheme
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.simpmusic.expect.ui.SystemBarAppearanceEffect
import com.maxrave.simpmusic.expect.ui.platformDynamicColorScheme

@Immutable
data class AppColors(
    val favorite: Color,
    val lyricActive: Color,
    val shimmerBackground: Color,
    val shimmerLine: Color,
    val overlay: Color,
    val overlayHeavy: Color,
)

private val DarkAppColors =
    AppColors(
        favorite = favoriteColor,
        lyricActive = lyricActiveColor,
        shimmerBackground = shimmerBackground,
        shimmerLine = shimmerLine,
        overlay = overlay,
        overlayHeavy = blackMoreOverlay,
    )

private val LightAppColors =
    DarkAppColors.copy(
        shimmerBackground = shimmerBackgroundLight,
        shimmerLine = shimmerLineLight,
    )

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }

val ArtworkShape = RoundedCornerShape(4.dp)

val LocalIsDarkTheme = staticCompositionLocalOf { true }

val LocalLiquidGlassEnabled = staticCompositionLocalOf { true }

val LocalTitleMarquee = staticCompositionLocalOf { true }

val LocalSystemFont = staticCompositionLocalOf { false }

val LocalIsAmoled = staticCompositionLocalOf { false }

val LocalForcedDarkColorScheme = staticCompositionLocalOf<ColorScheme?> { null }

val LocalAppColorScheme = staticCompositionLocalOf<ColorScheme?> { null }
val LocalAppIsDark = staticCompositionLocalOf { true }

val LocalSheetOverDarkScreen = staticCompositionLocalOf { false }

fun parseThemeColorHex(hex: String): Color? {
    val clean = hex.trim().removePrefix("#")
    val argb =
        when (clean.length) {
            6 -> "FF$clean"
            8 -> clean
            else -> return null
        }
    return argb.toLongOrNull(16)?.let { Color(it) }
}

private fun ColorScheme.withNeutralLightSurfaces(): ColorScheme =
    copy(
        background = Color(0xFFFAFAFA),
        onBackground = Color(0xFF1B1B1B),
        surface = Color(0xFFFAFAFA),
        onSurface = Color(0xFF1B1B1B),
        surfaceVariant = Color(0xFFE2E2E2),
        onSurfaceVariant = Color(0xFF474747),
        surfaceTint = primary,
        surfaceBright = Color(0xFFFFFFFF),
        surfaceDim = Color(0xFFDADADA),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF7F7F7),
        surfaceContainer = Color(0xFFF1F1F1),
        surfaceContainerHigh = Color(0xFFECECEC),
        surfaceContainerHighest = Color(0xFFE6E6E6),
        outline = Color(0xFF777777),
        outlineVariant = Color(0xFFC7C7C7),
        inverseSurface = Color(0xFF303030),
        inverseOnSurface = Color(0xFFF1F1F1),
    )

private fun ColorScheme.withSpotifyDarkSurfaces(
    isAmoled: Boolean,
    useSpotifyGreen: Boolean,
): ColorScheme =
    copy(
        primary = if (useSpotifyGreen) Color(0xFF1ED760) else primary,
        onPrimary = if (useSpotifyGreen) Color(0xFF000000) else onPrimary,
        primaryContainer = if (useSpotifyGreen) Color(0xFF1DB954) else primaryContainer,
        onPrimaryContainer = if (useSpotifyGreen) Color(0xFF000000) else onPrimaryContainer,
        secondary = if (useSpotifyGreen) Color(0xFF1DB954) else secondary,
        onSecondary = if (useSpotifyGreen) Color(0xFF000000) else onSecondary,
        secondaryContainer = Color(0xFF282828),
        onSecondaryContainer = Color(0xFFFFFFFF),
        background = if (isAmoled) Color.Black else Color(0xFF121212),
        onBackground = Color(0xFFFFFFFF),
        surface = if (isAmoled) Color.Black else Color(0xFF121212),
        onSurface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFF282828),
        onSurfaceVariant = Color(0xFFB3B3B3),
        surfaceTint = if (useSpotifyGreen) Color(0xFF1ED760) else primary,
        surfaceBright = Color(0xFF3E3E3E),
        surfaceDim = if (isAmoled) Color.Black else Color(0xFF0A0A0A),
        surfaceContainerLowest = if (isAmoled) Color.Black else Color(0xFF0A0A0A),
        surfaceContainerLow = if (isAmoled) Color(0xFF0E0E0E) else Color(0xFF181818),
        surfaceContainer = if (isAmoled) Color(0xFF141414) else Color(0xFF1E1E1E),
        surfaceContainerHigh = if (isAmoled) Color(0xFF1E1E1E) else Color(0xFF282828),
        surfaceContainerHighest = if (isAmoled) Color(0xFF282828) else Color(0xFF333333),
        outline = Color(0xFF727272),
        outlineVariant = Color(0xFF2A2A2A),
        inverseSurface = Color(0xFFFFFFFF),
        inverseOnSurface = Color(0xFF121212),
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AppTheme(
    themeMode: String = DataStoreManager.THEME_MODE_DARK,
    themeColorSource: String = DataStoreManager.THEME_COLOR_DEFAULT,
    customThemeColor: Color? = null,
    liquidGlassEnabled: Boolean = true,
    titleMarquee: Boolean = true,
    systemFont: Boolean = false,
    content:
        @Composable()
        () -> Unit,
) {
    val isDark = isDarkTheme(themeMode)
    val isAmoled = themeMode == DataStoreManager.THEME_MODE_AMOLED
    val useSpotifyGreen =
        themeColorSource != DataStoreManager.THEME_COLOR_CUSTOM &&
            themeColorSource != DataStoreManager.THEME_COLOR_WALLPAPER
    val wallpaperScheme =
        if (themeColorSource == DataStoreManager.THEME_COLOR_WALLPAPER) {
            platformDynamicColorScheme(isDark)?.let { scheme ->
                if (isAmoled) scheme.copy(background = Color.Black, surface = Color.Black) else scheme
            }
        } else {
            null
        }
    val seedColor =
        if (themeColorSource == DataStoreManager.THEME_COLOR_CUSTOM) {
            customThemeColor ?: seed
        } else {
            seed
        }
    val colorScheme =
        wallpaperScheme
            ?: rememberDynamicColorScheme(
                seedColor = seedColor,
                isDark = isDark,
                isAmoled = isAmoled,
                style = PaletteStyle.TonalSpot,
                modifyColorScheme = { cs ->
                    if (isDark) {
                        cs.withSpotifyDarkSurfaces(
                            isAmoled = isAmoled,
                            useSpotifyGreen = useSpotifyGreen,
                        )
                    } else {
                        cs.withNeutralLightSurfaces()
                    }
                },
            )
    val forcedDarkScheme =
        if (isDark) {
            colorScheme
        } else {
            rememberDynamicColorScheme(
                seedColor = seedColor,
                isDark = true,
                style = PaletteStyle.TonalSpot,
                modifyColorScheme = { cs ->
                    cs.withSpotifyDarkSurfaces(
                        isAmoled = false,
                        useSpotifyGreen = useSpotifyGreen,
                    )
                },
            )
        }
    SystemBarAppearanceEffect(isDark)
    CompositionLocalProvider(LocalSystemFont provides systemFont) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            content = {
                CompositionLocalProvider(
                    LocalRippleConfiguration provides SoftRippleConfiguration,
                    LocalContentColor provides colorScheme.onSurfaceVariant,
                    LocalAppColors provides if (isDark) DarkAppColors else LightAppColors,
                    LocalIsDarkTheme provides isDark,
                    LocalForcedDarkColorScheme provides forcedDarkScheme,
                    LocalAppColorScheme provides colorScheme,
                    LocalAppIsDark provides isDark,
                    LocalLiquidGlassEnabled provides liquidGlassEnabled,
                    LocalTitleMarquee provides titleMarquee,
                    LocalIsAmoled provides isAmoled,
                    content = content,
                )
            },
            typography = typo(colorScheme),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Suppress("DEPRECATION")
private val SoftRippleConfiguration =
    RippleConfiguration(
        rippleAlpha =
            RippleAlpha(
                draggedAlpha = 0.06f,
                focusedAlpha = 0.04f,
                hoveredAlpha = 0.03f,
                pressedAlpha = 0.04f,
            ),
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ForceDarkContent(content: @Composable () -> Unit) {
    val darkScheme = LocalForcedDarkColorScheme.current ?: MaterialTheme.colorScheme
    MaterialExpressiveTheme(
        colorScheme = darkScheme,
        content = {
            CompositionLocalProvider(
                LocalForceDarkText provides true,
                LocalIsDarkTheme provides true,
                LocalContentColor provides darkScheme.onSurfaceVariant,
                LocalAppColors provides DarkAppColors,
                content = content,
            )
        },
        typography = typo(darkScheme, forceDark = true),
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SheetTheme(content: @Composable () -> Unit) {
    val appScheme = LocalAppColorScheme.current
    if (!LocalForceDarkText.current || appScheme == null) {
        content()
        return
    }
    val appIsDark = LocalAppIsDark.current
    MaterialExpressiveTheme(
        colorScheme = appScheme,
        content = {
            CompositionLocalProvider(
                LocalForceDarkText provides false,
                LocalSheetOverDarkScreen provides true,
                LocalIsDarkTheme provides appIsDark,
                LocalContentColor provides appScheme.onSurfaceVariant,
                LocalAppColors provides if (appIsDark) DarkAppColors else LightAppColors,
                content = content,
            )
        },
        typography = typo(appScheme, forceDark = false),
    )
}

@Composable
fun isDarkTheme(themeMode: String): Boolean =
    when (themeMode) {
        DataStoreManager.THEME_MODE_LIGHT -> false
        DataStoreManager.THEME_MODE_SYSTEM -> isSystemInDarkTheme()
        DataStoreManager.THEME_MODE_AMOLED -> true
        else -> true
    }
