package com.maxrave.simpmusic.ui.component

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.maxrave.simpmusic.ui.navigation.destination.home.AnalyticsDestination
import com.maxrave.simpmusic.ui.navigation.destination.home.HomeDestination
import com.maxrave.simpmusic.ui.navigation.destination.library.LibraryDestination
import com.maxrave.simpmusic.ui.navigation.destination.library.MixForYouDestination
import com.maxrave.simpmusic.ui.navigation.destination.search.SearchDestination
import com.maxrave.simpmusic.ui.theme.typo
import org.jetbrains.compose.resources.stringResource
import kotlin.math.roundToInt
import kotlin.reflect.KClass

@Composable
fun AppBottomNavigationBar(
    startDestination: Any = HomeDestination,
    navController: NavController,
    showAnalyticsTab: Boolean = false,
    showMixForYouTab: Boolean = false,
    reloadDestinationIfNeeded: (KClass<*>) -> Unit = { _ -> },
) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val bottomNavScreens =
        listOfNotNull(
            BottomNavScreen.Home,
            BottomNavScreen.Search,
            BottomNavScreen.MixForYou.takeIf { showMixForYouTab },
            BottomNavScreen.Analytics.takeIf { showAnalyticsTab },
            BottomNavScreen.Library,
        )
    var selectedIndex by rememberSaveable {
        mutableIntStateOf(
            when (startDestination) {
                is HomeDestination -> BottomNavScreen.Home.ordinal
                is SearchDestination -> BottomNavScreen.Search.ordinal
                is LibraryDestination -> BottomNavScreen.Library.ordinal
                is AnalyticsDestination -> BottomNavScreen.Analytics.ordinal
                is MixForYouDestination -> BottomNavScreen.MixForYou.ordinal
                else -> BottomNavScreen.Home.ordinal
            },
        )
    }
    LaunchedEffect(showAnalyticsTab, showMixForYouTab) {
        if ((!showAnalyticsTab && selectedIndex == BottomNavScreen.Analytics.ordinal) ||
            (!showMixForYouTab && selectedIndex == BottomNavScreen.MixForYou.ordinal)
        ) {
            selectedIndex = BottomNavScreen.Home.ordinal
        }
    }
    val selectTab: (BottomNavScreen) -> Unit = { screen ->
        if (selectedIndex == screen.ordinal) {
            if (currentBackStackEntry?.destination?.hierarchy?.any {
                    it.hasRoute(screen.destination::class)
                } == true
            ) {
                reloadDestinationIfNeeded(screen.destination::class)
            } else {
                navController.navigate(screen.destination)
            }
        } else {
            selectedIndex = screen.ordinal
            navController.navigate(screen.destination) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val barBaseColor = if (isDark) Color.Black else MaterialTheme.colorScheme.background
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors =
                            listOf(
                                barBaseColor.copy(alpha = 0.85f),
                                barBaseColor.copy(alpha = 0.96f),
                                barBaseColor,
                            ),
                    ),
                ).windowInsetsPadding(NavigationBarDefaults.windowInsets),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            bottomNavScreens.forEach { screen ->
                val selected = selectedIndex == screen.ordinal
                val contentColor =
                    when {
                        selected && isDark -> Color.White
                        selected -> MaterialTheme.colorScheme.onBackground
                        isDark -> Color(0xFFB3B3B3)
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                Column(
                    modifier =
                        Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) {
                                selectTab(screen)
                            },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    CompositionLocalProvider(LocalContentColor provides contentColor) {
                        screen.icon()
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = stringResource(screen.title),
                        style =
                            typo().bodySmall.copy(
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                            ),
                        color = contentColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
internal fun FlatTabBar(
    tabs: List<BottomNavScreen>,
    selectedIndex: Int,
    availableWidth: Dp,
    onTabSelected: (BottomNavScreen) -> Unit,
    modifier: Modifier = Modifier,
    collapsedContent: (@Composable () -> Unit)? = null,
) {
    val capsuleColor = MaterialTheme.colorScheme.surfaceContainer
    val indicatorColor = MaterialTheme.colorScheme.surfaceContainerHighest
    val tabWidth = flatTabWidth(tabs.size, availableWidth)
    val fullWidth = tabWidth * tabs.size + CapsuleInset * 2
    val selectedPosition = tabs.indexOfFirst { it.ordinal == selectedIndex }
    var dragPosition by remember { mutableStateOf<Float?>(null) }
    val indicatorOffset by animateDpAsState(
        tabWidth * (dragPosition ?: selectedPosition.coerceAtLeast(0).toFloat()),
        animationSpec = if (dragPosition != null) snap() else spring(visibilityThreshold = Dp.VisibilityThreshold),
        label = "flatBarIndicator",
    )
    val activePosition = dragPosition?.roundToInt() ?: selectedPosition
    val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
    Box(
        modifier =
            modifier
                .height(FlatBarHeight)
                .width(fullWidth)
                .clip(RoundedCornerShape(FlatBarHeight / 2))
                .background(capsuleColor),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(Modifier.matchParentSize().unfoldingTabs(fullWidth, clipShape = null)) {
            Box(
                modifier =
                    Modifier
                        .wrapContentSize(Alignment.CenterStart, unbounded = true)
                        .size(fullWidth, FlatBarHeight)
                        .padding(horizontal = CapsuleInset)
                        .pointerInput(tabs, tabWidth, isLtr) {
                            fun positionAt(x: Float): Float {
                                val fromStart = if (isLtr) x else size.width - x
                                return (fromStart / tabWidth.toPx() - 0.5f).coerceIn(0f, tabs.lastIndex.toFloat())
                            }
                            detectHorizontalDragGestures(
                                onDragStart = { dragPosition = positionAt(it.x) },
                                onDragEnd = {
                                    val target = dragPosition?.roundToInt()?.let(tabs::get)
                                    dragPosition = null
                                    if (target != null && target.ordinal != selectedIndex) onTabSelected(target)
                                },
                                onDragCancel = { dragPosition = null },
                            ) { change, _ ->
                                change.consume()
                                dragPosition = positionAt(change.position.x)
                            }
                        },
                contentAlignment = Alignment.CenterStart,
            ) {
                if (activePosition >= 0) {
                    Box(
                        modifier =
                            Modifier
                                .offset(x = indicatorOffset)
                                .size(width = tabWidth, height = FlatIndicatorHeight)
                                .clip(RoundedCornerShape(FlatIndicatorHeight / 2))
                                .background(indicatorColor),
                    )
                }
                Row {
                    tabs.forEachIndexed { position, screen ->
                        val selected = position == activePosition
                        val contentColor =
                            if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        Column(
                            modifier =
                                Modifier
                                    .width(tabWidth)
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(FlatIndicatorHeight / 2))
                                    .clickable { onTabSelected(screen) },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            CompositionLocalProvider(LocalContentColor provides contentColor) {
                                screen.icon()
                            }
                            Text(
                                stringResource(screen.title),
                                style = typo().bodySmall,
                                color = contentColor,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
        if (collapsedContent != null) {
            Box(Modifier.matchParentSize().foldedCircle(fullWidth), contentAlignment = Alignment.Center) {
                collapsedContent()
            }
        }
    }
}

@Composable
internal fun FlatSearchButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .size(FlatIndicatorHeight)
                .clip(CircleShape)
                .background(
                    if (selected) {
                        MaterialTheme.colorScheme.surfaceContainerHighest
                    } else {
                        MaterialTheme.colorScheme.surfaceContainer
                    },
                ).clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        CompositionLocalProvider(
            LocalContentColor provides
                if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
        ) {
            BottomNavScreen.Search.icon()
        }
    }
}

private val FlatTabWidth = 96.dp
private val FlatBarHeight = 64.dp
private val FlatIndicatorHeight = 56.dp
private val CapsuleInset = 6.dp

private fun flatTabWidth(
    tabsCount: Int,
    availableWidth: Dp,
): Dp = ((availableWidth - CapsuleInset * 2) / tabsCount).coerceAtMost(FlatTabWidth)

internal fun flatTabBarWidth(
    tabsCount: Int,
    availableWidth: Dp,
): Dp = flatTabWidth(tabsCount, availableWidth) * tabsCount + CapsuleInset * 2

internal val CollapsedBarSize = 48.dp

private fun Density.foldProgress(
    width: Int,
    fullWidth: Dp,
): Float {
    val folded = CollapsedBarSize.roundToPx()
    return ((width - folded).toFloat() / (fullWidth.roundToPx() - folded).coerceAtLeast(1)).coerceIn(0f, 1f)
}

internal fun Modifier.unfoldingTabs(
    fullWidth: Dp,
    clipShape: Shape?,
): Modifier =
    layout { measurable, constraints ->
        val progress = foldProgress(constraints.maxWidth, fullWidth)
        val placeable = measurable.measure(constraints)
        layout(placeable.width, placeable.height) {
            val tabsAlpha = ((progress - 0.3f) / 0.7f).coerceIn(0f, 1f)
            if (tabsAlpha > 0f) {
                placeable.placeRelativeWithLayer(0, 0) {
                    alpha = tabsAlpha
                    if (clipShape != null) {
                        clip = progress < 1f
                        shape = clipShape
                    }
                }
            }
        }
    }

internal fun Modifier.foldedCircle(fullWidth: Dp): Modifier =
    layout { measurable, constraints ->
        val progress = foldProgress(constraints.maxWidth, fullWidth)
        val size = CollapsedBarSize.roundToPx()
        val placeable = measurable.measure(Constraints.fixed(size, size))
        layout(constraints.maxWidth, constraints.maxHeight) {
            val circleAlpha = (1f - progress / 0.4f).coerceIn(0f, 1f)
            if (circleAlpha > 0f) {
                placeable.placeRelativeWithLayer(0, (constraints.maxHeight - size) / 2) {
                    alpha = circleAlpha
                }
            }
        }
    }

@Composable
fun AppNavigationRail(
    startDestination: Any = HomeDestination,
    navController: NavController,
    showAnalyticsTab: Boolean = false,
    showMixForYouTab: Boolean = false,
    reloadDestinationIfNeeded: (KClass<*>) -> Unit = { _ -> },
) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val bottomNavScreens =
        listOfNotNull(
            BottomNavScreen.Home,
            BottomNavScreen.Search,
            BottomNavScreen.MixForYou.takeIf { showMixForYouTab },
            BottomNavScreen.Analytics.takeIf { showAnalyticsTab },
            BottomNavScreen.Library,
        )
    var selectedIndex by rememberSaveable {
        mutableIntStateOf(
            when (startDestination) {
                is HomeDestination -> BottomNavScreen.Home.ordinal
                is SearchDestination -> BottomNavScreen.Search.ordinal
                is LibraryDestination -> BottomNavScreen.Library.ordinal
                is AnalyticsDestination -> BottomNavScreen.Analytics.ordinal
                is MixForYouDestination -> BottomNavScreen.MixForYou.ordinal
                else -> BottomNavScreen.Home.ordinal
            },
        )
    }
    LaunchedEffect(showAnalyticsTab, showMixForYouTab) {
        if ((!showAnalyticsTab && selectedIndex == BottomNavScreen.Analytics.ordinal) ||
            (!showMixForYouTab && selectedIndex == BottomNavScreen.MixForYou.ordinal)
        ) {
            selectedIndex = BottomNavScreen.Home.ordinal
        }
    }
    val selectTab: (BottomNavScreen) -> Unit = { screen ->
        if (selectedIndex == screen.ordinal) {
            if (currentBackStackEntry?.destination?.hierarchy?.any {
                    it.hasRoute(screen.destination::class)
                } == true
            ) {
                reloadDestinationIfNeeded(screen.destination::class)
            } else {
                navController.navigate(screen.destination)
            }
        } else {
            selectedIndex = screen.ordinal
            navController.navigate(screen.destination) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val railBackground = if (isDark) Color.Black else MaterialTheme.colorScheme.surface
    Column(
        modifier =
            Modifier
                .width(184.dp)
                .fillMaxHeight()
                .background(railBackground)
                .windowInsetsPadding(
                    WindowInsets.systemBars.only(WindowInsetsSides.Vertical + WindowInsetsSides.Start),
                ).padding(horizontal = 12.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        bottomNavScreens.forEach { screen ->
            val selected = selectedIndex == screen.ordinal
            val contentColor =
                when {
                    selected && isDark -> Color.White
                    selected -> MaterialTheme.colorScheme.onBackground
                    isDark -> Color(0xFFB3B3B3)
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            selectTab(screen)
                        }.padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CompositionLocalProvider(LocalContentColor provides contentColor) {
                    screen.icon()
                }
                Spacer(Modifier.width(16.dp))
                Text(
                    text = stringResource(screen.title),
                    style =
                        typo().bodyMedium.copy(
                            fontSize = 14.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        ),
                    color = contentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
