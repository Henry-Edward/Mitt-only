package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.RetroAndroidSoundEngine
import com.example.audio.RetroSound
import com.example.data.MittRomneyRepository
import com.example.data.RingeStrings
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.InAppBanner
import com.example.model.IncomingLike
import com.example.model.MainTab
import com.example.model.MittMatch
import com.example.model.MittProfile
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger
import kotlin.random.Random

data class PendingLikeTarget(
    val profile: MittProfile,
    val targetLabel: String,
    val fromStandout: Boolean = false,
)

data class RingeUiState(
    val selectedLanguage: AppLanguage? = null,
    val activeTab: MainTab = MainTab.DISCOVER,
    val activeChatMatchId: String? = null,
    val currentProfileIndex: Int = 0,
    val previousProfileIndex: Int? = null,
    val currentDiscoverProfile: MittProfile = MittRomneyRepository.createProfileForIndex(0),
    val standoutProfiles: List<MittProfile> = MittRomneyRepository.coreProfiles.filter { it.isStandout }
        .ifEmpty { MittRomneyRepository.coreProfiles.take(3) },
    val incomingLikes: List<IncomingLike> = MittRomneyRepository.initialIncomingLikes(),
    val matches: List<MittMatch> = emptyList(),
    val totalUserLikesGiven: Int = 0,
    val totalMessagesReceived: Int = 0,
    val rosesRemaining: Int = 99,
    val soundEnabled: Boolean = true,
    val autoFloodEnabled: Boolean = true,
    val activeBanner: InAppBanner? = null,
    val passNotice: String? = null,
    val pendingLikeTarget: PendingLikeTarget? = null,
) {
    val totalUnreadMessages: Int
        get() = matches.sumOf { it.unreadCount }

    val activeChatMatch: MittMatch?
        get() = matches.find { it.matchId == activeChatMatchId }
}

class RingeViewModel : ViewModel() {

    val soundEngine = RetroAndroidSoundEngine()

    private val _uiState = MutableStateFlow(RingeUiState())
    val uiState: StateFlow<RingeUiState> = _uiState.asStateFlow()

    private val idCounter = AtomicInteger(100)
    private val cloneSerialCounter = AtomicInteger(MittRomneyRepository.coreProfiles.size)
    private var floodJob: Job? = null
    private var bannerDismissJob: Job? = null
    private var passNoticeJob: Job? = null

    private fun currentTimeLabel(): String {
        val formatter = SimpleDateFormat("h:mm a", Locale.US)
        return formatter.format(Date())
    }

    private fun nextId(prefix: String): String = "${prefix}_${idCounter.incrementAndGet()}"

    fun selectStartupLanguage(language: AppLanguage) {
        soundEngine.play(RetroSound.BOOT_CHIME)
        _uiState.update { it.copy(selectedLanguage = language) }
        ensureSwarmLoopRunning()
    }

    fun switchLanguage(language: AppLanguage) {
        soundEngine.play(RetroSound.HOLO_SONAR)
        _uiState.update { it.copy(selectedLanguage = language) }
    }

    fun reopenStartupLanguagePicker() {
        soundEngine.play(RetroSound.WATER_DROP)
        _uiState.update { it.copy(selectedLanguage = null, activeChatMatchId = null) }
    }

    fun selectTab(tab: MainTab) {
        if (_uiState.value.activeTab == tab && _uiState.value.activeChatMatchId == null) return
        val tabSound = when (tab) {
            MainTab.DISCOVER -> RetroSound.LOLLIPOP_BLOOP
            MainTab.STANDOUTS -> RetroSound.PIXIE_DUST
            MainTab.LIKES_YOU -> RetroSound.WATER_DROP
            MainTab.MATCHES -> RetroSound.MARIMBA_DOUBLE
            MainTab.PROFILE -> RetroSound.DTMF_RETRO
        }
        soundEngine.play(tabSound)
        _uiState.update { it.copy(activeTab = tab, activeChatMatchId = null) }
    }

    fun openLikeSheet(profile: MittProfile, targetLabel: String, fromStandout: Boolean = false) {
        soundEngine.play(RetroSound.WATER_DROP)
        _uiState.update {
            it.copy(
                pendingLikeTarget = PendingLikeTarget(
                    profile = profile,
                    targetLabel = targetLabel,
                    fromStandout = fromStandout,
                )
            )
        }
    }

    fun dismissLikeSheet() {
        soundEngine.play(RetroSound.LOLLIPOP_BLOOP, 0.82)
        _uiState.update { it.copy(pendingLikeTarget = null) }
    }

    fun passCurrentDiscoverProfile() {
        soundEngine.play(RetroSound.SPRING_BOING)
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        _uiState.update { state ->
            val nextIdx = state.currentProfileIndex + 1
            state.copy(
                previousProfileIndex = state.currentProfileIndex,
                currentProfileIndex = nextIdx,
                currentDiscoverProfile = MittRomneyRepository.createProfileForIndex(nextIdx),
                passNotice = RingeStrings.passedBanner(lang),
            )
        }
        passNoticeJob?.cancel()
        passNoticeJob = viewModelScope.launch {
            delay(2200L)
            _uiState.update { it.copy(passNotice = null) }
        }
    }

    fun undoLastPass() {
        val prev = _uiState.value.previousProfileIndex ?: return
        soundEngine.play(RetroSound.PIXIE_DUST)
        _uiState.update { state ->
            state.copy(
                currentProfileIndex = prev,
                previousProfileIndex = null,
                currentDiscoverProfile = MittRomneyRepository.createProfileForIndex(prev),
            )
        }
    }

    fun submitLike(comment: String, isRose: Boolean) {
        val target = _uiState.value.pendingLikeTarget ?: return
        _uiState.update { it.copy(pendingLikeTarget = null) }
        triggerInstantMittMatch(
            profile = target.profile,
            likedTargetTitle = target.targetLabel,
            userComment = comment.trim(),
            isRose = isRose,
            advanceDiscover = !target.fromStandout,
        )
    }

    fun sendQuickRoseToStandout(profile: MittProfile) {
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        val snippet = profile.prompts.firstOrNull()?.answer?.resolve(lang)
            ?: profile.subtitleTag.resolve(lang)
        triggerInstantMittMatch(
            profile = profile,
            likedTargetTitle = snippet,
            userComment = "",
            isRose = true,
            advanceDiscover = false,
        )
    }

    fun matchIncomingLike(like: IncomingLike) {
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        _uiState.update { state ->
            state.copy(incomingLikes = state.incomingLikes.filterNot { it.id == like.id })
        }
        triggerInstantMittMatch(
            profile = like.profile,
            likedTargetTitle = like.targetPiece.resolve(lang),
            userComment = "",
            isRose = false,
            advanceDiscover = false,
            overrideOpener = like.comment.resolve(lang),
        )
    }

    fun dismissIncomingLike(likeId: String) {
        soundEngine.play(RetroSound.SPRING_BOING)
        _uiState.update { state ->
            state.copy(incomingLikes = state.incomingLikes.filterNot { it.id == likeId })
        }
    }

    fun summonMoreIncomingLikes() {
        soundEngine.playComboChaos(RetroSound.LASER_SPAWN, RetroSound.WHISTLE_TOUCHWIZ)
        val extra = List(3) {
            val idx = cloneSerialCounter.incrementAndGet()
            val profile = MittRomneyRepository.createProfileForIndex(idx)
            IncomingLike(
                id = nextId("like"),
                profile = profile,
                comment = profile.openerMessages.first(),
                targetPiece = profile.prompts.first().question,
            )
        }
        _uiState.update { it.copy(incomingLikes = it.incomingLikes + extra) }
    }

    fun summonBonusMittNow() {
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        soundEngine.playComboChaos(RetroSound.LASER_SPAWN, RetroSound.DROID_CHIRP)
        val clone = createBonusCloneMatch(lang)
        _uiState.update { state ->
            val updated = (listOf(clone) + state.matches).take(26)
            state.copy(
                matches = updated,
                totalMessagesReceived = state.totalMessagesReceived + clone.messages.size,
            )
        }
        showBanner(
            InAppBanner(
                id = nextId("banner"),
                matchId = clone.matchId,
                senderName = clone.profile.displayName.resolve(lang),
                avatarRes = clone.profile.photos.first().imageRes,
                messagePreview = clone.messages.last().text,
                isMatchAnnouncement = true,
            )
        )
        ensureSwarmLoopRunning()
    }

    private fun triggerInstantMittMatch(
        profile: MittProfile,
        likedTargetTitle: String,
        userComment: String,
        isRose: Boolean,
        advanceDiscover: Boolean,
        overrideOpener: String? = null,
    ) {
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        if (isRose) {
            soundEngine.playComboChaos(RetroSound.ALARM_CHIRP, RetroSound.MATCH_FANFARE, 150L)
        } else {
            soundEngine.play(RetroSound.MATCH_FANFARE)
        }

        val now = System.currentTimeMillis()
        val timeLabel = currentTimeLabel()
        val initialMessages = mutableListOf<ChatMessage>()
        if (userComment.isNotEmpty()) {
            initialMessages.add(
                ChatMessage(
                    id = nextId("msg"),
                    senderIsUser = true,
                    text = userComment,
                    timestampLabel = timeLabel,
                    likedSnippet = likedTargetTitle,
                )
            )
        }
        val openerText = overrideOpener
            ?: profile.openerMessages.firstOrNull()?.resolve(lang)
            ?: MittRomneyRepository.randomSpamMessage(lang, idCounter.incrementAndGet())
        initialMessages.add(
            ChatMessage(
                id = nextId("msg"),
                senderIsUser = false,
                text = openerText,
                timestampLabel = timeLabel,
            )
        )

        val primaryMatch = MittMatch(
            matchId = nextId("match"),
            profile = profile,
            likedTargetTitle = likedTargetTitle,
            isRoseMatch = isRose,
            messages = initialMessages,
            unreadCount = 1,
            isTyping = true,
            isBonusClone = false,
            lastActivityMs = now,
        )

        val newLikeCount = _uiState.value.totalUserLikesGiven + 1
        // Every Mitt added spawns additional Mitt Romneys messaging you!
        val bonusCount = when {
            isRose -> (newLikeCount).coerceIn(1, 3)
            newLikeCount == 1 -> 0
            newLikeCount == 2 -> 1
            newLikeCount == 3 -> 2
            else -> 3
        }
        val currentMatchSize = _uiState.value.matches.size
        val allowedBonus = (24 - (currentMatchSize + 1)).coerceAtLeast(0).coerceAtMost(bonusCount)
        val bonusMatches = List(allowedBonus) { createBonusCloneMatch(lang) }

        val incomingMsgCount = 1 + bonusMatches.sumOf { it.messages.size }

        _uiState.update { state ->
            val nextIdx = if (advanceDiscover) state.currentProfileIndex + 1 else state.currentProfileIndex
            val nextRoses = if (isRose) {
                (state.rosesRemaining - 1).let { if (it <= 5) 99 else it }
            } else {
                state.rosesRemaining
            }
            state.copy(
                currentProfileIndex = nextIdx,
                previousProfileIndex = if (advanceDiscover) state.currentProfileIndex else state.previousProfileIndex,
                currentDiscoverProfile = MittRomneyRepository.createProfileForIndex(nextIdx),
                matches = listOf(primaryMatch) + bonusMatches + state.matches,
                totalUserLikesGiven = newLikeCount,
                totalMessagesReceived = state.totalMessagesReceived + incomingMsgCount,
                rosesRemaining = nextRoses,
            )
        }

        val bannerPreview = if (bonusMatches.isNotEmpty()) {
            RingeStrings.bonusClonesSpawned(lang, bonusMatches.size)
        } else {
            openerText
        }
        showBanner(
            InAppBanner(
                id = nextId("banner"),
                matchId = primaryMatch.matchId,
                senderName = RingeStrings.instantMatchHeadline(lang, profile.displayName.resolve(lang)),
                avatarRes = profile.photos.first().imageRes,
                messagePreview = bannerPreview,
                isMatchAnnouncement = true,
            )
        )

        // Immediate follow-up burst from the newly matched Mitt + laser sound if bonus clones spawned!
        viewModelScope.launch {
            if (bonusMatches.isNotEmpty()) {
                delay(420L)
                soundEngine.play(RetroSound.LASER_SPAWN)
            }
            delay(900L)
            val followUp = profile.openerMessages.getOrNull(1)?.resolve(lang)
                ?: MittRomneyRepository.randomSpamMessage(lang, idCounter.incrementAndGet())
            appendMittMessage(primaryMatch.matchId, followUp)
        }

        ensureSwarmLoopRunning()
    }

    private fun createBonusCloneMatch(lang: AppLanguage): MittMatch {
        val serial = cloneSerialCounter.incrementAndGet()
        val cloneProfile = MittRomneyRepository.createProfileForIndex(serial)
        val msg = MittRomneyRepository.randomSpamMessage(lang, serial + Random.nextInt(50))
        return MittMatch(
            matchId = nextId("match_clone"),
            profile = cloneProfile,
            likedTargetTitle = RingeStrings.t(
                lang,
                "Heard you liked Mitt Romney!",
                "שמעתי שאהבת את מיט רומני!",
            ),
            isRoseMatch = false,
            messages = listOf(
                ChatMessage(
                    id = nextId("msg"),
                    senderIsUser = false,
                    text = msg,
                    timestampLabel = currentTimeLabel(),
                )
            ),
            unreadCount = 1,
            isTyping = false,
            isBonusClone = true,
            lastActivityMs = System.currentTimeMillis(),
        )
    }

    fun openChat(matchId: String) {
        soundEngine.play(RetroSound.CHAT_BUBBLE_POP)
        _uiState.update { state ->
            state.copy(
                activeTab = MainTab.MATCHES,
                activeChatMatchId = matchId,
                activeBanner = if (state.activeBanner?.matchId == matchId) null else state.activeBanner,
                matches = state.matches.map { match ->
                    if (match.matchId == matchId) match.copy(unreadCount = 0) else match
                },
            )
        }
    }

    fun closeChat() {
        soundEngine.play(RetroSound.LOLLIPOP_BLOOP, 0.88)
        _uiState.update { it.copy(activeChatMatchId = null) }
    }

    fun sendUserMessage(matchId: String, text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        soundEngine.play(RetroSound.LOLLIPOP_BLOOP, 1.15)
        val now = System.currentTimeMillis()
        val lang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
        val userMsg = ChatMessage(
            id = nextId("msg"),
            senderIsUser = true,
            text = trimmed,
            timestampLabel = currentTimeLabel(),
        )
        _uiState.update { state ->
            state.copy(
                matches = state.matches.map { m ->
                    if (m.matchId == matchId) {
                        m.copy(
                            messages = m.messages + userMsg,
                            isTyping = true,
                            lastActivityMs = now,
                        )
                    } else {
                        m
                    }
                }
            )
        }

        // Enthusiastic rapid double-text reply from Mitt!
        viewModelScope.launch {
            delay(650L)
            val reply1 = MittRomneyRepository.replyToUserMessage(lang, trimmed, idCounter.incrementAndGet())
            appendMittMessage(matchId, reply1)
            delay(1300L)
            val reply2 = MittRomneyRepository.randomSpamMessage(lang, idCounter.incrementAndGet())
            appendMittMessage(matchId, reply2)
        }
    }

    fun dismissBanner() {
        _uiState.update { it.copy(activeBanner = null) }
    }

    fun toggleSoundEnabled(enabled: Boolean) {
        soundEngine.isEnabled = enabled
        _uiState.update { it.copy(soundEnabled = enabled) }
        if (enabled) {
            soundEngine.play(RetroSound.WHISTLE_TOUCHWIZ)
        }
    }

    fun toggleAutoFloodEnabled(enabled: Boolean) {
        soundEngine.play(RetroSound.DTMF_RETRO)
        _uiState.update { it.copy(autoFloodEnabled = enabled) }
        if (enabled) {
            ensureSwarmLoopRunning()
        }
    }

    fun playSoundboardSound(sound: RetroSound) {
        val wasEnabled = soundEngine.isEnabled
        soundEngine.isEnabled = true
        soundEngine.play(sound)
        soundEngine.isEnabled = wasEnabled
    }

    fun resetAllMatches() {
        soundEngine.play(RetroSound.SPRING_BOING)
        _uiState.update { state ->
            state.copy(
                matches = emptyList(),
                activeChatMatchId = null,
                totalUserLikesGiven = 0,
                totalMessagesReceived = 0,
                activeBanner = null,
                incomingLikes = MittRomneyRepository.initialIncomingLikes(),
            )
        }
    }

    private fun ensureSwarmLoopRunning() {
        if (floodJob?.isActive == true) return
        floodJob = viewModelScope.launch {
            while (isActive) {
                val state = _uiState.value
                val count = state.matches.size
                val lang = state.selectedLanguage
                if (count == 0 || !state.autoFloodEnabled || lang == null) {
                    delay(900L)
                    continue
                }

                // More Mitt Romneys = faster chaotic message storm!
                val intervalMs = when {
                    count == 1 -> 3400L
                    count == 2 -> 2500L
                    count <= 4 -> 1850L
                    count <= 8 -> 1300L
                    else -> 950L
                }
                delay(intervalMs)

                val latest = _uiState.value
                if (latest.matches.isEmpty() || !latest.autoFloodEnabled || latest.selectedLanguage == null) {
                    continue
                }
                val targetMatch = if (latest.activeChatMatchId != null && Random.nextFloat() < 0.45f) {
                    latest.matches.find { it.matchId == latest.activeChatMatchId }
                        ?: latest.matches.random()
                } else {
                    latest.matches.random()
                }

                // Show typing indicator briefly
                _uiState.update { s ->
                    s.copy(
                        matches = s.matches.map {
                            if (it.matchId == targetMatch.matchId) it.copy(isTyping = true) else it
                        }
                    )
                }
                delay(520L)

                val currentLang = _uiState.value.selectedLanguage ?: AppLanguage.NORMAL
                val text = MittRomneyRepository.randomSpamMessage(
                    currentLang,
                    idCounter.incrementAndGet() + Random.nextInt(100),
                )
                appendMittMessage(targetMatch.matchId, text)
            }
        }
    }

    private fun appendMittMessage(matchId: String, text: String) {
        val stateBefore = _uiState.value
        val match = stateBefore.matches.find { it.matchId == matchId } ?: return
        val isCurrentlyViewing = stateBefore.activeChatMatchId == matchId
        val lang = stateBefore.selectedLanguage ?: AppLanguage.NORMAL

        soundEngine.playRandomNotificationChaos()

        val msg = ChatMessage(
            id = nextId("msg"),
            senderIsUser = false,
            text = text,
            timestampLabel = currentTimeLabel(),
        )
        val now = System.currentTimeMillis()

        _uiState.update { s ->
            val updated = s.matches.map { m ->
                if (m.matchId == matchId) {
                    m.copy(
                        messages = (m.messages + msg).takeLast(80),
                        unreadCount = if (isCurrentlyViewing) 0 else m.unreadCount + 1,
                        isTyping = false,
                        lastActivityMs = now,
                    )
                } else {
                    m
                }
            }.sortedByDescending { it.lastActivityMs }
            s.copy(
                matches = updated,
                totalMessagesReceived = s.totalMessagesReceived + 1,
            )
        }

        if (!isCurrentlyViewing) {
            showBanner(
                InAppBanner(
                    id = nextId("banner"),
                    matchId = match.matchId,
                    senderName = match.profile.displayName.resolve(lang),
                    avatarRes = match.profile.photos.first().imageRes,
                    messagePreview = text,
                    isMatchAnnouncement = false,
                )
            )
        }
    }

    private fun showBanner(banner: InAppBanner) {
        _uiState.update { it.copy(activeBanner = banner) }
        bannerDismissJob?.cancel()
        bannerDismissJob = viewModelScope.launch {
            delay(3200L)
            _uiState.update { current ->
                if (current.activeBanner?.id == banner.id) current.copy(activeBanner = null) else current
            }
        }
    }
}
