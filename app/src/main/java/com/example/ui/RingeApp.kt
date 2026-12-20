package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.RingeStrings
import com.example.model.AppLanguage
import com.example.model.InAppBanner
import com.example.model.MainTab
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.DiscoverScreen
import com.example.ui.screens.LanguageSelectionScreen
import com.example.ui.screens.LikesYouScreen
import com.example.ui.screens.MatchesScreen
import com.example.ui.screens.ProfileAndSoundboardScreen
import com.example.ui.screens.StandoutsScreen
import com.example.ui.theme.HingeObsidianNav
import com.example.ui.theme.HingePlum
import com.example.ui.theme.HingeRose
import com.example.ui.theme.RingeTheme
import com.example.viewmodel.RingeViewModel

@Composable
fun RingeApp(viewModel: RingeViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isHebrew = state.selectedLanguage == AppLanguage.HEBREW
    val layoutDirection = if (isHebrew) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        RingeTheme(isHebrew = isHebrew) {
            val selectedLang = state.selectedLanguage
            if (selectedLang == null) {
                LanguageSelectionScreen(
                    onSelectLanguage = viewModel::selectStartupLanguage,
                )
            } else {
                val activeChat = state.activeChatMatch
                Box(modifier = Modifier.fillMaxSize()) {
                    if (activeChat != null) {
                        ChatScreen(
                            language = selectedLang,
                            match = activeChat,
                            onBack = viewModel::closeChat,
                            onSendMessage = { text -> viewModel.sendUserMessage(activeChat.matchId, text) },
                            onSummonBonusMitt = viewModel::summonBonusMittNow,
                        )
                    } else {
                        Scaffold(
                            containerColor = MaterialTheme.colorScheme.background,
                            bottomBar = {
                                RingeBottomBar(
                                    language = selectedLang,
                                    activeTab = state.activeTab,
                                    likesCount = state.incomingLikes.size,
                                    unreadMessagesCount = state.totalUnreadMessages,
                                    onSelectTab = viewModel::selectTab,
                                )
                            },
                        ) { innerPadding ->
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding),
                            ) {
                                when (state.activeTab) {
                                    MainTab.DISCOVER -> DiscoverScreen(
                                        language = selectedLang,
                                        profile = state.currentDiscoverProfile,
                                        canUndo = state.previousProfileIndex != null,
                                        soundEnabled = state.soundEnabled,
                                        passNotice = state.passNotice,
                                        pendingLikeTarget = state.pendingLikeTarget,
                                        onLikeItem = { label ->
                                            viewModel.openLikeSheet(state.currentDiscoverProfile, label)
                                        },
                                        onPassProfile = viewModel::passCurrentDiscoverProfile,
                                        onUndoPass = viewModel::undoLastPass,
                                        onToggleSound = viewModel::toggleSoundEnabled,
                                        onDismissLikeSheet = viewModel::dismissLikeSheet,
                                        onSubmitLike = viewModel::submitLike,
                                    )

                                    MainTab.STANDOUTS -> StandoutsScreen(
                                        language = selectedLang,
                                        standouts = state.standoutProfiles,
                                        rosesRemaining = state.rosesRemaining,
                                        onSendRose = viewModel::sendQuickRoseToStandout,
                                    )

                                    MainTab.LIKES_YOU -> LikesYouScreen(
                                        language = selectedLang,
                                        incomingLikes = state.incomingLikes,
                                        onMatchLike = viewModel::matchIncomingLike,
                                        onDismissLike = viewModel::dismissIncomingLike,
                                        onSummonMore = viewModel::summonMoreIncomingLikes,
                                    )

                                    MainTab.MATCHES -> MatchesScreen(
                                        language = selectedLang,
                                        matches = state.matches,
                                        totalMessagesReceived = state.totalMessagesReceived,
                                        onOpenChat = viewModel::openChat,
                                        onGoDiscover = { viewModel.selectTab(MainTab.DISCOVER) },
                                        onSummonBonusMitt = viewModel::summonBonusMittNow,
                                    )

                                    MainTab.PROFILE -> ProfileAndSoundboardScreen(
                                        language = selectedLang,
                                        activeMittsCount = state.matches.size,
                                        totalMessagesReceived = state.totalMessagesReceived,
                                        soundEnabled = state.soundEnabled,
                                        autoFloodEnabled = state.autoFloodEnabled,
                                        onSwitchLanguage = viewModel::switchLanguage,
                                        onReopenStartupPicker = viewModel::reopenStartupLanguagePicker,
                                        onToggleSound = viewModel::toggleSoundEnabled,
                                        onToggleAutoFlood = viewModel::toggleAutoFloodEnabled,
                                        onPlaySound = viewModel::playSoundboardSound,
                                        onResetSwarm = viewModel::resetAllMatches,
                                    )
                                }
                            }
                        }
                    }

                    // Floating Retro Android Notification Banner when Mitts match or flood messages
                    AnimatedVisibility(
                        visible = state.activeBanner != null,
                        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .statusBarsPadding()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                    ) {
                        state.activeBanner?.let { banner ->
                            FloatingMittNotificationBanner(
                                banner = banner,
                                onTap = { viewModel.openChat(banner.matchId) },
                                onDismiss = viewModel::dismissBanner,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RingeBottomBar(
    language: AppLanguage,
    activeTab: MainTab,
    likesCount: Int,
    unreadMessagesCount: Int,
    onSelectTab: (MainTab) -> Unit,
) {
    NavigationBar(
        containerColor = HingeObsidianNav,
        contentColor = Color.White,
        windowInsets = WindowInsets.navigationBars,
    ) {
        val itemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.White,
            selectedTextColor = Color.White,
            indicatorColor = HingePlum,
            unselectedIconColor = Color.White.copy(alpha = 0.58f),
            unselectedTextColor = Color.White.copy(alpha = 0.58f),
        )

        NavigationBarItem(
            selected = activeTab == MainTab.DISCOVER,
            onClick = { onSelectTab(MainTab.DISCOVER) },
            colors = itemColors,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Style,
                    contentDescription = RingeStrings.tabDiscover(language),
                )
            },
            label = {
                Text(
                    text = RingeStrings.tabDiscover(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            modifier = Modifier.testTag("nav_tab_discover"),
        )

        NavigationBarItem(
            selected = activeTab == MainTab.STANDOUTS,
            onClick = { onSelectTab(MainTab.STANDOUTS) },
            colors = itemColors,
            icon = {
                Icon(
                    imageVector = if (activeTab == MainTab.STANDOUTS) Icons.Rounded.Star else Icons.Outlined.StarBorder,
                    contentDescription = RingeStrings.tabStandouts(language),
                )
            },
            label = {
                Text(
                    text = RingeStrings.tabStandouts(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            modifier = Modifier.testTag("nav_tab_standouts"),
        )

        NavigationBarItem(
            selected = activeTab == MainTab.LIKES_YOU,
            onClick = { onSelectTab(MainTab.LIKES_YOU) },
            colors = itemColors,
            icon = {
                BadgedBox(
                    badge = {
                        if (likesCount > 0) {
                            Badge(containerColor = HingeRose, contentColor = Color.White) {
                                Text("$likesCount")
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (activeTab == MainTab.LIKES_YOU) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = RingeStrings.tabLikes(language),
                    )
                }
            },
            label = {
                Text(
                    text = RingeStrings.tabLikes(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            modifier = Modifier.testTag("nav_tab_likes"),
        )

        NavigationBarItem(
            selected = activeTab == MainTab.MATCHES,
            onClick = { onSelectTab(MainTab.MATCHES) },
            colors = itemColors,
            icon = {
                BadgedBox(
                    badge = {
                        if (unreadMessagesCount > 0) {
                            Badge(containerColor = HingeRose, contentColor = Color.White) {
                                Text(if (unreadMessagesCount > 99) "99+" else "$unreadMessagesCount")
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (activeTab == MainTab.MATCHES) Icons.Rounded.ChatBubble else Icons.Outlined.ChatBubbleOutline,
                        contentDescription = RingeStrings.tabMatches(language),
                    )
                }
            },
            label = {
                Text(
                    text = RingeStrings.tabMatches(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            modifier = Modifier.testTag("nav_tab_matches"),
        )

        NavigationBarItem(
            selected = activeTab == MainTab.PROFILE,
            onClick = { onSelectTab(MainTab.PROFILE) },
            colors = itemColors,
            icon = {
                Icon(
                    imageVector = if (activeTab == MainTab.PROFILE) Icons.Rounded.Person else Icons.Outlined.PersonOutline,
                    contentDescription = RingeStrings.tabProfile(language),
                )
            },
            label = {
                Text(
                    text = RingeStrings.tabProfile(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            modifier = Modifier.testTag("nav_tab_profile"),
        )
    }
}

@Composable
private fun FloatingMittNotificationBanner(
    banner: InAppBanner,
    onTap: () -> Unit,
    onDismiss: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (banner.isMatchAnnouncement) HingePlum else HingeObsidianNav,
        shadowElevation = 10.dp,
        border = BorderStroke(
            width = 1.dp,
            color = if (banner.isMatchAnnouncement) HingeRose else Color.White.copy(alpha = 0.16f),
        ),
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 560.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onTap)
            .testTag("in_app_mitt_banner"),
    ) {
        Row(
            modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Image(
                painter = painterResource(id = banner.avatarRes),
                contentDescription = banner.senderName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = banner.senderName,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = banner.messagePreview,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.88f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Spacer(modifier = Modifier.width(2.dp))
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Dismiss notification",
                    tint = Color.White.copy(alpha = 0.78f),
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
