package com.maxrave.simpmusic.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.maxrave.common.Config
import com.maxrave.domain.data.entities.AlbumEntity
import com.maxrave.domain.data.entities.LocalPlaylistEntity
import com.maxrave.domain.data.entities.PlaylistEntity
import com.maxrave.domain.data.entities.PodcastsEntity
import com.maxrave.domain.data.model.browse.album.Track
import com.maxrave.domain.data.model.browse.artist.ResultAlbum
import com.maxrave.domain.data.model.browse.artist.ResultPlaylist
import com.maxrave.domain.data.model.browse.artist.ResultSingle
import com.maxrave.domain.data.model.home.Content
import com.maxrave.domain.data.model.home.HomeItem
import com.maxrave.domain.data.model.home.HomeItem.MoreEndpoint
import com.maxrave.domain.data.model.home.chart.ItemArtist
import com.maxrave.domain.data.model.home.chart.ItemVideo
import com.maxrave.domain.data.model.mood.genre.ItemsPlaylist
import com.maxrave.domain.data.model.mood.moodmoments.Item
import com.maxrave.domain.data.model.searchResult.albums.AlbumsResult
import com.maxrave.domain.data.model.searchResult.playlists.PlaylistsResult
import com.maxrave.domain.data.model.searchResult.songs.Artist
import com.maxrave.domain.data.model.streams.YouTubeWatchEndpoint
import com.maxrave.domain.data.type.ChartItem
import com.maxrave.domain.data.type.HomeContentType
import com.maxrave.domain.data.type.MonthlyRecapItem
import com.maxrave.domain.mediaservice.handler.PlaylistType
import com.maxrave.domain.mediaservice.handler.QueueData
import com.maxrave.domain.utils.connectArtists
import com.maxrave.domain.utils.toListName
import com.maxrave.domain.utils.toSongEntity
import com.maxrave.domain.utils.toTrack
import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.expect.ui.HorizontalScrollBar
import com.maxrave.simpmusic.extension.getStringBlocking
import com.maxrave.simpmusic.extension.mouseDragScroll
import com.maxrave.simpmusic.extension.titleMarquee
import com.maxrave.simpmusic.getPlatform
import com.maxrave.simpmusic.ui.icon.PlayArrow
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.navigation.destination.list.AlbumDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.ArtistDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.BrowseDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.PlaylistDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.PodcastDestination
import com.maxrave.simpmusic.ui.theme.ArtworkShape
import com.maxrave.simpmusic.ui.theme.LocalForceDarkText
import com.maxrave.simpmusic.ui.theme.typo
import com.maxrave.simpmusic.viewModel.HomeViewModel
import com.maxrave.simpmusic.viewModel.base.BaseViewModel
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.album
import simpmusic.composeapp.generated.resources.app_name
import simpmusic.composeapp.generated.resources.description
import simpmusic.composeapp.generated.resources.live_badge
import simpmusic.composeapp.generated.resources.more
import simpmusic.composeapp.generated.resources.play_all
import simpmusic.composeapp.generated.resources.playlist
import simpmusic.composeapp.generated.resources.radio
import simpmusic.composeapp.generated.resources.subscribers
import simpmusic.composeapp.generated.resources.wrapped_recap_subtitle
import simpmusic.composeapp.generated.resources.you

@Composable
fun HomeItem(
    homeViewModel: HomeViewModel = koinViewModel(),
    navController: NavController,
    data: HomeItem,
) {
    var bottomSheetShow by remember { mutableStateOf(false) }

    val lazyListState = rememberLazyListState()
    val snapperFlingBehavior = rememberSnapFlingBehavior(SnapLayoutInfoProvider(lazyListState = lazyListState))

    var track by remember { mutableStateOf<Track?>(null) }

    if (bottomSheetShow) {
        NowPlayingBottomSheet(
            onDismiss = { bottomSheetShow = false },
            song = track?.toSongEntity(),
            navController = navController,
        )
    }

    Column {
        HomeSectionHeader(data = data, navController = navController, onPlayAll = { homeViewModel.playAll(data) })
        LazyRow(
            modifier = Modifier.mouseDragScroll(lazyListState, snapperFlingBehavior),
            state = lazyListState,
            flingBehavior = snapperFlingBehavior,
        ) {
            items(data.contents) { temp ->
                if (temp != null) {
                    HomeContentCard(
                        temp = temp,
                        navController = navController,
                        viewModel = homeViewModel,
                        onLongClick = {
                            track = it.toTrack()
                            bottomSheetShow = true
                        },
                    )
                }
            }
        }
        if (getPlatform() == Platform.Desktop) {
            HorizontalScrollBar(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                scrollState = lazyListState,
                flingBehavior = snapperFlingBehavior,
            )
        }
    }
}

/**
 * A Home shelf's header: the optional avatar and title, plus the one button YouTube
 * sends with the shelf — "More" (a browse page) or "Play all" (a watch endpoint).
 */
@Composable
fun HomeSectionHeader(
    data: HomeItem,
    navController: NavController,
    onPlayAll: () -> Unit,
) {
    val channelId = data.channelId
    val moreEndpoint = data.moreEndpoint
    Row(
        modifier =
            Modifier
                .padding(top = 8.dp, bottom = 2.dp)
                .then(
                    if (channelId != null) {
                        Modifier
                            .focusable(true)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                navController.navigate(
                                    ArtistDestination(
                                        channelId = channelId,
                                    ),
                                )
                            }
                    } else if (moreEndpoint != null) {
                        Modifier
                            .focusable(true)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { navController.navigateToMoreEndpoint(moreEndpoint, data.title) }
                    } else {
                        Modifier
                    },
                ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AnimatedVisibility(
            visible = (data.thumbnail?.lastOrNull() != null),
            modifier = Modifier.align(Alignment.CenterVertically),
        ) {
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(data.thumbnail?.lastOrNull()?.url)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(data.thumbnail?.lastOrNull()?.url)
                        .crossfade(550)
                        .build(),
                contentDescription = "",
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                modifier =
                    Modifier
                        .padding(end = 10.dp)
                        .size(34.dp)
                        .clip(
                            CircleShape,
                        ),
            )
        }
        Column(
            Modifier
                .weight(1f),
        ) {
            Text(
                text = data.title,
                style = typo().headlineMedium.copy(fontSize = 21.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (moreEndpoint != null) {
            SectionHeaderButton(
                text = stringResource(Res.string.more),
                onClick = { navController.navigateToMoreEndpoint(moreEndpoint, data.title) },
            )
        } else if (data.playAllEndpoint != null) {
            SectionHeaderButton(text = stringResource(Res.string.play_all), onClick = onPlayAll)
        }
    }
}

/**
 * The "More" / "Play all" button beside a section title.
 */
@Composable
fun SectionHeaderButton(
    text: String,
    onClick: () -> Unit,
) {
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        TextButton(
            onClick = onClick,
            modifier = Modifier.defaultMinSize(minHeight = 1.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp),
            colors =
                ButtonDefaults
                    .textButtonColors()
                    .copy(contentColor = MaterialTheme.colorScheme.onSurface),
        ) {
            Text(text, style = typo().bodySmall)
        }
    }
}

/**
 * One shelf item, drawn as the card its ids call for, with Home's click handling: a song or video
 * starts its radio, anything else opens its page.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContentCard(
    temp: Content,
    navController: NavController,
    viewModel: BaseViewModel,
    onLongClick: (Content) -> Unit,
    fillMaxWidth: Boolean = false,
) {
    val browseId = temp.browseId
    val playlistId = temp.playlistId
    if ((playlistId != null && temp.videoId == null) || (playlistId != null && temp.videoId == "")) {
        if (playlistId.startsWith("UC")) {
            HomeItemArtist(onClick = {
                navController.navigate(
                    ArtistDestination(
                        channelId = playlistId,
                    ),
                )
            }, data = temp, fillMaxWidth = fillMaxWidth)
        } else {
            var showMenu by remember { mutableStateOf(false) }
            HomeItemContentPlaylist(
                onClick = {
                    navController.navigate(
                        PlaylistDestination(
                            playlistId = playlistId,
                        ),
                    )
                },
                onLongClick = { showMenu = true },
                data = temp,
                fillMaxWidth = fillMaxWidth,
                onPlay = temp.hoverPlay(viewModel),
            )
            if (showMenu) {
                PlaylistBottomSheet(
                    onDismiss = { showMenu = false },
                    playlistId = playlistId,
                    playlistName = temp.title,
                    saveAs =
                        PlaylistEntity(
                            id = playlistId,
                            title = temp.title,
                            author = temp.description?.substringBefore(" • ")?.trim()?.takeIf { it.isNotEmpty() },
                            thumbnails = temp.thumbnails.lastOrNull()?.url ?: "",
                        ),
                )
            }
        }
    } else if ((browseId != null && temp.videoId == null) || (browseId != null && temp.videoId == "")) {
        if (browseId.startsWith("UC")) {
            HomeItemArtist(onClick = {
                navController.navigate(
                    ArtistDestination(
                        channelId = browseId,
                    ),
                )
            }, data = temp, fillMaxWidth = fillMaxWidth)
        } else if (browseId.startsWith("MPSP")) {
            HomeItemContentPlaylist(onClick = {
                navController.navigate(
                    PodcastDestination(
                        podcastId = browseId,
                    ),
                )
            }, data = temp, fillMaxWidth = fillMaxWidth, onPlay = temp.hoverPlay(viewModel))
        } else {
            HomeItemContentPlaylist(onClick = {
                navController.navigate(
                    AlbumDestination(
                        browseId = browseId,
                    ),
                )
            }, data = temp, fillMaxWidth = fillMaxWidth, onPlay = temp.hoverPlay(viewModel))
        }
    } else if (temp.thumbnails.firstOrNull()?.width != temp.thumbnails.firstOrNull()?.height) {
        HomeItemVideo(
            onClick = { temp.playRadio(viewModel) },
            onLongClick = { onLongClick(temp) },
            data = temp,
            fillMaxWidth = fillMaxWidth,
            onPlay = temp.hoverPlay(viewModel),
        )
    } else {
        HomeItemSong(
            onClick = { temp.playRadio(viewModel) },
            onLongClick = { onLongClick(temp) },
            data = temp,
            fillMaxWidth = fillMaxWidth,
            onPlay = temp.hoverPlay(viewModel),
        )
    }
}

private fun Content.hoverPlay(viewModel: BaseViewModel): (() -> Unit)? {
    if (!videoId.isNullOrEmpty()) return { playRadio(viewModel) }
    val endpoint =
        playEndpoint
            ?: playlistId?.takeUnless { it.startsWith("UC") }?.let { YouTubeWatchEndpoint(playlistId = it.removePrefix("VL")) }
            ?: return null
    return { viewModel.playFromEndpoint(endpoint, title) }
}

private val compactCards = getPlatform() == Platform.Android
private val cardSidePadding = if (compactCards) 6.dp else 10.dp
private val defaultCardSize = if (compactCards) 144.dp else 160.dp

@Composable
private fun cardTextBlockFloor(): Dp {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val title = typo().titleSmall
    val subtitle = typo().bodySmall
    return remember(measurer, density, title, subtitle) {
        with(density) {
            val titleLines = measurer.measure("A\nA", title).size.height.toDp()
            val subtitleRow = maxOf(measurer.measure("A", subtitle).size.height.toDp() + 6.dp, 20.dp)
            8.dp + titleLines + subtitleRow
        }
    }
}

@Composable
internal fun rememberCardHover(enabled: Boolean): Pair<Modifier, Boolean> {
    val source = remember { MutableInteractionSource() }
    val hovered by source.collectIsHoveredAsState()
    var focused by remember { mutableStateOf(false) }
    val active = enabled && (hovered || focused)
    val tint by animateColorAsState(
        targetValue = if (active) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.07f) else Color.Transparent,
        label = "cardHoverTint",
    )
    val modifier =
        Modifier
            .onFocusChanged { focused = it.isFocused }
            .hoverable(source)
            .drawBehind { drawRoundRect(color = tint, cornerRadius = CornerRadius(8.dp.toPx())) }
    return modifier to active
}

@Composable
internal fun Modifier.hoverZoom(active: Boolean): Modifier {
    val scale by animateFloatAsState(
        targetValue = if (active) 1.06f else 1f,
        animationSpec = tween(200),
        label = "hoverZoom",
    )
    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

@Composable
internal fun BoxScope.HoverPlayButton(
    visible: Boolean,
    onClick: () -> Unit,
) {
    val progress by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(200),
        label = "hoverPlay",
    )
    Box(
        Modifier
            .align(Alignment.BottomEnd)
            .padding(8.dp)
            .graphicsLayer {
                alpha = progress
                translationY = (1f - progress) * 8.dp.toPx()
            }.size(44.dp)
            .shadow(6.dp, CircleShape)
            .background(MaterialTheme.colorScheme.primary, CircleShape)
            .clickable(enabled = visible, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = SimpIcons.PlayArrow,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(24.dp),
        )
    }
}

fun Content.homeCardAspectRatio(): Float {
    val opensPage = (playlistId != null || browseId != null) && videoId.isNullOrEmpty()
    val wide = thumbnails.firstOrNull()?.width != thumbnails.firstOrNull()?.height
    return if (!opensPage && wide) 16f / 9f else 1f
}

internal fun Content.playRadio(viewModel: BaseViewModel) {
    val firstQueue: Track = toTrack()
    viewModel.setQueueData(
        QueueData.Data(
            listTracks = arrayListOf(firstQueue),
            firstPlayedTrack = firstQueue,
            playlistId = "RDAMVM$videoId",
            playlistName = "\"$title\" ${getStringBlocking(Res.string.radio)}",
            playlistType = PlaylistType.RADIO,
            continuation = null,
        ),
    )
    viewModel.loadMediaItem(
        firstQueue,
        Config.SONG_CLICK,
    )
}

fun NavController.navigateToMoreEndpoint(
    endpoint: MoreEndpoint,
    title: String?,
) {
    when (endpoint.pageType) {
        MoreEndpoint.PAGE_TYPE_ALBUM, MoreEndpoint.PAGE_TYPE_AUDIOBOOK -> {
            navigate(AlbumDestination(browseId = endpoint.browseId))
        }

        MoreEndpoint.PAGE_TYPE_PLAYLIST -> {
            navigate(PlaylistDestination(playlistId = endpoint.browseId))
        }

        MoreEndpoint.PAGE_TYPE_ARTIST, MoreEndpoint.PAGE_TYPE_USER_CHANNEL -> {
            navigate(ArtistDestination(channelId = endpoint.browseId))
        }

        MoreEndpoint.PAGE_TYPE_PODCAST -> {
            navigate(PodcastDestination(podcastId = endpoint.browseId))
        }

        else -> {
            navigate(BrowseDestination(browseId = endpoint.browseId, params = endpoint.params, title = title))
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeItemContentPlaylist(
    onClick: () -> Unit,
    data: HomeContentType,
    thumbSize: Dp = defaultCardSize,
    forceDark: Boolean = LocalForceDarkText.current,
    fillMaxWidth: Boolean = false,
    onPlay: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
) {
    val titleColor = if (forceDark) Color.White else MaterialTheme.colorScheme.onSurface
    val textWidth = if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.width(thumbSize)
    val (hoverModifier, hovered) = rememberCardHover(enabled = onPlay != null)
    Box(
        Modifier
            .then(hoverModifier)
            .wrapContentSize()
            .focusable(true)
            .clip(RoundedCornerShape(8.dp))
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            ),
    ) {
        Column(
            modifier =
                Modifier
                    .padding(start = cardSidePadding, top = 8.dp, end = cardSidePadding, bottom = 6.dp)
                    .then(if (fillMaxWidth) Modifier else Modifier.heightIn(min = thumbSize + if (compactCards) cardTextBlockFloor() else 70.dp)),
        ) {
            val thumb =
                when (data) {
                    is Content -> data.thumbnails.lastOrNull()?.url
                    is com.maxrave.domain.data.model.mood.genre.Content -> data.thumbnail?.lastOrNull()?.url
                    is com.maxrave.domain.data.model.mood.moodmoments.Content -> data.thumbnails?.lastOrNull()?.url
                    is LocalPlaylistEntity -> data.thumbnail
                    is ChartItem -> null
                    is PlaylistsResult -> data.thumbnails.lastOrNull()?.url
                    is AlbumEntity -> data.thumbnails
                    is PlaylistEntity -> data.thumbnails
                    is ResultSingle -> data.thumbnails.lastOrNull()?.url
                    is ResultAlbum -> data.thumbnails.lastOrNull()?.url
                    is ResultPlaylist -> data.thumbnails.lastOrNull()?.url
                    is PodcastsEntity -> data.thumbnail
                    is AlbumsResult -> data.thumbnails.lastOrNull()?.url
                    is MonthlyRecapItem -> null
                    else -> null
                }
            Box {
                AsyncImage(
                    model =
                        ImageRequest
                            .Builder(LocalPlatformContext.current)
                            .data(thumb)
                            .diskCachePolicy(CachePolicy.ENABLED)
                            .diskCacheKey(thumb)
                            .crossfade(550)
                            .build(),
                    placeholder =
                        when (data) {
                            is LocalPlaylistEntity -> {
                                painterPlaylistThumbnail(
                                    data.title,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            is ChartItem -> {
                                painterPlaylistThumbnail(
                                    data.name,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            is MonthlyRecapItem -> {
                                painterPlaylistThumbnail(
                                    data.title,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            else -> {
                                rememberHolderPainter()
                            }
                        },
                    error =
                        when (data) {
                            is LocalPlaylistEntity -> {
                                painterPlaylistThumbnail(
                                    data.title,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            is ChartItem -> {
                                painterPlaylistThumbnail(
                                    data.name,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            is MonthlyRecapItem -> {
                                painterPlaylistThumbnail(
                                    data.title,
                                    style = typo().bodySmall,
                                    thumbSize * 0.9f to thumbSize * 0.9f,
                                )
                            }

                            else -> {
                                rememberHolderPainter()
                            }
                        },
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier =
                        (if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.size(thumbSize))
                            .aspectRatio(1f)
                            .clip(
                                ArtworkShape,
                            ).hoverZoom(hovered),
                )
                if (onPlay != null) HoverPlayButton(visible = hovered, onClick = onPlay)
            }
            Text(
                text =
                    when (data) {
                        is Content -> data.title
                        is com.maxrave.domain.data.model.mood.genre.Content -> data.title.title
                        is com.maxrave.domain.data.model.mood.moodmoments.Content -> data.title
                        is LocalPlaylistEntity -> data.title
                        is ChartItem -> data.name
                        is PlaylistsResult -> data.title
                        is AlbumEntity -> data.title
                        is PlaylistEntity -> data.title
                        is ResultSingle -> data.title
                        is ResultAlbum -> data.title
                        is ResultPlaylist -> data.title
                        is PodcastsEntity -> data.title
                        is AlbumsResult -> data.title
                        is MonthlyRecapItem -> data.title
                        else -> ""
                    },
                style = typo().titleSmall,
                color = titleColor,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .padding(top = 8.dp),
            )
            Text(
                text =
                    when (data) {
                        is Content -> {
                            data.description
                                ?: if (data.playlistId == null) {
                                    (
                                        if (!data.artists.isNullOrEmpty()) {
                                            data.artists
                                                .toListName()
                                                .connectArtists()
                                        } else {
                                            stringResource(Res.string.album)
                                        }
                                    )
                                } else {
                                    stringResource(Res.string.playlist)
                                }
                        }

                        is com.maxrave.domain.data.model.mood.genre.Content -> {
                            data.title.subtitle
                        }

                        is com.maxrave.domain.data.model.mood.moodmoments.Content -> {
                            data.subtitle
                        }

                        is LocalPlaylistEntity -> {
                            stringResource(Res.string.you)
                        }

                        is ChartItem -> {
                            stringResource(Res.string.app_name)
                        }

                        is PlaylistsResult -> {
                            data.author
                        }

                        is AlbumEntity -> {
                            data.artistName?.connectArtists() ?: stringResource(Res.string.album)
                        }

                        is PlaylistEntity -> {
                            data.author ?: stringResource(Res.string.playlist)
                        }

                        is ResultSingle -> {
                            data.year
                        }

                        is ResultAlbum -> {
                            data.year
                        }

                        is ResultPlaylist -> {
                            data.author
                        }

                        is PodcastsEntity -> {
                            data.authorName
                        }

                        is MonthlyRecapItem -> {
                            stringResource(Res.string.wrapped_recap_subtitle)
                        }

                        is AlbumsResult -> {
                            data.year
                        }

                        else -> {
                            ""
                        }
                    },
                style = typo().bodySmall,
                minLines = 1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .titleMarquee(
                            initialDelayMillis = 2000,
                            repeatDelayMillis = 2000,
                            velocity = 25.dp,
                        ),
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun QuickPicksItem(
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    widthDp: Dp,
    data: Content,
) {
    Box(
        modifier =
            Modifier
                .wrapContentHeight()
                .width(widthDp - 30.dp)
                .focusable(true)
                .clip(RoundedCornerShape(8.dp))
                .combinedClickable(
                    onClick = onClick,
                    onLongClick = onLongClick,
                ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = if (compactCards) 6.dp else 10.dp),
        ) {
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(data.thumbnails.lastOrNull()?.url)
                        .crossfade(550)
                        .diskCacheKey(data.thumbnails.lastOrNull()?.url)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .build(),
                placeholder = rememberHolderPainter(),
                contentDescription = stringResource(Res.string.description),
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .align(Alignment.CenterVertically)
                        .size(44.dp)
                        .clip(
                            ArtworkShape,
                        ),
            )
            Column(
                Modifier
                    .padding(
                        start = 16.dp,
                    ).align(Alignment.CenterVertically),
                verticalArrangement = Arrangement.SpaceEvenly,
            ) {
                Text(
                    text = data.title,
                    style = typo().titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .padding(
                                bottom = 3.dp,
                            ).titleMarquee(
                                iterations = Int.MAX_VALUE,
                                initialDelayMillis = 2000,
                                repeatDelayMillis = 2000,
                                velocity = 25.dp,
                            ),
                )
                val subtitleRowState = rememberLazyListState()
                LazyRow(
                    modifier = Modifier.mouseDragScroll(subtitleRowState),
                    state = subtitleRowState,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    item {
                        AnimatedVisibility(visible = data.isExplicit == true) {
                            ExplicitBadge(
                                modifier =
                                    Modifier
                                        .size(20.dp)
                                        .padding(end = 4.dp)
                                        .weight(1f),
                            )
                        }
                    }
                    if (data.isLive) {
                        item { LiveBadge(modifier = Modifier.padding(end = 6.dp)) }
                    }
                    item {
                        Text(
                            text = data.artists.toListName().connectArtists(),
                            style = typo().bodySmall,
                            minLines = 1,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .wrapContentHeight(align = Alignment.CenterVertically)
                                    .titleMarquee(
                                        initialDelayMillis = 2000,
                                        repeatDelayMillis = 2000,
                                        velocity = 25.dp,
                                    ),
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeItemSong(
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    data: Content,
    fillMaxWidth: Boolean = false,
    onPlay: (() -> Unit)? = null,
) {
    val cardSize = defaultCardSize
    val textWidth = if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.width(cardSize)
    val (hoverModifier, hovered) = rememberCardHover(enabled = onPlay != null)
    Box(
        modifier =
            Modifier
                .then(hoverModifier)
                .fillMaxSize()
                .focusable(true)
                .clip(RoundedCornerShape(8.dp))
                .combinedClickable(
                    onClick = onClick,
                    onLongClick = onLongClick,
                ),
    ) {
        Column(
            modifier =
                Modifier
                    .padding(start = cardSidePadding, top = 8.dp, end = cardSidePadding, bottom = 6.dp)
                    .heightIn(min = if (compactCards) cardSize + cardTextBlockFloor() else 230.dp),
        ) {
            val thumb =
                data.thumbnails.lastOrNull()?.url?.let {
                    if (it.contains("w120")) {
                        Regex("([wh])120").replace(it, "$1544")
                    } else {
                        it
                    }
                }
            Box(Modifier.align(Alignment.CenterHorizontally)) {
                AsyncImage(
                    model =
                        ImageRequest
                            .Builder(LocalPlatformContext.current)
                            .data(thumb)
                            .diskCachePolicy(CachePolicy.ENABLED)
                            .diskCacheKey(thumb)
                            .crossfade(550)
                            .build(),
                    placeholder = rememberHolderPainter(),
                    error = rememberHolderPainter(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier =
                        Modifier
                            .then(if (fillMaxWidth) Modifier.fillMaxWidth().aspectRatio(1f) else Modifier.size(cardSize))
                            .clip(
                                ArtworkShape,
                            ).hoverZoom(hovered),
                )
                if (onPlay != null) HoverPlayButton(visible = hovered, onClick = onPlay)
            }
            Text(
                text = data.title,
                style = typo().titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .padding(top = 8.dp),
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                AnimatedVisibility(visible = data.isExplicit == true) {
                    ExplicitBadge(
                        modifier =
                            Modifier
                                .size(20.dp)
                                .padding(end = 4.dp)
                                .weight(1f),
                    )
                }
                Text(
                    text =
                        listOfNotNull(
                            data.artists
                                .toListName()
                                .connectArtists()
                                .takeIf { it.isNotBlank() },
                            data.album?.name?.takeIf { it.isNotBlank() },
                        ).joinToString(" • "),
                    style = typo().bodySmall,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier =
                        textWidth
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .titleMarquee(
                                initialDelayMillis = 2000,
                                repeatDelayMillis = 2000,
                                velocity = 25.dp,
                            ).padding(vertical = 3.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeItemVideo(
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    data: Content,
    forceDark: Boolean = LocalForceDarkText.current,
    fillMaxWidth: Boolean = false,
    onPlay: (() -> Unit)? = null,
) {
    val videoHeight = defaultCardSize
    val videoWidth = if (compactCards) 256.dp else 284.5.dp
    val titleColor = if (forceDark) Color.White else MaterialTheme.colorScheme.onSurface
    val textWidth = if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.width(videoWidth)
    val (hoverModifier, hovered) = rememberCardHover(enabled = onPlay != null)
    Box(
        Modifier
            .then(hoverModifier)
            .fillMaxSize()
            .focusable(true)
            .clip(RoundedCornerShape(8.dp))
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            ),
    ) {
        Column(
            modifier =
                Modifier
                    .padding(start = cardSidePadding, top = 8.dp, end = cardSidePadding, bottom = 6.dp)
                    .heightIn(min = if (compactCards) videoHeight + cardTextBlockFloor() else 230.dp),
        ) {
            val thumb = data.thumbnails.lastOrNull()?.url
            Box(Modifier.align(Alignment.CenterHorizontally)) {
                AsyncImage(
                    model =
                        ImageRequest
                            .Builder(LocalPlatformContext.current)
                            .data(thumb)
                            .diskCachePolicy(CachePolicy.ENABLED)
                            .diskCacheKey(thumb)
                            .crossfade(550)
                            .build(),
                    placeholder = rememberHolderPainter(),
                    error = rememberHolderPainter(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier =
                        Modifier
                            .then(if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.height(videoHeight))
                            .aspectRatio(16f / 9f)
                            .clip(
                                ArtworkShape,
                            ).hoverZoom(hovered),
                )
                if (onPlay != null) HoverPlayButton(visible = hovered, onClick = onPlay)
            }
            Text(
                text = data.title,
                style = typo().titleSmall,
                color = titleColor,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .padding(top = 8.dp),
            )
            Row(
                modifier = textWidth.padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (data.isLive) LiveBadge(modifier = Modifier.padding(end = 6.dp))
                Text(
                    text =
                        listOfNotNull(
                            data.artists
                                .toListName()
                                .connectArtists()
                                .takeIf { it.isNotBlank() },
                            data.views?.takeIf { it.isNotBlank() },
                        ).joinToString(" • "),
                    style = typo().bodySmall,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier =
                        Modifier
                            .weight(1f)
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .titleMarquee(
                                initialDelayMillis = 2000,
                                repeatDelayMillis = 2000,
                                velocity = 25.dp,
                            ),
                )
            }
        }
    }
}

@Composable
internal fun LiveBadge(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(Res.string.live_badge),
        style = typo().bodySmall.copy(fontSize = 9.sp, lineHeight = 11.sp, fontWeight = FontWeight.Bold),
        color = Color.White,
        maxLines = 1,
        modifier =
            modifier
                .background(LiveBadgeRed, RoundedCornerShape(2.dp))
                .padding(horizontal = 3.dp),
    )
}

private val LiveBadgeRed = Color(0xFFCC0000)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeItemArtist(
    onClick: () -> Unit,
    data: Content,
    forceDark: Boolean = LocalForceDarkText.current,
    fillMaxWidth: Boolean = false,
) {
    val cardSize = defaultCardSize
    val titleColor = if (forceDark) Color.White else MaterialTheme.colorScheme.onSurface
    val textWidth = if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.width(cardSize)
    Box(
        Modifier
            .fillMaxSize()
            .focusable(true)
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                onClick()
            },
    ) {
        Column(
            modifier =
                Modifier
                    .padding(start = cardSidePadding, top = 8.dp, end = cardSidePadding, bottom = 6.dp)
                    .heightIn(min = if (compactCards) cardSize + cardTextBlockFloor() else 230.dp),
        ) {
            val thumb = data.thumbnails.lastOrNull()?.url
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(thumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(thumb)
                        .crossfade(550)
                        .build(),
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally)
                        .then(if (fillMaxWidth) Modifier.fillMaxWidth().aspectRatio(1f) else Modifier.size(cardSize))
                        .clip(
                            CircleShape,
                        ),
            )
            Text(
                text = data.title,
                style = typo().titleSmall,
                color = titleColor,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .padding(top = 8.dp),
            )
            Text(
                text = data.description?.takeIf { it.isNotBlank() }.orEmpty(),
                style = typo().bodySmall,
                minLines = 1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier =
                    textWidth
                        .wrapContentHeight(align = Alignment.CenterVertically)
                        .titleMarquee(
                            initialDelayMillis = 2000,
                            repeatDelayMillis = 2000,
                            velocity = 25.dp,
                        ),
            )
        }
    }
}

@Composable
fun MoodMomentAndGenreHomeItem(
    title: String,
    stripeColor: Long,
    fillMaxWidth: Boolean = false,
    onClick: () -> Unit,
) {
    val rawColor = Color(stripeColor)
    val baseColor =
        if (rawColor.luminance() > 0.35f) {
            lerp(rawColor, Color.Black, 0.38f)
        } else if (rawColor.luminance() < 0.05f) {
            Color(0xFF282828)
        } else {
            rawColor
        }
    val darkerColor = lerp(baseColor, Color.Black, 0.28f)

    Box(
        modifier =
            (if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier.width(164.dp))
                .height(88.dp)
                .padding(4.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(baseColor, darkerColor),
                    ),
                ).clickable(onClick = onClick),
    ) {
        Box(
            modifier =
                Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 8.dp, y = 8.dp)
                    .size(46.dp)
                    .rotate(24f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier =
                    Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.22f)),
            )
        }
        Text(
            text = title,
            style = typo().titleSmall.copy(fontSize = 15.sp, lineHeight = 18.sp, fontWeight = FontWeight.Bold),
            color = Color.White,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 12.dp, top = 12.dp, end = 34.dp),
        )
    }
}

@Composable
fun ItemVideoChart(
    onClick: () -> Unit,
    data: ItemVideo,
    position: Int,
) {
    Box(
        Modifier
            .wrapContentSize()
            .focusable(true)
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                onClick()
            },
    ) {
        Column(
            modifier =
                Modifier
                    .padding(10.dp),
        ) {
            val thumb = data.thumbnails.lastOrNull()?.url
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(thumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(thumb)
                        .crossfade(550)
                        .build(),
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally)
                        .width(280.dp)
                        .height(160.dp)
                        .clip(
                            ArtworkShape,
                        ),
            )
            Row {
                Text(
                    text = position.toString(),
                    style = typo().titleLarge,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier =
                        Modifier
                            .width(40.dp)
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .align(Alignment.CenterVertically),
                )
                Column(Modifier.padding(start = 10.dp)) {
                    Text(
                        text = data.title,
                        style = typo().titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier =
                            Modifier
                                .width(210.dp)
                                .wrapContentHeight(align = Alignment.CenterVertically)
                                .padding(top = 10.dp),
                    )
                    Text(
                        text =
                            listOfNotNull(
                                data.artists
                                    .toListName()
                                    .connectArtists()
                                    .takeIf { it.isNotBlank() },
                                data.views.takeIf { it.isNotBlank() },
                            ).joinToString(" • "),
                        style = typo().bodyMedium,
                        minLines = 1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier =
                            Modifier
                                .width(210.dp)
                                .wrapContentHeight(align = Alignment.CenterVertically)
                                .titleMarquee(
                                    initialDelayMillis = 2000,
                                    repeatDelayMillis = 2000,
                                    velocity = 25.dp,
                                ).padding(vertical = 3.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun ItemArtistChart(
    onClick: () -> Unit,
    data: ItemArtist,
    widthDp: Dp,
    thumbnailShape: Shape = CircleShape,
    subtitle: String? = null,
) {
    Box(
        Modifier
            .wrapContentSize()
            .focusable(true)
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                onClick()
            },
    ) {
        Row(
            modifier =
                Modifier
                    .padding(10.dp)
                    .width(widthDp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = data.rank,
                style = typo().titleLarge,
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier =
                    Modifier
                        .wrapContentSize(Alignment.Center)
                        .align(Alignment.CenterVertically)
                        .padding(end = 20.dp),
            )
            val thumb = data.thumbnails.lastOrNull()?.url
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(thumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(thumb)
                        .crossfade(550)
                        .build(),
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .align(Alignment.CenterVertically)
                        .size(60.dp)
                        .clip(thumbnailShape),
            )
            Column(
                Modifier
                    .padding(start = 15.dp)
                    .width(160.dp)
                    .align(Alignment.CenterVertically),
            ) {
                Text(
                    text = data.title,
                    style = typo().titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier =
                        Modifier
                            .wrapContentHeight(align = Alignment.CenterVertically),
                )
                Text(
                    text =
                        subtitle ?: if (data.subscribers.contains(
                                stringResource(Res.string.subscribers).replace("%1\$s ", ""),
                            )
                        ) {
                            data.subscribers
                        } else {
                            stringResource(
                                Res.string.subscribers,
                                data.subscribers,
                            )
                        },
                    style = typo().bodySmall,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier =
                        Modifier
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .titleMarquee(
                                initialDelayMillis = 2000,
                                repeatDelayMillis = 2000,
                                velocity = 25.dp,
                            ),
                )
            }
        }
    }
}

@Composable
fun ItemTrackChart(
    onClick: () -> Unit,
    data: Track,
    position: Int?,
    widthDp: Dp,
) {
    Box(
        modifier =
            Modifier
                .wrapContentSize()
                .focusable(true)
                .clip(RoundedCornerShape(8.dp))
                .clickable {
                    onClick()
                },
    ) {
        Row(
            modifier =
                Modifier
                    .width(widthDp)
                    .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Crossfade(targetState = position != null, label = "Chart Track Position") {
                if (it) {
                    Row {
                        Text(
                            text = position.toString(),
                            style = typo().titleLarge,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            modifier =
                                Modifier
                                    .width(40.dp)
                                    .wrapContentHeight(align = Alignment.CenterVertically)
                                    .align(Alignment.CenterVertically),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                    }
                }
            }
            val thumb = data.thumbnails?.lastOrNull()?.url
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(thumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(thumb)
                        .crossfade(550)
                        .build(),
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .align(Alignment.CenterVertically)
                        .size(50.dp)
                        .clip(
                            ArtworkShape,
                        ),
            )
            Column(
                Modifier
                    .padding(
                        start = 20.dp,
                    ).align(Alignment.CenterVertically),
                verticalArrangement = Arrangement.SpaceEvenly,
            ) {
                Text(
                    text = data.title,
                    style = typo().titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .padding(
                                bottom = 3.dp,
                            ),
                )

                Text(
                    text = data.artists.toListName().connectArtists(),
                    style = typo().bodySmall,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(align = Alignment.CenterVertically)
                            .titleMarquee(
                                initialDelayMillis = 2000,
                                repeatDelayMillis = 2000,
                                velocity = 25.dp,
                            ),
                )
            }
        }
    }
}

@Composable
fun MoodAndGenresContentItem(
    data: Any?,
    navController: NavController,
    homeViewModel: HomeViewModel = koinViewModel(),
) {
    Column(
        modifier = Modifier.wrapContentHeight(align = Alignment.CenterVertically, unbounded = true),
    ) {
        Text(
            text =
                when (data) {
                    is ItemsPlaylist -> (data).header
                    is Item -> (data).header
                    else -> ""
                },
            style = typo().titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier
                    .padding(top = 8.dp)
                    .padding(
                        horizontal = 15.dp,
                    ).fillMaxWidth(),
        )
        val rowState = rememberLazyListState()
        LazyRow(
            modifier =
                Modifier
                    .padding(
                        10.dp,
                    ).mouseDragScroll(rowState),
            state = rowState,
        ) {
            val itemList =
                when (data) {
                    is ItemsPlaylist -> (data).contents
                    is Item -> (data).contents
                    else -> listOf()
                }
            items(itemList) { item ->
                HomeItemContentPlaylist(onClick = {
                    val moodSong = item as? com.maxrave.domain.data.model.mood.moodmoments.Content
                    val songVideoId = moodSong?.videoId
                    if (moodSong != null && songVideoId != null) {
                        val track =
                            Track(
                                album = null,
                                artists = listOf(Artist(id = null, name = moodSong.subtitle)),
                                duration = null,
                                durationSeconds = null,
                                isAvailable = true,
                                isExplicit = false,
                                likeStatus = null,
                                thumbnails = moodSong.thumbnails,
                                title = moodSong.title,
                                videoId = songVideoId,
                                videoType = null,
                                category = null,
                                feedbackTokens = null,
                                resultType = null,
                            )
                        homeViewModel.setQueueData(
                            QueueData.Data(
                                listTracks = arrayListOf(track),
                                firstPlayedTrack = track,
                                playlistId = "RDAMVM$songVideoId",
                                playlistName = "\"${moodSong.title}\" Radio",
                                playlistType = PlaylistType.RADIO,
                                continuation = null,
                            ),
                        )
                        homeViewModel.loadMediaItem(track, type = Config.SONG_CLICK)
                    } else {
                        navController.navigate(
                            PlaylistDestination(
                                playlistId =
                                    if (item is com.maxrave.domain.data.model.mood.genre.Content) {
                                        item.playlistBrowseId
                                    } else {
                                        (item as com.maxrave.domain.data.model.mood.moodmoments.Content).playlistBrowseId
                                    },
                            ),
                        )
                    }
                }, data = item)
            }
        }
    }
}

/**
 * Grelha de acesso rápido estilo Spotify:
 * - 2 colunas × 4 linhas em vertical
 * - 4 colunas × 2 linhas em horizontal
 */
@Composable
fun SpotifyQuickAccessGrid(
    items: List<Content>,
    navController: NavController,
    viewModel: BaseViewModel,
    modifier: Modifier = Modifier,
) {
    val displayItems = items.take(8)
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val columns = if (maxWidth >= 560.dp) 4 else 2
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            val chunked = displayItems.chunked(columns)
            chunked.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowItems.forEach { item ->
                        Box(modifier = Modifier.weight(1f)) {
                            SpotifyQuickCard(
                                temp = item,
                                navController = navController,
                                viewModel = viewModel,
                            )
                        }
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SpotifyQuickCard(
    temp: Content,
    navController: NavController,
    viewModel: BaseViewModel,
) {
    val thumb = temp.thumbnails.lastOrNull()?.url
    val (hoverModifier, _) = rememberCardHover(enabled = true)

    val onClick: () -> Unit = {
        val playlistId = temp.playlistId
        val browseId = temp.browseId
        if (!temp.videoId.isNullOrEmpty()) {
            temp.playRadio(viewModel)
        } else if (playlistId != null) {
            if (playlistId.startsWith("UC")) {
                navController.navigate(ArtistDestination(channelId = playlistId))
            } else {
                navController.navigate(PlaylistDestination(playlistId = playlistId))
            }
        } else if (browseId != null) {
            if (browseId.startsWith("UC")) {
                navController.navigate(ArtistDestination(channelId = browseId))
            } else if (browseId.startsWith("MPSP")) {
                navController.navigate(PodcastDestination(podcastId = browseId))
            } else {
                navController.navigate(AlbumDestination(browseId = browseId))
            }
        } else {
            temp.playRadio(viewModel)
        }
    }

    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(54.dp)
                .then(hoverModifier)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFF282828))
                .clickable(onClick = onClick),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(thumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(thumb)
                        .crossfade(300)
                        .build(),
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp)),
            )
            Text(
                text = temp.title,
                style = typo().titleSmall.copy(fontSize = 12.sp, lineHeight = 15.sp, fontWeight = FontWeight.SemiBold),
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp),
            )
        }
    }
}
