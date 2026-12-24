package io.github.chknkv.finik.demo

import io.github.chknkv.finik.demo.session.AppTheme

/** Stable identities are independent of display order and the English copy. */
internal enum class Category(val title: String) {
    ESSENTIALS("Essentials"),
    TOKENS("Tokens"),
    FOUNDATION("Foundation"),
    BARS("Bars"),
    BUTTONS("Buttons"),
    CARDS("Cards"),
    CELLS("Cells"),
    CHARTS("Charts"),
    CHIPS("Chips"),
    CONTROLS("Controls"),
    DATA_DISPLAY("Data Display"),
    INPUTS("Inputs"),
    LOADING("Loading"),
    MENUS("Menus"),
    NAVIGATION("Navigation"),
    OVERLAYS("Overlays"),
    PICKERS("Pickers"),
}

internal enum class Page(
    val id: Int,
    val category: Category?,
    val title: String,
    val description: String,
    val task: Int? = null,
    val needsWork: Boolean = false,
) {
    HOME(0, null, "Finik Catalog", ""),
    TOKENS(1, Category.ESSENTIALS, Category.TOKENS.title, "Explore colors, sizes, and typography."),
    FOUNDATION(2, Category.ESSENTIALS, Category.FOUNDATION.title, "Explore the basic building blocks."),
    COLORS(3, Category.TOKENS, "Colors", "Browse theme colors and the full palette."),
    SIZES(4, Category.TOKENS, "Sizes", "Compare spacing and dimensions."),
    TYPOGRAPHY(5, Category.TOKENS, "Typography", "Preview the available text styles."),
    DIVIDER(6, Category.FOUNDATION, "FinikDivider", "Separate adjacent items.", needsWork = true),
    ICON(7, Category.FOUNDATION, "FinikIcon", "Display an image with an optional background."),
    SURFACE(8, Category.FOUNDATION, "FinikSurface", "Group content on a styled background.", needsWork = true),
    CELL(9, Category.CELLS, "FinikCell", "Show a single list item.", needsWork = true),
    CELL_GROUP(10, Category.CELLS, "FinikCellGroup", "Group related rows with dividers."),
    SEGMENTS(11, Category.CONTROLS, "FinikSegmentedControl", "Choose one option from a set."),
    LABEL(12, Category.DATA_DISPLAY, "FinikLabel", "Show a status, count, or dot."),
    BUBBLE(13, Category.OVERLAYS, "FinikInfoBubble", "Show a hint next to a control."),

    SNACKBAR(117, Category.OVERLAYS, "FinikSnackbar", "Show messages and queue them with FinikSnackbarHost."),

    PROGRESS_BAR(Category.BARS, "FinikProgressBar", "Show progress along a track.", task = 32),
    SEGMENTED_BAR(Category.BARS, "FinikSegmentedBar", "Divide a bar into segments.", task = 33),

    ACTION_BUTTON(Category.BUTTONS, "FinikActionButton", "Trigger an action with an icon and text.", task = 12),
    BUTTON(Category.BUTTONS, "FinikButton", "Perform a primary action.", task = 10),
    BUTTON_GROUP(Category.BUTTONS, "FinikButtonGroup", "Group related buttons.", task = 13),
    FLOATING_ACTION_BUTTON(Category.BUTTONS, "FinikFloatingActionButton", "Keep a primary action in reach.", task = 49),
    ICON_BUTTON(Category.BUTTONS, "FinikIconButton", "Perform an action with an icon.", task = 11),
    LINK_BUTTON(Category.BUTTONS, "FinikLinkButton", "Open a link or destination.", task = 51),
    TOGGLE_BUTTON(Category.BUTTONS, "FinikToggleButton", "Turn an option on or off.", task = 50),

    ACTION_CARD(Category.CARDS, "FinikActionCard", "Pair a message with an action.", task = 60),
    CHECKBOX_CARD(Category.CARDS, "FinikCheckboxCard", "Select a card with a checkbox.", task = 64),
    EXPANDABLE_CARD(Category.CARDS, "FinikExpandableCard", "Reveal or hide extra details.", task = 63),
    FAILED_CARD(Category.CARDS, "FinikFailedCard", "Show an error and a recovery action.", task = 24),
    IMAGE_CARD(Category.CARDS, "FinikImageCard", "Pair an image with supporting text.", task = 62),
    MESSAGE_CARD(Category.CARDS, "FinikMessageCard", "Present a message in a card.", task = 16),
    PROGRESS_CARD(Category.CARDS, "FinikProgressCard", "Show progress toward a goal.", task = 61),
    RADIO_CARD(Category.CARDS, "FinikRadioCard", "Choose one card from a group.", task = 65),
    SELECTABLE_CARD(Category.CARDS, "FinikSelectableCard", "Select a card by tapping it.", task = 19),
    SWITCH_CARD(Category.CARDS, "FinikSwitchCard", "Toggle a setting inside a card.", task = 66),

    ACTIVITY_HEATMAP(Category.CHARTS, "FinikActivityHeatmap", "Show activity over time in a grid.", task = 22),
    BAR_CHART(Category.CHARTS, "FinikBarChart", "Compare values with horizontal bars.", task = 75),
    COLUMN_CHART(Category.CHARTS, "FinikColumnChart", "Compare values with vertical columns.", task = 73),
    COMBO_CHART(Category.CHARTS, "FinikComboChart", "Combine columns and a line in one chart.", task = 76),
    LINE_CHART(Category.CHARTS, "FinikLineChart", "Follow a trend over time.", task = 74),

    CHIP(Category.CHIPS, "FinikChip", "Display a compact tag.", task = 31),
    CHOICE_CHIP(Category.CHIPS, "FinikChoiceChip", "Choose an option from a set of chips.", task = 43),
    FILTER_CHIP(Category.CHIPS, "FinikFilterChip", "Apply or remove a filter.", task = 44),

    CHECKBOX(Category.CONTROLS, "FinikCheckbox", "Select one or more options.", task = 37),
    RADIO_BUTTON(Category.CONTROLS, "FinikRadioButton", "Choose one option from a list.", task = 39),
    RANGE_SLIDER(Category.CONTROLS, "FinikRangeSlider", "Set the lower and upper limits.", task = 41),
    RATING_BAR(Category.CONTROLS, "FinikRatingBar", "Choose a rating on a scale.", task = 47),
    SLIDER(Category.CONTROLS, "FinikSlider", "Adjust a value along a scale.", task = 40),
    STEPPER(Category.CONTROLS, "FinikStepper", "Increase or decrease a value.", task = 42),
    SWITCH(Category.CONTROLS, "FinikSwitch", "Turn a setting on or off.", task = 38),

    COPYABLE_FIELD(Category.DATA_DISPLAY, "FinikCopyableField", "Copy a value to the clipboard.", task = 57),

    OTP_FIELD(Category.INPUTS, "FinikOtpField", "Enter a one-time code.", task = 54),
    PASSCODE(Category.INPUTS, "FinikPasscode", "Enter a numeric passcode.", task = 72),
    PASSWORD_FIELD(Category.INPUTS, "FinikPasswordField", "Enter a hidden password.", task = 56),
    SEARCH_FIELD(Category.INPUTS, "FinikSearchField", "Enter a search query.", task = 53),
    TEXT_AREA(Category.INPUTS, "FinikTextArea", "Write multiple lines of text.", task = 55),
    TEXT_FIELD(Category.INPUTS, "FinikTextField", "Enter a single line of text.", task = 52),

    LOADER(134, Category.LOADING, "FinikLoader", "Indicate ongoing work."),
    PULL_TO_REFRESH(Category.LOADING, "FinikPullToRefresh", "Pull down to refresh content.", task = 68),
    SHIMMER(Category.LOADING, "FinikShimmer", "Preview content while it loads.", task = 67),

    DROPDOWN_MENU(Category.MENUS, "FinikDropdownMenu", "Show actions next to a trigger.", task = 20),

    APP_BAR(Category.NAVIGATION, "FinikAppBar", "Show a screen title and actions.", task = 23),
    NAVIGATION_BAR(Category.NAVIGATION, "FinikNavigationBar", "Switch between main destinations.", task = 70),
    PAGE_INDICATOR(Category.NAVIGATION, "FinikPageIndicator", "Mark the current page in a sequence.", task = 14),
    TAB_BAR(Category.NAVIGATION, "FinikTabBar", "Switch between related views.", task = 71),

    ALERT_DIALOG(Category.OVERLAYS, "FinikAlertDialog", "Ask for a decision in a dialog.", task = 21),
    BOTTOM_SHEET(Category.OVERLAYS, "FinikBottomSheet", "Present content from the bottom edge.", task = 69),

    COLOR_PICKER(Category.PICKERS, "FinikColorPicker", "Pick a color.", task = 45),
    DATE_PICKER(Category.PICKERS, "FinikDatePicker", "Choose a calendar date.", task = 58),
    TIME_PICKER(Category.PICKERS, "FinikTimePicker", "Choose a time of day.", task = 59),
    WHEEL_PICKER(Category.PICKERS, "FinikWheelPicker", "Scroll a wheel to select a value.", task = 46),
    ;

    // Keep the original routes stable. Planned routes have their own ID range.
    constructor(category: Category, title: String, description: String, task: Int) :
        this(100 + task, category, title, description, task)

    val parent: Page?
        get() = when (category) {
            null -> null
            Category.TOKENS -> TOKENS
            Category.FOUNDATION -> FOUNDATION
            else -> HOME
        }
}

internal val homeGroups = Page.entries.filter { it.parent == Page.HOME }
    .groupBy { requireNotNull(it.category) }
    .entries.sortedBy { if (it.key == Category.ESSENTIALS) "" else it.key.title }
    .map { (category, pages) ->
        category to if (category == Category.ESSENTIALS) pages else pages.sortedBy { it.title }
    }

internal val appearanceOptions = listOf(
    AppTheme.SYSTEM to "System",
    AppTheme.LIGHT to "Light",
    AppTheme.DARK to "Dark",
)

// Future locales: supported saved code, then supported system language, then English.
// An explicit choice would persist the code and update the observable session together.
internal object CatalogText {
    const val todo = "TODO"
    const val needWork = "Need work"
    const val changeButtons = "Change Buttons"
    const val themeTokens = "Theme tokens"
    const val palette = "Palette"
    fun pendingTask(number: Int) = "$todo: FINIK-$number"
    const val appearance = "Appearance"
    const val back = "Go back"
    const val default = "Default"
    const val variants = "Variants"
    const val overrides = "Style overrides"
    const val loading = "Loading"
    const val loadingArticles = "Loading articles"
    const val loadingDetails = "Preparing your library\nPlease wait"
    const val specimen = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor " +
        "incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation " +
        "ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit " +
        "in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat " +
        "non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. Sed ut perspiciatis " +
        "unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, " +
        "eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo."
    fun size(value: String) = "$value dp"
    fun weight(value: Int) = "Weight $value"
    fun lineHeight(value: String) = "Line height $value"

    const val library = "Library"
    const val familyPlan = "Family plan"
    const val bookmarks = "Bookmarks"
    const val topics = "Design systems, Typography, Accessibility"
    const val count = "3 saved articles"
    const val new = "New"
    const val saved = "Saved articles"
    const val offline = "Available offline"
    const val online = "Online only"
    const val notifications = "Notifications"
    const val on = "On"
    const val off = "Off"
    const val version = "Version"
    const val versionNumber = "1.0"
    const val capacity = "2 GB"
    const val counter = "12"
    const val storage = "Storage"
    const val backups = "Backups"
    fun cellCount(count: Int) = if (count == 1) "1 cell" else "$count cells"
    const val events = "3 cells · Tap to save"
    const val previews = "5 cells · Tap to expand"
    const val savedEvent = "Saved"
    const val readingClub = "Morning Reading Club"
    const val readingClubDetails = "Saturday, May 10\n10:00 – 11:30 AM\nCentral Library\nReading room 3\nBring a favorite book."
    const val designNight = "Design Review Night"
    const val designNightDetails = "Thursday, May 15\n6:00 – 8:00 PM\nRiverside Studio\nNorth entrance\nBring a sketch to share."
    const val bookSwap = "Weekend Book Swap"
    const val bookSwapDetails = "Sunday, May 18\n2:00 – 4:00 PM\nMarket Square\nWest pavilion\nTrade up to five books."
    const val waitlist = "Waitlist"
    const val spotsLeft = "2 left"
    const val syncTitle = "Keep your reading position in sync across all your phones and tablets"
    const val syncPreview = "Pick up on another device at the exact paragraph where you stopped reading."
    const val highlightsTitle = "Find the passages you highlighted in books you finished last year"
    const val highlightsPreview = "Filter your notes by book, author, or date to find a quote you remember."
    const val remindersTitle = "Choose when to receive a reminder about your next reading session"
    const val remindersPreview = "Set a different reminder for weekends and skip days when you are away."
    const val downloadsTitle = "Choose which articles to download before your next trip without Wi-Fi"
    const val downloadsPreview = "Keep text and images together so each story is ready to read on the plane."
    const val restoreTitle = "Restore your bookmarks and notes from a previous library backup"
    const val restorePreview = "Compare the latest backup with your current library before restoring your notes."
    const val unfinished = "Continue reading the article you started on another device"
    const val readingTime = "12 min left"
    const val history = "History"
    const val historyDescription = "Find articles you opened in the last 30 days, even if you didn’t save them."
    const val automaticDownloads = "Automatically download new articles over Wi-Fi"
    const val downloadDescription = "Keep the latest stories from your favorite authors on this device " +
        "without using mobile data."
    const val offlineReading = "Reading offline"
    const val offlineDescription = "Save an article before you leave home to read it on the train or on a flight. " +
        "Open Saved articles and wait for the download to finish. The text and images will be available " +
        "even in airplane mode. You can highlight a passage, add a note, or bookmark your place. " +
        "When you’re back online, your notes and reading position will sync across your devices. " +
        "To free up space, remove the download and keep the article in your library. " +
        "You can download it again at any time."
    const val restDay = "Rest day"
    const val goal = "Weekly goal"
    fun workouts(count: Int, goal: Int) = "$count of $goal workouts"
    const val reset = "Reset week"
    const val log = "Log workout"
    const val readingList = "Reading list"
    const val favorites = "Favorites"
    const val tones = "Tones"
    const val shapes = "Background shapes"
    const val battery = "Battery full"
    const val heart = "Heart"
    const val language = "Language"
    const val english = "English"
    const val russian = "Russian"
    const val quarter = "Quarter"
    fun quarterNumber(number: Int) = "Q$number"
    const val readingGoal = "Daily reading goal"
    fun minutes(value: Int) = "$value min"
    const val allActivity = "All activity in my reading groups"
    const val replies = "Replies to my comments and reviews"
    const val mentions = "Mentions of me in discussions"
    const val period = "Period"
    const val day = "Day"
    const val week = "Week"
    const val month = "Month"
    const val export = "Export"
    const val unavailable = "Export unavailable"
    const val selectFile = "Select at least one file to export."
    const val closeHint = "Close hint"
    const val preferredSide = "Preferred side"
    const val hint = "Hint"
    const val tapToClose = "Tap to close"
    const val custom = "Custom style"
    const val customHint = "The theme sets the shape. This hint overrides its padding."
    const val shortMessage = "Text only · 4 s"
    const val longMessage = "Multiline with Undo · 10 s"
    const val fullMessage = "Icon, subtitle and actions · 10 s"
    const val queueMessages = "Queue 3 messages"
    const val customMessage = "Custom style · 4 s"
    const val removed = "Bookmark removed"
    const val removedDetails = "This article is no longer in your reading list."
    const val removedLong = "The article you saved for your next trip was removed from your reading list."
    const val undo = "Undo"
    const val closeMessage = "Close notification"
    const val restored = "Bookmark restored"
    const val closed = "Notification closed"
    const val expired = "Notification timed out"
    const val queueStart = "1 of 3 · Bookmark removed"
    const val queueMiddle = "2 of 3 · Reading list updated"
    const val queueEnd = "3 of 3 · Changes synced"
    const val queueHint = "Tap Undo on the first message, then let the second time out."
    const val dot = "Dot only"
    const val label = "Label"
    const val component = "Component"
    const val instance = "Instance"
    fun option(value: Enum<*>) = value.name.lowercase().replaceFirstChar { it.uppercase() }
}
