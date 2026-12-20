package com.example.model

import androidx.annotation.DrawableRes

enum class AppLanguage {
    NORMAL,
    HEBREW,
}

data class BilingualText(
    val normal: String,
    val hebrew: String,
) {
    fun resolve(language: AppLanguage): String = when (language) {
        AppLanguage.NORMAL -> normal
        AppLanguage.HEBREW -> hebrew
    }
}

data class MittPhoto(
    val id: String,
    @DrawableRes val imageRes: Int,
    val caption: BilingualText,
    val badge: BilingualText,
)

data class MittPrompt(
    val id: String,
    val question: BilingualText,
    val answer: BilingualText,
)

data class MittVitals(
    val age: Int,
    val height: BilingualText,
    val location: BilingualText,
    val job: BilingualText,
    val education: BilingualText,
    val drink: BilingualText,
    val lookingFor: BilingualText,
)

data class MittProfile(
    val id: String,
    val displayName: BilingualText,
    val subtitleTag: BilingualText,
    val vitals: MittVitals,
    val photos: List<MittPhoto>,
    val prompts: List<MittPrompt>,
    val openerMessages: List<BilingualText>,
    val isStandout: Boolean = false,
)

data class ChatMessage(
    val id: String,
    val senderIsUser: Boolean,
    val text: String,
    val timestampLabel: String,
    val likedSnippet: String? = null,
)

data class MittMatch(
    val matchId: String,
    val profile: MittProfile,
    val likedTargetTitle: String,
    val isRoseMatch: Boolean,
    val messages: List<ChatMessage>,
    val unreadCount: Int,
    val isTyping: Boolean = false,
    val isBonusClone: Boolean = false,
    val lastActivityMs: Long,
)

data class IncomingLike(
    val id: String,
    val profile: MittProfile,
    val comment: BilingualText,
    val targetPiece: BilingualText,
)

data class InAppBanner(
    val id: String,
    val matchId: String,
    val senderName: String,
    @DrawableRes val avatarRes: Int,
    val messagePreview: String,
    val isMatchAnnouncement: Boolean = false,
)

enum class MainTab {
    DISCOVER,
    STANDOUTS,
    LIKES_YOU,
    MATCHES,
    PROFILE,
}
