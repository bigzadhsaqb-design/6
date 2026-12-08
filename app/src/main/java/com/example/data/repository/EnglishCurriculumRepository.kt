package com.example.data.repository

import com.example.data.model.AlphabetLetter
import com.example.data.model.BilingualExample
import com.example.data.model.GrammarRule
import com.example.data.model.LessonModule
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion

object EnglishCurriculumRepository {

    val alphabet: List<AlphabetLetter> = listOf(
        AlphabetLetter('A', 'a', "اِی", "صدای «اَ» (مثل Cat) یا «اِی» (مثل Cake)", true, "Apple", "سیب"),
        AlphabetLetter('B', 'b', "بی", "صدای «ب»", false, "Book", "کتاب"),
        AlphabetLetter('C', 'c', "سی", "قبل از e, i, y صدای «س» و بقیه موارد «ک»", false, "Cat / City", "گربه / شهر"),
        AlphabetLetter('D', 'd', "دی", "صدای «د»", false, "Door", "در"),
        AlphabetLetter('E', 'e', "ای", "صدای «اِ» کوتاه (مثل Pen) یا «ای» کشیده", true, "Egg", "تخم‌مرغ"),
        AlphabetLetter('F', 'f', "اِف", "صدای «ف»", false, "Fish", "ماهی"),
        AlphabetLetter('G', 'g', "جی", "صدای «گ» (مثل Go) یا «ج» قبل از e, i", false, "Girl", "دختر"),
        AlphabetLetter('H', 'h', "اِیچ", "صدای «هـ»", false, "Home", "خانه"),
        AlphabetLetter('I', 'i', "آی", "صدای «اِ/ای» کوتاه (مثل Sit) یا «آی» (مثل Bike)", true, "Iran", "ایران"),
        AlphabetLetter('J', 'j', "جِی", "صدای «ج»", false, "Juice", "آبمیوه"),
        AlphabetLetter('K', 'k', "کِی", "صدای «ک»", false, "Key", "کلید"),
        AlphabetLetter('L', 'l', "اِل", "صدای «ل»", false, "Lamp", "چراغ"),
        AlphabetLetter('M', 'm', "اِم", "صدای «م»", false, "Moon", "ماه"),
        AlphabetLetter('N', 'n', "اِن", "صدای «ن»", false, "Name", "نام"),
        AlphabetLetter('O', 'o', "اُ", "صدای «آ/اُ» (مثل Box) یا «اُو» (مثل Go)", true, "Orange", "پرتقال"),
        AlphabetLetter('P', 'p', "پی", "صدای «پ» (با ph صدای «ف» می‌دهد)", false, "Pen", "خودکار"),
        AlphabetLetter('Q', 'q', "کیو", "معمولاً با u می‌آید و صدای «کو» می‌دهد", false, "Queen", "ملکه"),
        AlphabetLetter('R', 'r', "آر", "صدای «ر» نرم", false, "Rain", "باران"),
        AlphabetLetter('S', 's', "اِس", "صدای «س» (با sh صدای «ش» می‌دهد)", false, "Sun", "خورشید"),
        AlphabetLetter('T', 't', "تی", "صدای «ت» (با th صدای ث/ذ می‌دهد)", false, "Tea", "چای"),
        AlphabetLetter('U', 'u', "یو", "صدای «آ» کوتاه (مثل Cup) یا «یو» (مثل Use)", true, "Umbrella", "چتر"),
        AlphabetLetter('V', 'v', "وی", "صدای «و» (دندان بالا روی لب پایین)", false, "Van", "ون"),
        AlphabetLetter('W', 'w', "دابلیو", "صدای «و» با لب‌های غنچه (مثل Water)", false, "Water", "آب"),
        AlphabetLetter('X', 'x', "اِکس", "صدای «کس»", false, "Box", "جعبه"),
        AlphabetLetter('Y', 'y', "وای", "صدای «ی» (مثل Yes) یا در پایان کلمه «ای/آی»", false, "Yellow", "زرد"),
        AlphabetLetter('Z', 'z', "زی / زِد", "صدای «ز»", false, "Zoo", "باغ‌وحش")
    )

    val lessons: List<LessonModule> = listOf(
        LessonModule(
            id = "lesson_phonics",
            number = 1,
            titleFa = "الفبا و قوانین خواندن کلمات",
            subtitleFa = "۲۶ حرف، ۵ حرف صدادار، ترکیب‌های sh/ch/ph و قانون e ساکت",
            tagFa = "از صفر",
            estimatedMinutes = 4,
            rules = listOf(
                GrammarRule(
                    titleFa = "حروف صدادار (Vowels) و بی‌صدا (Consonants)",
                    explanationFa = "الفبای انگلیسی ۲۶ حرف دارد. ۵ حرف آن صدادار هستند (A, E, I, O, U) و مثل مصوت‌ها کمک می‌کنند کلمات را بخوانیم. ۲۱ حرف باقی‌مانده بی‌صدا هستند.",
                    examples = listOf(
                        BilingualExample("Vowels: A, E, I, O, U", "۵ حرف صدادار اصلی"),
                        BilingualExample("Consonants: B, C, D, F, ...", "۲۱ حرف بی‌صدا")
                    ),
                    tipFa = "حرف Y بعضی وقت‌ها نقش صدادار بازی می‌کند، اما جزو ۵ حرف صدادار اصلی شمارش نمی‌شود."
                ),
                GrammarRule(
                    titleFa = "ترکیب‌های دو حرفی پرکاربرد",
                    explanationFa = "در انگلیسی وقتی دو حرف کنار هم می‌آیند صدای جدیدی می‌سازند که دانستن آن‌ها خواندن را خیلی راحت می‌کند:",
                    examples = listOf(
                        BilingualExample("sh → Ship (شیپ)", "صدای «ش» — کشتی"),
                        BilingualExample("ch → Chair (چِیر)", "صدای «چ» — صندلی"),
                        BilingualExample("ph → Phone (فُون)", "صدای «ف» — تلفن"),
                        BilingualExample("th → Think / This", "نوک زبان بین دندان‌ها (ث / ذ)")
                    )
                ),
                GrammarRule(
                    titleFa = "قانون حرف C و قانون e ساکت (Silent e)",
                    explanationFa = "اگر بعد از حرف C حروف (e, i, y) بیاید صدای «س» می‌دهد و در بقیه موارد صدای «ک» دارد. همچنین اگر آخر کلمه‌ای e بیاید، خودش خوانده نمی‌شود اما صدای حرف صدادار قبلی را کشیده و شبیه اسمش در الفبا می‌کند.",
                    examples = listOf(
                        BilingualExample("City (سیتی) / Cat (کَت)", "C قبل از i صدای «س»، قبل از a صدای «ک»"),
                        BilingualExample("Cap (کَپ) → Cape (کِیپ)", "e ساکت صدای a را از «اَ» به «اِی» تغییر داد")
                    ),
                    tipFa = "در امتحان از تفاوت Cap و Cape و صدای C قبل از e, i, y سوال آمده است!"
                )
            )
        ),
        LessonModule(
            id = "lesson_articles_plurals",
            number = 2,
            titleFa = "حروف تعریف (a / an) و جمع بستن اسم‌ها",
            subtitleFa = "چه زمانی a و چه زمانی an بگذاریم؟ قوانین s، es و جمع‌های بی‌قاعده",
            tagFa = "پایه",
            estimatedMinutes = 4,
            rules = listOf(
                GrammarRule(
                    titleFa = "استفاده از a و an برای اسم مفرد",
                    explanationFa = "وقتی درباره یک چیز مفرد و نامشخص صحبت می‌کنیم از a یا an استفاده می‌کنیم. اگر کلمه با صدای حروف صدادار (a, e, i, o, u) شروع شود an و در غیر این صورت a می‌گذاریم.",
                    examples = listOf(
                        BilingualExample("an apple / an orange", "چون با صدای صدادار شروع شده‌اند"),
                        BilingualExample("a book / a car", "چون با حرف بی‌صدا شروع شده‌اند")
                    ),
                    tipFa = "دقت کنید اگر دو اسم در یک جمله باشند، برای هر کدام جداگانه تصمیم می‌گیریم."
                ),
                GrammarRule(
                    titleFa = "جمع بستن با s و es",
                    explanationFa = "برای جمع بستن بیشتر اسم‌ها در انگلیسی آخر آن‌ها s اضافه می‌کنیم. اما اگر اسم به (s, sh, ch, x, o) ختم شود، برای راحتی تلفظ es اضافه می‌کنیم.",
                    examples = listOf(
                        BilingualExample("book → books", "کتاب ← کتاب‌ها"),
                        BilingualExample("box → boxes", "جعبه ← جعبه‌ها (چون به x ختم شده)"),
                        BilingualExample("bus → buses", "اتوبوس ← اتوبوس‌ها")
                    )
                ),
                GrammarRule(
                    titleFa = "جمع‌های بی‌قاعده معروف",
                    explanationFa = "بعضی اسم‌ها با s جمع بسته نمی‌شوند و شکلشان عوض می‌شود. مهم‌ترین آن‌ها را به خاطر بسپارید:",
                    examples = listOf(
                        BilingualExample("child → children", "کودک ← کودکان (غلط است بگوییم childs)"),
                        BilingualExample("man → men / woman → women", "مرد ← مردان / زن ← زنان")
                    )
                )
            )
        ),
        LessonModule(
            id = "lesson_to_be",
            number = 3,
            titleFa = "ضمایر فاعلی و افعال بودن (To Be)",
            subtitleFa = "کاربرد درست am, is, are با ضمایر I, He, She, It, We, You, They",
            tagFa = "پایه",
            estimatedMinutes = 3,
            rules = listOf(
                GrammarRule(
                    titleFa = "ضمایر فاعلی در انگلیسی",
                    explanationFa = "به جای تکرار اسم افراد یا اشیا از ضمیر فاعلی استفاده می‌کنیم: I (من)، You (تو/شما)، He (او مذکر)، She (او مونث)، It (آن برای حیوان و شیء)، We (ما)، They (آن‌ها).",
                    examples = listOf(
                        BilingualExample("Sara is my friend. She is from Iran.", "برای سارا (مونث) از She استفاده می‌کنیم."),
                        BilingualExample("My sister and I = We", "خواهرم و من یعنی «ما»")
                    )
                ),
                GrammarRule(
                    titleFa = "صرف فعل To Be (هستم، هستی، هست...)",
                    explanationFa = "فعل بودن در زمان حال ۳ شکل دارد: am فقط برای I، شکل is برای مفردها (He, She, It) و شکل are برای جمع‌ها و مخاطب (You, We, They).",
                    examples = listOf(
                        BilingualExample("I am happy.", "من خوشحالم."),
                        BilingualExample("He is a good teacher.", "او یک معلم خوب است."),
                        BilingualExample("My sister and I are happy.", "چون فاعل جمع (ما) است، are می‌آید.")
                    ),
                    tipFa = "هرگز از She are یا I is استفاده نکنید!"
                )
            )
        ),
        LessonModule(
            id = "lesson_tenses",
            number = 4,
            titleFa = "سه زمان اصلی: حال ساده، حال استمراری و گذشته",
            subtitleFa = "قانون s/es سوم شخص، ساختار ing و فعل‌های باقاعده و بی‌قاعده گذشته",
            tagFa = "متوسط",
            estimatedMinutes = 6,
            rules = listOf(
                GrammarRule(
                    titleFa = "۱. حال ساده (Simple Present) — کارهای روزمره",
                    explanationFa = "برای عادت‌ها و کارهای همیشگی (مثل every day / every morning) استفاده می‌شود. فقط برای (He, She, It) به آخر فعل s یا es اضافه می‌کنیم. برای سوالی و منفی کردن آن‌ها از Does / Doesn't استفاده می‌کنیم و s از آخر فعل برداشته می‌شود!",
                    examples = listOf(
                        BilingualExample("Ali goes to school every morning.", "علی مفرد است پس go تبدیل به goes شد."),
                        BilingualExample("Does she like pizza?", "در سوالی با Does، فعل like بدون s می‌آید."),
                        BilingualExample("They don't drink coffee at night.", "برای They منفی با do not (don't) می‌سازیم.")
                    )
                ),
                GrammarRule(
                    titleFa = "۲. حال استمراری (Present Continuous) — همین الان",
                    explanationFa = "برای کاری که دقیقاً همین الان در حال انجام شدن است (نشانه‌هایی مثل now, right now, Look!). فرمول: فاعل + am/is/are + فعل + ing.",
                    examples = listOf(
                        BilingualExample("Look! The children are playing football.", "children جمع است پس are playing می‌آید."),
                        BilingualExample("I am reading an English book right now.", "من الان در حال خواندن کتاب هستم."),
                        BilingualExample("I am learning English now.", "من الان در حال یادگیری زبان انگلیسی هستم.")
                    )
                ),
                GrammarRule(
                    titleFa = "۳. گذشته ساده (Simple Past) — کار تمام شده",
                    explanationFa = "برای زمانی مثل yesterday یا last week. افعال باقاعده آخرشان ed می‌گیرند و افعال بی‌قاعده تغییر شکل می‌دهند. در سوالی و منفی با Did / Didn't فعل حتماً به شکل ساده برمی‌گردد.",
                    examples = listOf(
                        BilingualExample("Yesterday, we watched a movie.", "watch باقاعده است ← watched"),
                        BilingualExample("go → went / buy → bought", "افعال بی‌قاعده پرکاربرد"),
                        BilingualExample("Did you go to work yesterday?", "درست: Did you go (غلط: Did you went)")
                    ),
                    tipFa = "قانون طلایی: هر وقت Does یا Did در جمله آمد، فعل اصلی دوباره ساده می‌شود!"
                )
            )
        ),
        LessonModule(
            id = "lesson_prepositions_can",
            number = 5,
            titleFa = "حروف اضافه (in, on, at) و فعل کمکی (Can)",
            subtitleFa = "کاربرد دقیق حروف اضافه زمان و مکان و بیان توانایی با can",
            tagFa = "متوسط",
            estimatedMinutes = 3,
            rules = listOf(
                GrammarRule(
                    titleFa = "حروف اضافه پرکاربرد زمان و مکان",
                    explanationFa = "در انگلیسی برای ساعت دقیق از at، برای روزهای هفته و تاریخ از on، و برای ماه، فصل و سال از in استفاده می‌کنیم.",
                    examples = listOf(
                        BilingualExample("at 7 o'clock / at home", "ساعت دقیق و مکان مشخص"),
                        BilingualExample("on Friday / on the table", "روزهای هفته و روی سطح"),
                        BilingualExample("in May / in the room", "ماه، فصل و داخل فضا")
                    )
                ),
                GrammarRule(
                    titleFa = "بیان توانایی با Can و Cannot (Can't)",
                    explanationFa = "برای گفتن اینکه کسی یا چیزی کاری را می‌تواند یا نمی‌تواند انجام دهد از can / cannot استفاده می‌کنیم و فعل بعدی همیشه ساده است (بدون s یا to).",
                    examples = listOf(
                        BilingualExample("A bird can fly, but a fish cannot.", "پرنده می‌تواند پرواز کند اما ماهی نمی‌تواند."),
                        BilingualExample("I can speak a little English.", "من می‌توانم کمی انگلیسی صحبت کنم.")
                    )
                )
            )
        )
    )

    val questions: List<QuizQuestion> = listOf(
        // Section A: Multiple Choice (1 - 10)
        QuizQuestion(
            id = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "الفبا و حروف صدادار",
            promptFa = "کدام گزینه فقط شامل حروف صدادار (Vowels) انگلیسی است؟",
            options = listOf("A, B, C, D, E", "A, E, I, O, U", "E, I, O, Y, Z", "A, E, H, O, U"),
            correctOptionIndex = 1,
            modelAnswer = "A, E, I, O, U",
            explanationFa = "در زبان انگلیسی فقط ۵ حرف صدادار اصلی وجود دارد: A, E, I, O, U."
        ),
        QuizQuestion(
            id = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "قوانین خواندن (Phonics)",
            promptFa = "در کلمه Chair (صندلی)، ترکیب ch چه صدایی می‌دهد؟",
            promptEn = "Chair",
            options = listOf("ش", "ک", "چ", "س"),
            correctOptionIndex = 2,
            modelAnswer = "چ",
            explanationFa = "ترکیب دو حرف c و h در اکثر کلمات انگلیسی مثل Chair صدای «چ» می‌دهد."
        ),
        QuizQuestion(
            id = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "حروف تعریف (a / an)",
            promptFa = "گزینه درست را برای کامل کردن جمله انتخاب کنید:",
            promptEn = "I have ______ apple and ______ book.",
            options = listOf("a / a", "an / an", "an / a", "a / an"),
            correctOptionIndex = 2,
            modelAnswer = "an / a",
            explanationFa = "کلمه apple با حرف صدادار شروع شده پس an می‌گیرد، اما book با حرف بی‌صدا شروع شده پس a می‌گیرد."
        ),
        QuizQuestion(
            id = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "فعل بودن (To Be)",
            promptFa = "کدام فعل بودن برای فاعل جمله درست است؟",
            promptEn = "My sister and I ______ very happy today.",
            options = listOf("am", "is", "are", "do"),
            correctOptionIndex = 2,
            modelAnswer = "are",
            explanationFa = "عبارت My sister and I یعنی «ما» (We). بنابراین باید از فعل جمع یعنی are استفاده کنیم."
        ),
        QuizQuestion(
            id = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "جمع بستن اسم‌ها",
            promptFa = "شکل جمع کلمه Box (جعبه) کدام است؟",
            promptEn = "Box → ?",
            options = listOf("Boxs", "Boxes", "Boxies", "Boxen"),
            correctOptionIndex = 1,
            modelAnswer = "Boxes",
            explanationFa = "اسم‌هایی که به x ختم می‌شوند هنگام جمع بستن به جای s ساده، پسوند es می‌گیرند."
        ),
        QuizQuestion(
            id = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "زمان حال ساده",
            promptFa = "شکل صحیح فعل را برای عادت روزانه علی انتخاب کنید:",
            promptEn = "Ali ______ to school every morning.",
            options = listOf("go", "goes", "going", "went"),
            correctOptionIndex = 1,
            modelAnswer = "goes",
            explanationFa = "کلمه every morning نشانه حال ساده است و علی سوم شخص مفرد (He) است، پس go به es ختم می‌شود (goes)."
        ),
        QuizQuestion(
            id = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "سوالی کردن حال ساده",
            promptFa = "برای سوالی کردن جمله با ضمیر she چه کلمه‌ای در اول جمله می‌آید؟",
            promptEn = "______ she like pizza?",
            options = listOf("Do", "Is", "Does", "Are"),
            correctOptionIndex = 2,
            modelAnswer = "Does",
            explanationFa = "برای سوالی کردن افعال اصلی در زمان حال ساده برای He, She, It از Does استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "زمان حال استمراری",
            promptFa = "با توجه به کلمه Look و now گزینه صحیح را انتخاب کنید:",
            promptEn = "Look! The children ______ football in the park now.",
            options = listOf("play", "played", "is playing", "are playing"),
            correctOptionIndex = 3,
            modelAnswer = "are playing",
            explanationFa = "کلمه now نشانه حال استمراری است و children جمع است (کودکان)، پس از are playing استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "زمان گذشته ساده",
            promptFa = "با توجه به قید زمان Yesterday گزینه درست را انتخاب کنید:",
            promptEn = "Yesterday, we ______ a very good movie.",
            options = listOf("watch", "watched", "watching", "watches"),
            correctOptionIndex = 1,
            modelAnswer = "watched",
            explanationFa = "کلمه Yesterday نشانه گذشته ساده است و فعل watch باقاعده است، بنابراین ed می‌گیرد."
        ),
        QuizQuestion(
            id = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            topicFa = "حروف اضافه (in / on / at)",
            promptFa = "قبل از روزهای هفته از کدام حرف اضافه استفاده می‌کنیم؟",
            promptEn = "My birthday is ______ Friday.",
            options = listOf("in", "on", "at", "to"),
            correctOptionIndex = 1,
            modelAnswer = "on",
            explanationFa = "همیشه قبل از نام روزهای هفته (مثل Friday) حرف اضافه on به کار می‌رود."
        ),

        // Section B: Fill in the Blank (11 - 18)
        QuizQuestion(
            id = 11,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "قوانین خواندن الفبا",
            promptFa = "حرف C قبل از حروف e, i, y معمولاً صدای ________ می‌دهد (مثل کلمه City).",
            fillHintFa = "یک حرف فارسی بنویسید (مثلاً س یا ک)",
            acceptedFillAnswers = listOf("س", "s"),
            modelAnswer = "س",
            explanationFa = "حرف C قبل از حروف e, i, y صدای نرم «س» می‌دهد (مانند City: سیتی)."
        ),
        QuizQuestion(
            id = 12,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "فعل بودن (To Be)",
            promptFa = "شکل درست فعل (be) را در جای خالی بنویسید:",
            promptEn = "He ______ (be) a good teacher.",
            fillHintFa = "am / is / are",
            acceptedFillAnswers = listOf("is"),
            modelAnswer = "is",
            explanationFa = "برای ضمیر سوم شخص مفرد مذکر (He) همیشه از فعل is استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = 13,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "ضمایر فاعلی",
            promptFa = "ضمیر فاعلی مناسب را به جای سارا بنویسید:",
            promptEn = "Sara is my friend. ______ is from Iran.",
            fillHintFa = "ضمیر انگلیسی (He / She / It)",
            acceptedFillAnswers = listOf("she"),
            modelAnswer = "She",
            explanationFa = "چون سارا یک فرد مونث است، ضمیر فاعلی مناسب برای او She می‌باشد."
        ),
        QuizQuestion(
            id = 14,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "حروف تعریف",
            promptFa = "از حرف تعریف مناسب (a یا an) استفاده کنید:",
            promptEn = "She wants to eat ______ orange.",
            fillHintFa = "a یا an",
            acceptedFillAnswers = listOf("an"),
            modelAnswer = "an",
            explanationFa = "کلمه orange با حرف صدادار o شروع می‌شود، بنابراین قبل از آن an می‌آید."
        ),
        QuizQuestion(
            id = 15,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "منفی کردن حال ساده",
            promptFa = "جمله را در زمان حال ساده منفی کنید (not / drink):",
            promptEn = "They ______ coffee at night.",
            fillHintFa = "مثلاً don't drink یا do not drink",
            acceptedFillAnswers = listOf("don't drink", "do not drink", "dont drink"),
            modelAnswer = "don't drink (یا do not drink)",
            explanationFa = "برای منفی کردن حال ساده با ضمیر جمع They از don't یا do not قبل از فعل ساده استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = 16,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "زمان حال استمراری",
            promptFa = "شکل درست فعل (read) را برای زمان حال استمراری بنویسید:",
            promptEn = "I am ______ (read) an English book right now.",
            fillHintFa = "فعل + ing",
            acceptedFillAnswers = listOf("reading"),
            modelAnswer = "reading",
            explanationFa = "بعد از am در زمان حال استمراری، فعل با پسوند ing یعنی reading می‌آید."
        ),
        QuizQuestion(
            id = 17,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "گذشته بی‌قاعده",
            promptFa = "گذشته فعل بی‌قاعده (go) را در جای خالی بنویسید:",
            promptEn = "Last week, I ______ (go) to Tehran.",
            fillHintFa = "گذشته go",
            acceptedFillAnswers = listOf("went"),
            modelAnswer = "went",
            explanationFa = "فعل go بی‌قاعده است و شکل گذشته آن به جای goed برابر با went می‌شود."
        ),
        QuizQuestion(
            id = 18,
            type = QuestionType.FILL_IN_BLANK,
            topicFa = "فعل کمکی توانستن",
            promptFa = "فعل کمکی مناسب برای «توانستن» را در جای خالی بنویسید:",
            promptEn = "A bird ______ fly, but a fish cannot.",
            fillHintFa = "توانستن به انگلیسی",
            acceptedFillAnswers = listOf("can"),
            modelAnswer = "can",
            explanationFa = "برای بیان توانایی انجام کار از فعل کمکی can (می‌تواند) استفاده می‌شود."
        ),

        // Section C: True / False (19 - 24)
        QuizQuestion(
            id = 19,
            type = QuestionType.TRUE_FALSE,
            topicFa = "تعداد حروف صدادار",
            promptFa = "در الفبای انگلیسی ۲۶ حرف وجود دارد که ۶ تای آن‌ها حروف صدادار هستند.",
            correctTrueFalse = false,
            modelAnswer = "غلط (False)",
            explanationFa = "غلط است! الفبای انگلیسی ۲۶ حرف دارد اما ۵ حرف آن صدادار اصلی هستند (A, E, I, O, U) و ۲۱ حرف بی‌صدا هستند."
        ),
        QuizQuestion(
            id = 20,
            type = QuestionType.TRUE_FALSE,
            topicFa = "تطابق فاعل و فعل",
            promptFa = "جمله انگلیسی زیر از نظر گرامری کاملاً صحیح است:",
            promptEn = "She are a doctor.",
            correctTrueFalse = false,
            modelAnswer = "غلط (False)",
            explanationFa = "غلط است! ضمیر مفرد She به جای are باید با فعل is بیاید: She is a doctor."
        ),
        QuizQuestion(
            id = 21,
            type = QuestionType.TRUE_FALSE,
            topicFa = "قوانین تلفظ ترکیب ph",
            promptFa = "ترکیب حروف ph در کلماتی مثل Phone صدای «ف» می‌دهد.",
            promptEn = "Phone",
            correctTrueFalse = true,
            modelAnswer = "صحیح (True)",
            explanationFa = "صحیح است! ترکیب p و h در زبان انگلیسی صدای «ف» می‌دهد (Phone = فُون)."
        ),
        QuizQuestion(
            id = 22,
            type = QuestionType.TRUE_FALSE,
            topicFa = "سوالی کردن گذشته ساده",
            promptFa = "جمله سوالی زیر در زمان گذشته صحیح نوشته شده است:",
            promptEn = "Did you went to work yesterday?",
            correctTrueFalse = false,
            modelAnswer = "غلط (False)",
            explanationFa = "غلط است! وقتی Did در جمله سوالی گذشته می‌آید، فعل باید به شکل ساده برگردد: Did you go to work yesterday?"
        ),
        QuizQuestion(
            id = 23,
            type = QuestionType.TRUE_FALSE,
            topicFa = "کاربرد حال استمراری",
            promptFa = "برای بیان کارهایی که همین الان در حال انجام شدن هستند، از زمان حال استمراری (am/is/are + ing) استفاده می‌کنیم.",
            correctTrueFalse = true,
            modelAnswer = "صحیح (True)",
            explanationFa = "صحیح است! کارهای در حال انجام در لحظه حال با ساختار am/is/are + V-ing بیان می‌شوند."
        ),
        QuizQuestion(
            id = 24,
            type = QuestionType.TRUE_FALSE,
            topicFa = "جمع‌های بی‌قاعده",
            promptFa = "جمع بستن کلمه child در جمله زیر صحیح است:",
            promptEn = "There are three childs in the room.",
            correctTrueFalse = false,
            modelAnswer = "غلط (False)",
            explanationFa = "غلط است! کلمه child بی‌قاعده است و شکل جمع آن children می‌باشد (نه childs)."
        ),

        // Section D: Descriptive (25 - 30)
        QuizQuestion(
            id = 25,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "قانون e ساکت (Silent e)",
            promptFa = "تفاوت صدای حرف e در پایان کلمه (Silent e) را در دو کلمه cap و cape به زبان ساده توضیح دهید.",
            promptEn = "cap  vs.  cape",
            modelAnswer = "در کلمه cap حرف a کوتاه و مثل «اَ» (کَپ) خوانده می‌شود؛ اما در cape به خاطر e ساکتِ آخر، حرف a کشیده و مثل اسمش در الفبا «اِی» (کِیپ) تلفظ می‌شود.",
            descriptiveRequiredGroups = listOf(
                listOf("کشیده", "اِی", "ای", "کپ", "کیپ", "کوتاه", "تلفظ", "صدا", "اسمش", "خونده", "خوانده")
            ),
            explanationFa = "e ساکت در انتهای کلمه خوانده نمی‌شود اما صدای حرف صدادار قبلی (a) را از کوتاه (اَ) به کشیده (اِی) تغییر می‌دهد."
        ),
        QuizQuestion(
            id = 26,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "قانون s و es در حال ساده",
            promptFa = "قانون اضافه کردن s و es در زمان حال ساده را بنویسید (برای چه ضمایری می‌آید و در حالت سوالی/منفی چه می‌شود؟).",
            modelAnswer = "فقط برای سوم شخص مفرد (He, She, It) به آخر فعل s یا es اضافه می‌کنیم. در حالت سوالی و منفی با Does و Doesn't، حرف s/es از آخر فعل حذف می‌شود.",
            descriptiveRequiredGroups = listOf(
                listOf("he", "she", "it", "سوم شخص", "مفرد"),
                listOf("حذف", "برمی", "برداشته", "ساده", "does", "doesn")
            ),
            explanationFa = "s و es فقط مخصوص He/She/It در جملات خبری حال ساده است و به محض آمدن Does/Doesn't حذف می‌شود."
        ),
        QuizQuestion(
            id = 27,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "سوالی و منفی حال ساده",
            promptFa = "جمله زیر را یک بار به سوالی و یک بار به منفی تبدیل کنید:",
            promptEn = "He plays tennis every day.",
            modelAnswer = "سوالی: Does he play tennis every day?\nمنفی: He does not (doesn't) play tennis every day.",
            descriptiveRequiredGroups = listOf(
                listOf("does he play"),
                listOf("doesn't play", "does not play", "doesnt play")
            ),
            explanationFa = "چون فاعل He است با Does سوالی و با doesn't منفی می‌کنیم و s انتهای play را برمی‌داریم."
        ),
        QuizQuestion(
            id = 28,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "تبدیل به گذشته ساده",
            promptFa = "جمله زیر را به زمان گذشته ساده تبدیل کنید:",
            promptEn = "I buy a new car.",
            modelAnswer = "I bought a new car.",
            descriptiveRequiredGroups = listOf(
                listOf("i bought a new car", "bought")
            ),
            explanationFa = "فعل buy بی‌قاعده است و شکل گذشته آن bought می‌باشد."
        ),
        QuizQuestion(
            id = 29,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "معرفی خود به انگلیسی",
            promptFa = "خودتان را در ۲ یا ۳ جمله خیلی ساده به انگلیسی معرفی کنید (اسم، شغل یا دانش‌آموز بودن، و یک چیزی که دوست دارید).",
            modelAnswer = "My name is Ali. I am a student. I like football.",
            isOpenEndedSelfCheck = true,
            explanationFa = "برای معرفی ساده می‌توانید از ساختارهای My name is... / I am... / I like... استفاده کنید."
        ),
        QuizQuestion(
            id = 30,
            type = QuestionType.DESCRIPTIVE,
            topicFa = "ترجمه فارسی به انگلیسی",
            promptFa = "جمله زیر را از فارسی به انگلیسی ترجمه کنید (لغت یادگیری: learn):",
            promptEn = "«من الان در حال یادگیری زبان انگلیسی هستم.»",
            modelAnswer = "I am learning English now.",
            descriptiveRequiredGroups = listOf(
                listOf("i am learning", "i'm learning", "im learning"),
                listOf("english")
            ),
            explanationFa = "چون کار همین الان در حال انجام است، از حال استمراری (am + learning) استفاده می‌کنیم."
        )
    )

    fun questionsForType(type: QuestionType?): List<QuizQuestion> {
        return if (type == null) questions else questions.filter { it.type == type }
    }
}
