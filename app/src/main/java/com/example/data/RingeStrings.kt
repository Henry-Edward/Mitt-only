package com.example.data

import com.example.model.AppLanguage

object RingeStrings {

    fun t(lang: AppLanguage, normal: String, hebrew: String): String =
        if (lang == AppLanguage.HEBREW) hebrew else normal

    fun appWordmark(lang: AppLanguage) = t(lang, "Ringe", "רינג׳")
    fun tagline(lang: AppLanguage) = t(lang, "Designed to be Mitt", "נועד להיות מיט")

    // Language Selection Screen
    fun chooseLanguageTitle(lang: AppLanguage) = t(
        lang,
        "Choose your language",
        "בחר את השפה שלך",
    )
    fun chooseLanguageSubtitle(lang: AppLanguage) = t(
        lang,
        "Every single person on here is Mitt Romney. Pick how you want him to text you relentlessly.",
        "כל פרופיל באפליקציה הזו הוא מיט רומני. בחר באיזו שפה הוא יציף אותך בהודעות.",
    )
    fun normalLabel() = "Normal"
    fun normalSubtitle() = "Classic English Mitt Romney experience"
    fun hebrewLabel() = "Hebrew  •  עברית"
    fun hebrewSubtitle() = "חוויית מיט רומני מלאה בעברית (RTL)"
    fun retroAudioNotice() = "Android 5.1+ Ready  •  100% Unhinged Retro Droid Sounds"

    // Bottom Navigation Tabs
    fun tabDiscover(lang: AppLanguage) = t(lang, "Discover", "גלה")
    fun tabStandouts(lang: AppLanguage) = t(lang, "Standouts", "בולטים")
    fun tabLikes(lang: AppLanguage) = t(lang, "Likes", "לייקים")
    fun tabMatches(lang: AppLanguage) = t(lang, "Matches", "התאמות")
    fun tabProfile(lang: AppLanguage) = t(lang, "Mitt Hub", "פרופיל")

    // Discover
    fun discoverActiveToday(lang: AppLanguage) = t(lang, "Active now", "פעיל עכשיו")
    fun verifiedMitt(lang: AppLanguage) = t(lang, "Verified Mitt", "מיט מאומת")
    fun undoPass(lang: AppLanguage) = t(lang, "Undo", "בטל")
    fun sendLikeTitle(lang: AppLanguage, name: String) =
        t(lang, "Like $name", "שלח לייק ל$name")
    fun addCommentHint(lang: AppLanguage) =
        t(lang, "Add a comment (optional)...", "הוסף הערה (אופציונלי)...")
    fun sendLikeButton(lang: AppLanguage) = t(lang, "Send Like", "שלח לייק")
    fun sendRoseButton(lang: AppLanguage) = t(lang, "Send Rose", "שלח ורד")
    fun cancelButton(lang: AppLanguage) = t(lang, "Cancel", "ביטול")
    fun passedBanner(lang: AppLanguage) = t(
        lang,
        "You passed on Mitt... here is another Mitt Romney!",
        "דילגת על מיט... הנה עוד מיט רומני!",
    )

    // Standouts
    fun standoutsTitle(lang: AppLanguage) = t(lang, "Standouts", "בולטים היום")
    fun standoutsSubtitle(lang: AppLanguage) = t(
        lang,
        "Outstanding Mitt Romneys picked just for you. Send a Rose to summon extra Mitts instantly.",
        "מיט רומנים נבחרים במיוחד בשבילך. שלח ורד כדי לזמן עוד מיטים מיד.",
    )
    fun rosesRemaining(lang: AppLanguage, count: Int) =
        t(lang, "$count Roses (∞ refills)", "$count ורדים (מילוי אינסופי)")

    // Likes You
    fun likesYouTitle(lang: AppLanguage) = t(lang, "Likes You", "אוהבים אותך")
    fun likesYouSubtitle(lang: AppLanguage) = t(
        lang,
        "These Mitt Romneys already liked you. Tap Match to unleash the messaging swarm.",
        "המיט רומנים האלה כבר עשו לך לייק. לחץ התאמה כדי לשחרר את מבול ההודעות.",
    )
    fun matchNowButton(lang: AppLanguage) = t(lang, "Match with Mitt", "התאם עם מיט")
    fun skipButton(lang: AppLanguage) = t(lang, "Pass", "דלג")
    fun allLikesCleared(lang: AppLanguage) = t(
        lang,
        "Wait... more Mitt Romneys are liking your profile right now!",
        "רגע... עוד מיט רומנים עושים לך לייק ממש עכשיו!",
    )
    fun summonMoreLikes(lang: AppLanguage) = t(lang, "Summon More Mitts", "זמן עוד מיטים")

    // Matches & Chat
    fun matchesTitle(lang: AppLanguage) = t(lang, "Matches", "התאמות")
    fun swarmCounter(lang: AppLanguage, mitts: Int, msgs: Int) = t(
        lang,
        "$mitts active Mitts  •  $msgs messages flooding in",
        "$mitts מיטים פעילים  •  $msgs הודעות בזרם",
    )
    fun emptyMatchesTitle(lang: AppLanguage) = t(lang, "No Mitts messaging you yet", "אף מיט עוד לא שלח הודעה")
    fun emptyMatchesSubtitle(lang: AppLanguage) = t(
        lang,
        "Go to Discover and like ANY Mitt Romney. He will instantly match you—and every Mitt you add spawns even more Mitts!",
        "עבור ללשונית גלה ועשה לייק לכל מיט רומני. הוא יתאים מיד — וכל מיט שתוסיף יביא עוד מיטים!",
    )
    fun goDiscoverCta(lang: AppLanguage) = t(lang, "Meet Mitt Romney", "פגוש את מיט רומני")
    fun yourTurnBadge(lang: AppLanguage) = t(lang, "MITT'S TURN x99", "תור מיט x99")
    fun bonusCloneBadge(lang: AppLanguage) = t(lang, "BONUS MITT", "מיט בונוס")
    fun typingIndicator(lang: AppLanguage) = t(lang, "Mitt is typing...", "מיט מקליד...")
    fun messageInputHint(lang: AppLanguage) = t(lang, "Message Mitt...", "שלח הודעה למיט...")
    fun matchedContextPrefix(lang: AppLanguage) = t(lang, "You liked:", "אהבת:")
    fun roseMatchedPrefix(lang: AppLanguage) = t(lang, "Rose sent on:", "ורד נשלח על:")
    fun instantMatchHeadline(lang: AppLanguage, name: String) =
        t(lang, "It's a Match with $name!", "יש התאמה עם $name!")
    fun bonusClonesSpawned(lang: AppLanguage, count: Int) = t(
        lang,
        "+$count extra Mitt Romney(s) just joined your inbox!",
        "+$count מיט רומנים נוספים הצטרפו לתיבה שלך!",
    )

    // Profile / Settings / Soundboard
    fun profileTitle(lang: AppLanguage) = t(lang, "Your Ringe Hub", "מרכז הרינג׳ שלך")
    fun userDisplayName(lang: AppLanguage) = t(lang, "You (Certified Mitt Magnet)", "אתה (מגנט מיטים מוסמך)")
    fun languageSectionTitle(lang: AppLanguage) = t(lang, "Language (Normal / Hebrew)", "שפה (רגיל / עברית)")
    fun chaosControlsTitle(lang: AppLanguage) = t(lang, "Mitt Swarm & Audio Controls", "שליטה בנחיל מיט ובסאונד")
    fun soundEffectsLabel(lang: AppLanguage) = t(lang, "Old Android Crazy Sounds", "צלילי אנדרואיד ישנים מופרעים")
    fun soundEffectsDesc(lang: AppLanguage) = t(
        lang,
        "Whistles, water drops, Droid chirps & polyphonic chimes",
        "שריקות, טיפות מים, צפצופי דרואיד וצלצולים פוליפוניים",
    )
    fun messageFloodLabel(lang: AppLanguage) = t(lang, "Auto-Message Swarm", "הצפת הודעות אוטומטית")
    fun messageFloodDesc(lang: AppLanguage) = t(
        lang,
        "Active Mitts keep texting faster as more Mitts join",
        "מיטים פעילים שולחים הודעות מהר יותר ככל שנוספים עוד",
    )
    fun soundboardTitle(lang: AppLanguage) = t(lang, "2011–2015 Android Soundboard", "לוח צלילי אנדרואיד 2011–2015")
    fun soundboardSubtitle(lang: AppLanguage) = t(
        lang,
        "Tap any retro button for authentic Lollipop & Gingerbread audio nostalgia",
        "לחץ על כל כפתור לצלילי נוסטלגיה של אנדרואיד ישן",
    )
    fun resetSwarmButton(lang: AppLanguage) = t(lang, "Unmatch All Mitts & Reset", "בטל את כל המיטים ואפס")
    fun statsMittsLabel(lang: AppLanguage) = t(lang, "Active Mitts", "מיטים פעילים")
    fun statsMsgsLabel(lang: AppLanguage) = t(lang, "Messages", "הודעות")
    fun statsChaosLevel(lang: AppLanguage) = t(lang, "Chaos Tier", "רמת כאוס")
    fun switchStartupLanguage(lang: AppLanguage) = t(lang, "Re-open Startup Language Picker", "פתח שוב מסך בחירת שפה")
}
