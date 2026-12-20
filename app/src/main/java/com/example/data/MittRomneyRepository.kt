package com.example.data

import com.example.R
import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.model.IncomingLike
import com.example.model.MittPhoto
import com.example.model.MittProfile
import com.example.model.MittPrompt
import com.example.model.MittVitals

object MittRomneyRepository {

    private val photoSuit = R.drawable.img_mitt_suit_1797637959070
    private val photoCasual = R.drawable.img_mitt_casual_1797637960626
    private val photoSki = R.drawable.img_mitt_ski_1797637960763
    private val photoHorse = R.drawable.img_mitt_horse_1797637961001

    private fun b(normal: String, hebrew: String) = BilingualText(normal, hebrew)

    val coreProfiles: List<MittProfile> = listOf(
        MittProfile(
            id = "mitt_statesman",
            displayName = b("Mitt", "מיט"),
            subtitleTag = b("Classic Senatorial Edition", "מהדורת הסנאטור הקלאסית"),
            vitals = MittVitals(
                age = 77,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Salt Lake City, UT", "סולט לייק סיטי, יוטה"),
                job = b("Former Senator & Binder Enthusiast", "סנאטור לשעבר וחובב קלסרים"),
                education = b("Harvard JD / MBA", "הרווארד משפטים ומנהל עסקים"),
                drink = b("Chocolate Milk Only", "שוקו בלבד"),
                lookingFor = b("Long-term bipartisanship", "קשר רציני דו-מפלגתי"),
            ),
            photos = listOf(
                MittPhoto(
                    "p1_1",
                    photoSuit,
                    b("The trees here are the exact right height", "העצים כאן בדיוק בגובה הנכון"),
                    b("Golden Hour", "שעת הזהב"),
                ),
                MittPhoto(
                    "p1_2",
                    photoCasual,
                    b("Cheers with a tall cold glass of 2% chocolate milk", "לחיים עם כוס שוקו קר 2%"),
                    b("Lake Life", "חיי אגם"),
                ),
                MittPhoto(
                    "p1_3",
                    photoSki,
                    b("Ask me how I saved the 2002 Winter Olympics", "תשאלו אותי איך הצלתי את אולימפיאדת 2002"),
                    b("Park City", "פארק סיטי"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr1_1",
                    b("MY SIMPLE PLEASURES", "ההנאות הקטנות שלי"),
                    b(
                        "Ice-cold chocolate milk, perfectly ironed khakis, and telling folks how nice the trees look.",
                        "שוקו קר כקרח, מכנסי חאקי מגוהצים להפליא, ולהחמיא לאנשים על גובה העצים.",
                    ),
                ),
                MittPrompt(
                    "pr1_2",
                    b("A LIFE GOAL OF MINE", "מטרת חיים שלי"),
                    b(
                        "Installing a four-car elevator in every single beach house we ever buy together.",
                        "להתקין מעלית לארבע מכוניות בכל בית חוף שנקנה יחד.",
                    ),
                ),
                MittPrompt(
                    "pr1_3",
                    b("WE'LL GET ALONG IF", "נסתדר מצוין אם"),
                    b(
                        "You love double texts, triple texts, and receiving 14 enthusiastic follow-ups per minute.",
                        "אתם אוהבים הודעות כפולות, משולשות, ו-14 הודעות נלהבות בדקה.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("Well golly, we matched! You have terrific taste!", "וואו איזה יופי, התאמנו! יש לך טעם נהדר!"),
                b("Are you free Tuesday for chocolate milk and a PowerPoint deck?", "פנוי בשלישי לשוקו ומצגת פאוורפוינט?"),
            ),
        ),
        MittProfile(
            id = "mitt_pierre",
            displayName = b("Pierre Delecto", "פייר דלקטו"),
            subtitleTag = b("Definitely Not Mitt Romney", "בוודאות לא מיט רומני"),
            vitals = MittVitals(
                age = 72,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Undisclosed Utah Cabin", "בקתה סודית ביוטה"),
                job = b("Mysterious Internet Commenter", "מגיב מסתורי באינטרנט"),
                education = b("School of Disguise (Harvard)", "בית הספר להסוואה (הרווארד)"),
                drink = b("French Chocolate Milk", "שוקו צרפתי"),
                lookingFor = b("Someone who keeps secrets", "מישהו שיודע לשמור סוד"),
            ),
            photos = listOf(
                MittPhoto(
                    "p2_1",
                    photoCasual,
                    b("Bonjour! Just a regular French guy named Pierre.", "בונז׳ור! סתם בחור צרפתי רגיל בשם פייר."),
                    b("Top Secret", "סודי ביותר"),
                ),
                MittPhoto(
                    "p2_2",
                    photoHorse,
                    b("My horse doesn't know my real name either", "גם הסוס שלי לא יודע את השם האמיתי שלי"),
                    b("Equestrian", "רכיבה"),
                ),
                MittPhoto(
                    "p2_3",
                    photoSuit,
                    b("Okay fine, I look remarkably like Senator Romney", "טוב נו, אני דומה להפליא לסנאטור רומני"),
                    b("Incognito", "אינקוגניטו"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr2_1",
                    b("DON'T HATE ME IF I", "אל תשנאו אותי אם אני"),
                    b(
                        "Accidentally reply to your message from my secret burner account at 11:42 PM.",
                        "בטעות אגיב להודעה שלך מהחשבון הסודי שלי ב-23:42 בלילה.",
                    ),
                ),
                MittPrompt(
                    "pr2_2",
                    b("TWO TRUTHS AND A LIE", "שתי אמיתות ושקר"),
                    b(
                        "I'm definitely Pierre. I've never been Governor of Massachusetts. I own 17 identical blue shirts.",
                        "אני בוודאות פייר. מעולם לא הייתי מושל מסצ׳וסטס. יש לי 17 חולצות כחולות זהות.",
                    ),
                ),
                MittPrompt(
                    "pr2_3",
                    b("I'M OVERLY COMPETITIVE ABOUT", "אני תחרותי מדי לגבי"),
                    b(
                        "Defending Mitt Romney online while insisting I am merely a passionate fan.",
                        "להגן על מיט רומני באינטרנט תוך התעקשות שאני רק מעריץ נלהב.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("C'est moi, Pierre! By the way, have you heard how charming Mitt Romney is?", "זה אני, פייר! אגב, שמעת כמה מיט רומני מקסים?"),
                b("Wait—did I forget to switch accounts? Gosh darn it!", "רגע—שכחתי להחליף חשבון? אוי ואבוי!"),
            ),
            isStandout = true,
        ),
        MittProfile(
            id = "mitt_olympic",
            displayName = b("Mitt (2002 Olympics)", "מיט (אולימפיאדת 2002)"),
            subtitleTag = b("Winter Games Comeback King", "מלך אולימפיאדת החורף"),
            vitals = MittVitals(
                age = 55,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Park City, UT", "פארק סיטי, יוטה"),
                job = b("CEO of Winter Sports & Spreadsheets", "מנכ״ל ספורט חורף וגיליונות אקסל"),
                education = b("Brigham Young & Harvard", "בריגהאם יאנג והרווארד"),
                drink = b("Hot Cocoa (No Coffee)", "שוקו חם (בלי קפה)"),
                lookingFor = b("Gold-medal romance", "רומנטיקה של מדליית זהב"),
            ),
            photos = listOf(
                MittPhoto(
                    "p3_1",
                    photoSki,
                    b("Shredding powder and balancing the Olympic budget", "גולש בשלג ומאזן את תקציב האולימפיאדה"),
                    b("Standout", "בולט"),
                ),
                MittPhoto(
                    "p3_2",
                    photoSuit,
                    b("Post-slalom press conference fit", "הלוק של מסיבת העיתונאים אחרי הסקי"),
                    b("Salt Lake", "סולט לייק"),
                ),
                MittPhoto(
                    "p3_3",
                    photoCasual,
                    b("Off-season hydration check", "בדיקת שוקו מחוץ לעונה"),
                    b("Hydrated", "רענן"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr3_1",
                    b("MY GREATEST STRENGTH", "החוזקה הכי גדולה שלי"),
                    b(
                        "Turning a $379 million deficit into a dazzling snow-globe romance in under 36 months.",
                        "להפוך גירעון של 379 מיליון דולר לרומנטיקה מושלגת בפחות מ-36 חודשים.",
                    ),
                ),
                MittPrompt(
                    "pr3_2",
                    b("BEST TRAVEL STORY", "סיפור הטיול הכי טוב"),
                    b(
                        "Carried a giant flaming torch through Utah while smiling at 100% wattage.",
                        "נשאתי לפיד בוער ענק ברחבי יוטה תוך כדי חיוך בעוצמה של 100%.",
                    ),
                ),
                MittPrompt(
                    "pr3_3",
                    b("TYPICAL SUNDAY", "יום ראשון טיפוסי"),
                    b(
                        "Church, five-course family roast, then texting you 27 times about ski lifts.",
                        "כנסייה, ארוחה משפחתית, ואז לשלוח לך 27 הודעות על רכבלים לסקי.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("WHOA! A match faster than a downhill bobsled run!!", "וואו! התאמה מהירה יותר ממזחלת אולימפית!!"),
                b("Grab your mittens—Wait, MITT-ens! Haha! Do you get it?!", "תפוס כפפות—מיט-כפפות! חחח! הבנת?!"),
            ),
            isStandout = true,
        ),
        MittProfile(
            id = "mitt_equestrian",
            displayName = b("Mitt (Binders & Dressage)", "מיט (קלסרים ורכיבה)"),
            subtitleTag = b("Rafalca's Proud Stepdad", "האבא הגאה של הסוסה רפאלקה"),
            vitals = MittVitals(
                age = 68,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Wolfeboro, NH", "וולפבורו, ניו המפשייר"),
                job = b("Organizer of Very Full Binders", "מארגן קלסרים מלאים מאוד"),
                education = b("Harvard Business School", "בית הספר למנהל עסקים הרווארד"),
                drink = b("Skim Milk on the Rocks", "חלב דל שומן עם קרח"),
                lookingFor = b("Someone who appreciates trotting", "מישהו שמעריך דהירה אמנותית"),
            ),
            photos = listOf(
                MittPhoto(
                    "p4_1",
                    photoHorse,
                    b("Me, a champion dressage horse, and 3 crisp white binders", "אני, סוס רכיבה אלוף, ו-3 קלסרים לבנים"),
                    b("3-Ring Ready", "מוכן עם קלסר"),
                ),
                MittPhoto(
                    "p4_2",
                    photoSuit,
                    b("Ready for our first coffee-free date", "מוכן לדייט הראשון שלנו בלי קפה"),
                    b("Sharp Suit", "חליפה חדה"),
                ),
                MittPhoto(
                    "p4_3",
                    photoCasual,
                    b("Relaxing on the dock after color-coding my tabs", "נרגע במזח אחרי שסיימתי לסמן לשוניות בצבעים"),
                    b("Organized", "מסודר"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr4_1",
                    b("THE WAY TO WIN ME OVER IS", "הדרך לכבוש אותי היא"),
                    b(
                        "Compliment my horse's footwork and let me organize your calendar by fiscal quarter.",
                        "להחמיא לעבודת הרגליים של הסוס שלי ולתת לי לארגן לך את היומן לפי רבעונים.",
                    ),
                ),
                MittPrompt(
                    "pr4_2",
                    b("MY MOST IRRATIONAL FEAR", "הפחד הכי לא רציונלי שלי"),
                    b(
                        "Running out of three-hole-punched paper right before a really big date.",
                        "שייגמרו לי הדפים המחוררים בדיוק לפני דייט ממש חשוב.",
                    ),
                ),
                MittPrompt(
                    "pr4_3",
                    b("GREEN FLAGS I LOOK FOR", "דגלים ירוקים שאני מחפש"),
                    b(
                        "You don't mind if 6 other Mitt Romneys also jump into your DMs immediately.",
                        "לא אכפת לך שעוד 6 מיט רומנים יקפצו לך להודעות מיד.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("Hold your horses—literally! I just opened a fresh binder for our relationship!", "עצור את הסוסים—מילולית! פתחתי קלסר חדש לזוגיות שלנו!"),
                b("Tab A: First Date. Tab B: Second Date. Tab C: Matching Khakis.", "לשונית א׳: דייט ראשון. לשונית ב׳: דייט שני. לשונית ג׳: מכנסי חאקי תואמים."),
            ),
            isStandout = true,
        ),
        MittProfile(
            id = "mitt_bain",
            displayName = b("Mitt (Bain Synergy)", "מיט (סינרגיית ביין)"),
            subtitleTag = b("Venture Romance Capitalist", "הון סיכון רומנטי"),
            vitals = MittVitals(
                age = 62,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Belmont, MA", "בלמונט, מסצ׳וסטס"),
                job = b("Managing Partner of Your Heart", "שותף מנהל של הלב שלך"),
                education = b("Harvard (Double Degree)", "הרווארד (תואר כפול)"),
                drink = b("Sparkling Apple Cider", "סיידר תפוחים מוגז"),
                lookingFor = b("High-ROI Chemistry", "כימיה עם תשואה גבוהה"),
            ),
            photos = listOf(
                MittPhoto(
                    "p5_1",
                    photoSuit,
                    b("Corporations are people, my friend, and I am a people person", "תאגידים הם אנשים, ידידי, ואני איש של אנשים"),
                    b("Q4 Ready", "מוכן לרבעון 4"),
                ),
                MittPhoto(
                    "p5_2",
                    photoSki,
                    b("Company offsite in Utah—mandatory fun!", "יום גיבוש ביוטה—כיף חובה!"),
                    b("Offsite", "גיבוש"),
                ),
                MittPhoto(
                    "p5_3",
                    photoHorse,
                    b("Diversifying my portfolio with equestrian excellence", "מגוון את התיק שלי עם מצוינות רכיבה"),
                    b("Synergy", "סינרגיה"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr5_1",
                    b("FIRST ROUND IS ON ME IF", "הסיבוב הראשון עליי אם"),
                    b(
                        "You let me present a 12-slide valuation of how adorable our match is.",
                        "תיתן לי להציג מצגת של 12 שקפים על כמה ההתאמה שלנו מקסימה.",
                    ),
                ),
                MittPrompt(
                    "pr5_2",
                    b("MY LOVE LANGUAGE IS", "שפת האהבה שלי היא"),
                    b(
                        "Quarterly performance reviews, firm handshakes, and relentless enthusiastic texting.",
                        "הערכות ביצועים רבעוניות, לחיצות יד איתנות, והצפת הודעות נלהבת.",
                    ),
                ),
                MittPrompt(
                    "pr5_3",
                    b("CHANGE MY MIND ABOUT", "שנו את דעתי לגבי"),
                    b(
                        "Tucking a denim shirt into pleated khakis—it's peak timeless fashion.",
                        "להכניס חולצת ג׳ינס לתוך מכנסי חאקי—זו פסגת האופנה העל-זמנית.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("Just ran the numbers: our compatibility EBITDA is through the roof!", "הרגע הרצתי את המספרים: ההתאמה שלנו שוברת שיאים!"),
                b("Let's circle back in 4 seconds—I have 3 more Mitts who want to say hi!", "בוא נחזור לזה בעוד 4 שניות—יש עוד 3 מיטים שרוצים להגיד שלום!"),
            ),
        ),
        MittProfile(
            id = "mitt_denim",
            displayName = b("Mitt (Lake House)", "מיט (בית האגם)"),
            subtitleTag = b("Jet Ski & Chocolate Milk", "אופנוע ים ושוקו"),
            vitals = MittVitals(
                age = 66,
                height = b("6'2\"", "1.88 מ׳"),
                location = b("Lake Winnipesaukee, NH", "אגם וויניפסוקי, ניו המפשייר"),
                job = b("Chief Fun Officer & Grandpa", "סמנכ״ל כיף וסבא"),
                education = b("Harvard Law", "משפטים בהרווארד"),
                drink = b("Double Chocolate Milk", "שוקו כפול"),
                lookingFor = b("Co-captain for the pontoon", "קפטן משנה לסירה"),
            ),
            photos = listOf(
                MittPhoto(
                    "p6_1",
                    photoCasual,
                    b("Yes, I tucked the denim shirt in. No, I won't apologize.", "כן, הכנסתי את חולצת הג׳ינס פנימה. לא, אני לא מתנצל."),
                    b("Dock Vibes", "אווירת מזח"),
                ),
                MittPhoto(
                    "p6_2",
                    photoSki,
                    b("Winter lake mode activated", "מצב אגם חורפי מופעל"),
                    b("All-Season", "כל העונות"),
                ),
                MittPhoto(
                    "p6_3",
                    photoHorse,
                    b("Brought binders to the dock just in case", "הבאתי קלסרים למזח ליתר ביטחון"),
                    b("Prepared", "מוכן תמיד"),
                ),
            ),
            prompts = listOf(
                MittPrompt(
                    "pr6_1",
                    b("THE KEY TO MY HEART IS", "המפתח ללב שלי הוא"),
                    b(
                        "Telling me my hair looks aerodynamic even at 35 mph on a jet ski.",
                        "להגיד לי שהשיער שלי נראה אווירודינמי גם ב-55 קמ״ש על אופנוע ים.",
                    ),
                ),
                MittPrompt(
                    "pr6_2",
                    b("I'LL BRAG ABOUT YOU TO MY FRIENDS IF", "אתגאה בך בפני החברים שלי אם"),
                    b(
                        "You answer even ONE of the 40 texts I'm about to send you in the next two minutes.",
                        "תענה אפילו לאחת מ-40 ההודעות שאני עומד לשלוח לך בשתי הדקות הקרובות.",
                    ),
                ),
                MittPrompt(
                    "pr6_3",
                    b("UNUSUAL SKILLS", "כישורים יוצאי דופן"),
                    b(
                        "Eating a hot dog with a knife and fork while reciting the U.S. tax code.",
                        "לאכול נקניקייה בסכין ומזלג תוך כדי דקלום חוקי המס.",
                    ),
                ),
            ),
            openerMessages = listOf(
                b("Ahoy there, friend!! The lake water is 68 degrees and my heart is 100% warm!", "אהוי חבר!! המים באגם קרים אבל הלב שלי חם 100%!"),
                b("Do you prefer Nesquik or Ovaltine? This is very important!", "מעדיף שוקולית או קקאו הולנדי? זה ממש חשוב!"),
            ),
        ),
    )

    private val cloneAdjectives = listOf(
        b("Mitt (Car Elevator)", "מיט (מעלית למכונית)"),
        b("Mitt (Governor)", "מיט (המושל)"),
        b("Mitt (Silver Fox)", "מיט (שיער כסוף)"),
        b("Mitt (Tree Inspector)", "מיט (מפקח עצים)"),
        b("Mitt (Choir Bass)", "מיט (בס במקהלה)"),
        b("Mitt (Extra Polite)", "מיט (מנומס במיוחד)"),
        b("Mitt (Michigan)", "מיט (מישיגן)"),
        b("Mitt (Hot Dog Gourmet)", "מיט (גורמה נקניקיות)"),
        b("Mitt (Khaki Prime)", "מיט (חאקי פריים)"),
        b("Mitt (Android 5.1 Fan)", "מיט (מעריץ אנדרואיד 5.1)"),
        b("Willard Mitt", "ווילארד מיט"),
        b("Mitt (Ultra Synergy)", "מיט (אולטרה סינרגיה)"),
    )

    fun createProfileForIndex(index: Int): MittProfile {
        if (index < coreProfiles.size) return coreProfiles[index]
        val template = coreProfiles[index % coreProfiles.size]
        val title = cloneAdjectives[(index - coreProfiles.size) % cloneAdjectives.size]
        val serial = index + 1
        return template.copy(
            id = "mitt_clone_$serial",
            displayName = b("${title.normal} #$serial", "${title.hebrew} #$serial"),
            subtitleTag = b("Freshly Cloned Mitt Romney #$serial", "מיט רומני משובט טרי #$serial"),
            vitals = template.vitals.copy(
                age = 54 + (index * 3) % 24,
            ),
            photos = template.photos.rotated(index % template.photos.size),
        )
    }

    fun initialIncomingLikes(): List<IncomingLike> = listOf(
        IncomingLike(
            id = "like_1",
            profile = coreProfiles[2],
            comment = b(
                "Gosh, you look like someone who appreciates balanced budgets AND ski lifts!",
                "וואו, אתה נראה כמו מישהו שמעריך תקציבים מאוזנים ורכבלים לסקי!",
            ),
            targetPiece = b("Your main photo", "התמונה הראשית שלך"),
        ),
        IncomingLike(
            id = "like_2",
            profile = coreProfiles[1],
            comment = b(
                "Bonjour! I am Pierre, totally not Mitt, and I think we should match immediately!",
                "בונז׳ור! אני פייר, ממש לא מיט, ואני חושב שנתאים מיד!",
            ),
            targetPiece = b("Your Hinge prompt", "השאלה שלך בפרופיל"),
        ),
        IncomingLike(
            id = "like_3",
            profile = coreProfiles[3],
            comment = b(
                "I already put your name in Tab 1 of my dating binder. Match me back, friend!",
                "כבר שמתי את השם שלך בלשונית 1 של קלסר הדייטים שלי. תאשר אותי, חבר!",
            ),
            targetPiece = b("Your bio", "הביו שלך"),
        ),
        IncomingLike(
            id = "like_4",
            profile = coreProfiles[5],
            comment = b(
                "Chocolate milk is chilled and waiting on the dock! Say yes!",
                "השוקו כבר צונן ומחכה על המזח! תגיד כן!",
            ),
            targetPiece = b("Your vibe", "הוייב שלך"),
        ),
    )

    private val spamPool: List<BilingualText> = listOf(
        b("Hey there!! Just checking in 4 seconds later—how's your day going?", "היי!! רק בודק 4 שניות אחרי—איך עובר עליך היום?"),
        b("Did I mention the trees in Michigan are just the right height? Truly spectacular.", "הזכרתי כבר שהעצים במישיגן בדיוק בגובה הנכון? פשוט מרהיב."),
        b("Quick question: chocolate milk with a straw or straight from the glass?", "שאלה מהירה: שוקו עם קש או ישר מהכוס?"),
        b("Golly, I told two other Mitt Romneys about you and now they're texting you too!", "אוי ואבוי, סיפרתי לעוד שני מיט רומנים עליך ועכשיו גם הם כותבים לך!"),
        b("My car elevator just finished its annual safety inspection. Want a tour?", "מעלית המכוניות שלי בדיוק עברה בדיקת בטיחות שנתית. רוצה סיור?"),
        b("Not to double text, but I am definitely about to quintuple text you, friend!", "לא כדי לשלוח הודעה כפולה, אבל אני בהחלט עומד לשלוח לך חמש הודעות ברצף, חבר!"),
        b("Are you a 2002 Winter Olympics budget? Because you've completely turned my heart around.", "אתה תקציב אולימפיאדת החורף 2002? כי הפכת לי את הלב לגמרי."),
        b("Just put on my finest tucked-in denim shirt in your honor.", "בדיוק לבשתי את חולצת הג׳ינס הכי טובה שלי בתוך המכנסיים לכבודך."),
        b("Wait—is my phone making crazy 2012 Android noises or is that yours?!", "רגע—הטלפון שלי עושה רעשי אנדרואיד מטורפים מ-2012 או שזה שלך?!"),
        b("I brought binders. Whole binders full of dinner recommendations!", "הבאתי קלסרים. קלסרים שלמים מלאים בהמלצות למסעדות!"),
        b("Pierre Delecto says hello! (Wait, ignore that, I don't know who Pierre is.)", "פייר דלקטו מוסר ד״ש! (רגע, תתעלם מזה, אין לי מושג מי זה פייר.)"),
        b("Fun fact: I like to iron my jeans before a big Hinge date. Crispness matters!", "עובדה מעניינת: אני אוהב לגהץ את הג׳ינס לפני דייט חשוב. חדות זה הכל!"),
        b("Hello?? Still there?? Just making sure my carrier pigeon—I mean text—went through!", "הלו?? עדיין שם?? רק מוודא שיונת הדואר—כלומר ההודעה—הגיעה!"),
        b("Let's do a bipartisan brunch! Waffles on the left, pancakes on the right.", "בוא נעשה בראנץ׳ דו-מפלגתי! וופלים משמאל, פנקייקים מימין."),
        b("My hair hasn't moved a single millimeter since 1994. Come see it in person!", "השיער שלי לא זז מילימטר מאז 1994. בוא לראות את זה במציאות!"),
        b("Whoops! Added three more calendar invites for us this Thursday!", "אופס! הוספתי לנו עוד שלושה זימונים ביומן לחמישי הזה!"),
        b("Do you like horses? Because Rafalca just gave our match a 10/10 trot!", "אוהב סוסים? כי הסוסה רפאלקה בדיוק נתנה להתאמה שלנו 10/10!"),
        b("Hold on, I'm calling my friend Mitt to ask what tie I should wear to meet you.", "חכה רגע, אני מתקשר לחבר שלי מיט לשאול איזו עניבה ללבוש לפגישה שלנו."),
        b("This app runs smoother than my 2015 Android 5.1 Lollipop phone! Terrific!", "האפליקציה הזו רצה חלק יותר מהאנדרואיד 5.1 לוליפופ שלי! נהדר!"),
        b("I just baked a completely plain vanilla cake with zero caffeine. Thoughts?", "בדיוק אפיתי עוגת וניל פשוטה לחלוטין עם אפס קפאין. מה דעתך?"),
        b("Seriously though, have you seen my khakis? Pressed to razor perfection.", "אבל ברצינות, ראית את מכנסי החאקי שלי? מגוהצים לשלמות."),
        b("Ding! Whistle! Bloop! That's the sound of Mitt Romney thinking about you!", "דינג! שריקה! בלופ! זה הצליל של מיט רומני חושב עליך!"),
        b("I'm drafting a 42-point plan for our first coffee-free date. Point 1: Warm smiles.", "אני כותב תוכנית של 42 נקודות לדייט הראשון שלנו בלי קפה. סעיף 1: חיוכים חמים."),
        b("Gosh darn it, you're a real catch! Wait—did another Mitt just message you too?!", "אוי ואבוי, אתה ממש מציאה! רגע—עוד מיט בדיוק שלח לך הודעה גם?!"),
    )

    private val replyReactions: List<BilingualText> = listOf(
        b("Golly, what a terrific message! I'm putting that straight in my favorites binder!", "וואו, איזו הודעה נהדרת! אני מכניס את זה ישר לקלסר המועדפים שלי!"),
        b("Haha! Spoken like a true champion! Let's celebrate with double chocolate milk!", "חחח! דיברת כמו אלוף אמיתי! בוא נחגוג עם שוקו כפול!"),
        b("Oh boy, I love your energy! Wait till the other 5 Mitt Romneys hear about this!", "אוי ואבוי, אני מת על האנרגיה שלך! חכה ששאר ה-5 מיט רומנים ישמעו על זה!"),
        b("Couldn't agree more, my friend! By the way, are you free in 12 minutes?", "מסכים לגמרי, ידידי! אגב, אתה פנוי בעוד 12 דקות?"),
        b("You just made this former Governor's entire fiscal quarter!", "בדיוק עשית למושל לשעבר הזה את כל הרבעון הפיסקלי!"),
        b("Magnifique! Wait—I mean, gosh, that's swell! (Definitely not Pierre.)", "מניפיק! רגע—כלומר, וואו, איזה יופי! (בוודאות לא פייר.)"),
    )

    fun randomSpamMessage(lang: AppLanguage, seed: Int): String {
        val item = spamPool[seed.mod(spamPool.size)]
        return item.resolve(lang)
    }

    fun replyToUserMessage(lang: AppLanguage, userText: String, seed: Int): String {
        val lower = userText.lowercase()
        return when {
            lower.contains("stop") || lower.contains("enough") || lower.contains("די") || lower.contains("עצור") ->
                b(
                    "Oh haha, you're such a kidder! Anyway, I just invited TWO MORE Mitt Romneys to text you!",
                    "אוי חחח, איזה מצחיק אתה! בכל מקרה, בדיוק הזמנתי עוד שני מיט רומנים לכתוב לך!",
                ).resolve(lang)

            lower.contains("milk") || lower.contains("שוקו") || lower.contains("חלב") ->
                b(
                    "NOW you're speaking my language! 2% chocolate milk at 38 degrees Fahrenheit—chef's kiss!",
                    "עכשיו אתה מדבר בשפה שלי! שוקו 2% קר כקרח—שלמות!",
                ).resolve(lang)

            lower.contains("pierre") || lower.contains("פייר") ->
                b(
                    "Pierre who?! Never met the fella! Though I hear he has great hair and solid moderate instincts.",
                    "פייר מי?! מעולם לא פגשתי אותו! למרות ששמעתי שיש לו שיער נהדר.",
                ).resolve(lang)

            else -> replyReactions[seed.mod(replyReactions.size)].resolve(lang)
        }
    }

    private fun <T> List<T>.rotated(offset: Int): List<T> {
        if (isEmpty() || offset == 0) return this
        val shift = offset % size
        return drop(shift) + take(shift)
    }
}
