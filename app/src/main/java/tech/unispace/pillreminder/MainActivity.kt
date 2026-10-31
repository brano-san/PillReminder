package tech.unispace.pillreminder

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.fragment.app.FragmentActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import android.view.WindowManager
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import tech.unispace.pillreminder.data.Settings
import tech.unispace.pillreminder.ui.UpdateSettingsScreen
import tech.unispace.pillreminder.ui.AdherenceState
import tech.unispace.pillreminder.ui.ArchiveScreen
import tech.unispace.pillreminder.ui.BackupScreen
import tech.unispace.pillreminder.ui.ChartSettingsScreen
import tech.unispace.pillreminder.ui.CorrelationScreen
import tech.unispace.pillreminder.ui.DeliverySettingsScreen
import tech.unispace.pillreminder.ui.EditLibraryScreen
import tech.unispace.pillreminder.ui.EditMedScreen
import tech.unispace.pillreminder.ui.EditNoteScreen
import tech.unispace.pillreminder.ui.EditTrackerScreen
import tech.unispace.pillreminder.ui.EditVisitScreen
import tech.unispace.pillreminder.ui.HomeScreen
import tech.unispace.pillreminder.ui.Lang
import tech.unispace.pillreminder.ui.LibraryScreen
import tech.unispace.pillreminder.ui.MainViewModel
import tech.unispace.pillreminder.ui.NoteViewScreen
import tech.unispace.pillreminder.ui.OnboardingScreen
import tech.unispace.pillreminder.ui.PrivacySettingsScreen
import tech.unispace.pillreminder.ui.RecordsScreen
import tech.unispace.pillreminder.ui.RepeatSettingsScreen
import tech.unispace.pillreminder.ui.ReportScreen
import tech.unispace.pillreminder.ui.SettingsMenuScreen
import tech.unispace.pillreminder.ui.SoundSettingsScreen
import tech.unispace.pillreminder.ui.StatsScreen
import tech.unispace.pillreminder.ui.StockSettingsScreen
import tech.unispace.pillreminder.ui.TipsScreen
import tech.unispace.pillreminder.ui.TrackerDetailScreen
import tech.unispace.pillreminder.ui.TrackersScreen
import tech.unispace.pillreminder.ui.VisitReminderSettingsScreen
import tech.unispace.pillreminder.ui.WidgetSettingsScreen
import tech.unispace.pillreminder.ui.theme.PillTheme

/**
 * Открыт ли замок. Живёт в памяти процесса: `rememberSaveable` переживал бы и уход в фон,
 * и смерть процесса, то есть замок открывался бы один раз навсегда.
 */
object LockState {
    var unlocked by mutableStateOf(false)
}

class MainActivity : FragmentActivity() {

    companion object {
        /** «Курс закончился» из шторки открывает экран архива, а не просто главный. */
        const val EXTRA_OPEN_ARCHIVE = "open_archive"
        /** «Доступна новая версия» из шторки открывает экран обновлений. */
        const val EXTRA_OPEN_UPDATES = "open_updates"
    }

    /** Запрошенный из уведомления экран; читается один раз при запуске и при новом интенте. */
    private var openScreen by mutableStateOf<String?>(null)

    private fun screenFor(intent: Intent?) = when {
        intent?.getBooleanExtra(EXTRA_OPEN_ARCHIVE, false) == true -> ROUTE_SETUP_ARCHIVE
        intent?.getBooleanExtra(EXTRA_OPEN_UPDATES, false) == true -> ROUTE_SETUP_UPDATES
        else -> null
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        screenFor(intent)?.let { openScreen = it }
    }

    /** Системный запрос отпечатка или кода устройства. */
    private fun askUnlock(onError: (String) -> Unit = {}, onSuccess: () -> Unit) {
        val prompt = BiometricPrompt(
            this,
            ContextCompat.getMainExecutor(this),
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    onSuccess()
                }

                // Без обработки ошибки экран замка молчал: если на устройстве убрали код блокировки,
                // выйти из приложения было нельзя вообще — только очистить данные.
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    onError(errString.toString())
                }
            },
        )
        prompt.authenticate(
            BiometricPrompt.PromptInfo.Builder()
                .setTitle(Lang.s.lockPrompt)
                .setAllowedAuthenticators(
                    BiometricManager.Authenticators.BIOMETRIC_WEAK or BiometricManager.Authenticators.DEVICE_CREDENTIAL,
                )
                .build(),
        )
    }

    override fun onStart() {
        super.onStart()
        // Замок закрывается снова, как только приложение уходило с экрана: иначе достаточно один раз
        // приложить палец, и дальше медкарта открыта любому, кто возьмёт разблокированный телефон.
        if (!Settings(this).appLockEnabled) LockState.unlocked = true
    }

    override fun onStop() {
        super.onStop()
        if (Settings(this).appLockEnabled) LockState.unlocked = false
    }

    override fun onResume() {
        super.onResume()
        // При включённом замке экран не попадает в снимок недавних задач и в скриншоты.
        if (Settings(this).appLockEnabled) {
            window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val settings = Settings(this)
        openScreen = screenFor(intent)
        setContent {
            PillTheme {
                // Заливка на всё окно: иначе при открытой клавиатуре внизу видна полоса фона окна.
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    // Медицинские данные: при включённом замке экран открывается только после проверки.
                    // Состояние замка живёт в памяти процесса, а не в saved state: иначе «уже разблокировано»
                    // переживало бы даже смерть процесса и возврат из недавних задач.
                    if (!settings.appLockEnabled) LockState.unlocked = true
                    var lockError by remember { mutableStateOf<String?>(null) }
                    if (LockState.unlocked) {
                        AppRoot(openScreen = openScreen, onScreenShown = { openScreen = null })
                    } else {
                        LockScreen(
                            error = lockError,
                            onUnlock = { askUnlock(onError = { lockError = it }) { LockState.unlocked = true } },
                        )
                        LaunchedEffect(Unit) { askUnlock(onError = { lockError = it }) { LockState.unlocked = true } }
                    }
                }
            }
        }
    }
}

/** Заглушка вместо содержимого, пока приложение заблокировано. */
@Composable
private fun LockScreen(error: String?, onUnlock: () -> Unit) {
    val s = Lang.s
    Column(
        Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Default.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(16.dp))
        Text(s.lockPrompt, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        if (error != null) {
            Spacer(Modifier.height(12.dp))
            Text(error, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error, textAlign = TextAlign.Center)
            Spacer(Modifier.height(4.dp))
            Text(s.lockErrorHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onUnlock) { Text(if (error != null) s.lockRetry else s.lockUnlock) }
    }
}

private const val ROUTE_ONBOARDING = "onboarding"
private const val ROUTE_HOME = "home"
private const val ROUTE_RECORDS = "records"
private const val ROUTE_TRACKERS = "trackers"
private const val ROUTE_STATS = "stats"
private const val ROUTE_SETUP = "setup"
private const val ROUTE_TIPS = "tips"
private const val ROUTE_EDIT = "edit/{medId}"
private const val ROUTE_NOTE_VIEW = "note/{noteId}"
private const val ROUTE_NOTE_EDIT = "noteEdit/{noteId}"
private const val ROUTE_VISIT_EDIT = "visitEdit/{visitId}"
private const val ROUTE_LIBRARY = "library"
private const val ROUTE_LIB_EDIT = "libEdit/{entryId}"
private const val ROUTE_TRACKER_DETAIL = "tracker/{trackerId}"
private const val ROUTE_TRACKER_EDIT = "trackerEdit/{trackerId}/{type}"
private const val ROUTE_CORRELATIONS = "correlations"
private const val ROUTE_SETUP_REPEATS = "setup/repeats"
private const val ROUTE_SETUP_SOUND = "setup/sound"
private const val ROUTE_SETUP_DELIVERY = "setup/delivery"
private const val ROUTE_SETUP_VISITS = "setup/visits"
private const val ROUTE_SETUP_PRIVACY = "setup/privacy"
private const val ROUTE_SETUP_UPDATES = "setup/updates"
private const val ROUTE_SETUP_STOCK = "setup/stock"
private const val ROUTE_SETUP_CHARTS = "setup/charts"
private const val ROUTE_SETUP_BACKUP = "setup/backup"
private const val ROUTE_SETUP_REPORT = "setup/report"
private const val ROUTE_SETUP_WIDGET = "setup/widget"
private const val ROUTE_SETUP_ARCHIVE = "setup/archive"

@Composable
private fun AppRoot(openScreen: String? = null, onScreenShown: () -> Unit = {}) {
    val vm: MainViewModel = viewModel()
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val route = backStack?.destination?.route
    val showBar = route in setOf(ROUTE_HOME, ROUTE_RECORDS, ROUTE_TRACKERS, ROUTE_STATS, ROUTE_SETUP)
    val s = Lang.s
    val context = LocalContext.current
    val settings = remember { Settings(context) }
    val startRoute = remember { if (settings.tutorialSeen) ROUTE_HOME else ROUTE_ONBOARDING }

    // Разрешение на уведомления спрашиваем после туториала: раньше системный запрос приходил
    // поверх первого слайда, до объяснения, зачем он нужен. Отказ не теряется — главный экран
    // показывает карточку «уведомления не дойдут», а чек-лист доставки ведёт в системные настройки.
    var askNotifications by rememberSaveable { mutableStateOf(false) }
    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { }
    LaunchedEffect(Unit) { if (settings.tutorialSeen) askNotifications = true }

    // Уведомление ведёт на свой экран: «Курс закончился» — в архив, «Доступна версия» — в обновления.
    LaunchedEffect(openScreen) {
        openScreen?.let {
            nav.navigate(it)
            onScreenShown()
        }
    }

    LaunchedEffect(askNotifications) {
        if (askNotifications && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationPermission.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Scaffold(
        bottomBar = {
            if (showBar) {
                // Цвет панели = цвет поверхности: без отдельной серой полосы снизу.
                val systemBarInset = NavigationBarDefaults.windowInsets.asPaddingValues().calculateBottomPadding()
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 0.dp,
                    modifier = Modifier.height(NAV_BAR_HEIGHT + systemBarInset),
                ) {
                    TabItem(nav, route, ROUTE_HOME, Icons.Default.Home, s.tabPills)
                    TabItem(nav, route, ROUTE_RECORDS, Icons.AutoMirrored.Filled.Notes, s.tabNotes)
                    TabItem(nav, route, ROUTE_TRACKERS, Icons.AutoMirrored.Filled.TrendingUp, s.tabTrackers)
                    TabItem(nav, route, ROUTE_STATS, Icons.Default.History, s.tabHistory)
                    TabItem(nav, route, ROUTE_SETUP, Icons.Default.Settings, s.tabSettings)
                }
            }
        },
    ) { padding ->
        val tabPadding = PaddingValues(top = padding.calculateTopPadding(), bottom = padding.calculateBottomPadding())
        NavHost(
            navController = nav,
            startDestination = startRoute,
            modifier = Modifier.fillMaxSize(),
            // Без fade между вкладками: иначе нажатие «проглатывается» на время анимации.
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
            popEnterTransition = { EnterTransition.None },
            popExitTransition = { ExitTransition.None },
        ) {
            composable(ROUTE_ONBOARDING) {
                OnboardingScreen(
                    onFinish = {
                        settings.tutorialSeen = true
                        askNotifications = true
                        if (nav.previousBackStackEntry == null) {
                            nav.navigate(ROUTE_HOME) { popUpTo(ROUTE_ONBOARDING) { inclusive = true } }
                        } else {
                            nav.popBackStack()
                        }
                    },
                )
            }
            composable(ROUTE_HOME) {
                val state by vm.home.collectAsState()
                val savedMedName by vm.savedMedName.collectAsState()
                val sleepToRate by vm.sleepToRate.collectAsState()
                val trackerRows by vm.trackerRows.collectAsState()
                HomeScreen(
                    state = state,
                    trackerRows = trackerRows,
                    contentPadding = tabPadding,
                    onWakeUp = { vm.wakeUp() },
                    onRestartDay = { vm.restartDay() },
                    onTake = { vm.take(it) },
                    onTakeNow = { medId, done -> vm.takeNow(medId, done) },
                    onDeleteIntake = { vm.deleteIntake(it) },
                    onSkip = { vm.skip(it) },
                    onSnooze = { doseId, minutes -> vm.snooze(doseId, minutes) },
                    onEdit = { nav.navigate("edit/" + it) },
                    onAdd = { nav.navigate("edit/0") },
                    onDelete = { vm.delete(it) },
                    onUndo = { vm.undo(it) },
                    onTakeAll = { done -> vm.takeAllDue(done) },
                    onReorder = { vm.saveMedOrder(it) },
                    onOpenSettings = { nav.navigate(ROUTE_SETUP_DELIVERY) },
                    onOpenTracker = { nav.navigate("tracker/" + it) },
                    onOpenTips = { nav.navigate(ROUTE_TIPS) },
                    onOpenTutorial = { nav.navigate(ROUTE_ONBOARDING) },
                    onOpenReport = { nav.navigate(ROUTE_SETUP_REPORT) },
                    onBedtime = { vm.goToBed() },
                    onMeal = { onDone -> vm.recordMeal { at -> onDone(at) } },
                    savedMedName = savedMedName,
                    onSavedShown = { vm.savedMedName.value = null },
                    onDeleteMeal = { vm.deleteMeal(it) },
                    onUndoBedtime = { vm.undoBedtime() },
                    sleepToRate = sleepToRate,
                    onRateSleep = { entry, sleep, wake -> vm.rateSleep(entry, sleep, wake) },
                    onDismissSleepRating = { vm.dismissSleepRating() },
                    onDuplicate = { vm.duplicateMed(it) },
                    onQuickEntry = { vm.addTrackerEntry(it) },
                )
            }
            composable(ROUTE_RECORDS) {
                val notes by vm.notes.collectAsState()
                val visits by vm.visits.collectAsState()
                val library by vm.library.collectAsState()
                RecordsScreen(
                    notes = notes,
                    visits = visits,
                    library = library,
                    onOpenNote = { nav.navigate("note/" + it) },
                    onAddNote = { nav.navigate("noteEdit/0") },
                    onDeleteNote = { id, undoable -> vm.deleteNote(id) { snapshot -> snapshot?.let { n -> undoable { vm.restoreNote(n) } } } },
                    onEditVisit = { nav.navigate("visitEdit/" + it) },
                    onAddVisit = { nav.navigate("visitEdit/0") },
                    onDeleteVisit = { id, undoable -> vm.deleteVisit(id) { snapshot -> snapshot?.let { v -> undoable { vm.restoreVisit(v) } } } },
                    onEditLibrary = { nav.navigate("libEdit/" + it) },
                    onAddLibrary = { nav.navigate("libEdit/0") },
                    onDeleteLibrary = { id, undoable -> vm.deleteLibraryEntry(id) { snapshot -> snapshot?.let { e -> undoable { vm.restoreLibraryEntry(e) } } } },
                    contentPadding = tabPadding,
                )
            }
            composable(ROUTE_TRACKERS) {
                val trackerRows by vm.trackerRows.collectAsState()
                TrackersScreen(
                    rows = trackerRows,
                    onOpen = { nav.navigate("tracker/" + it) },
                    onCreate = { type -> nav.navigate("trackerEdit/0/" + type) },
                    onAddEntry = { vm.addTrackerEntry(it) },
                    onOpenCorrelations = { nav.navigate(ROUTE_CORRELATIONS) },
                    contentPadding = tabPadding,
                )
            }
            composable(ROUTE_STATS) {
                val journal by vm.journal.collectAsState()
                val heatmap by vm.heatmap.collectAsState()
                // Дисциплина пересчитывается при каждом изменении журнала — запрос дешёвый.
                var adherence by remember { mutableStateOf(AdherenceState()) }
                LaunchedEffect(journal) { adherence = vm.adherence() }
                StatsScreen(
                    adherence = adherence,
                    journal = journal,
                    heatmap = heatmap,
                    onSelectDay = { vm.selectedDay.value = it },
                    onMonthShift = { delta -> vm.heatMonthStart.value = vm.heatMonthStart.value.plusMonths(delta) },
                    onUndo = { vm.undo(it) },
                    onTakeAt = { doseId, at -> vm.takeAt(doseId, at) },
                    onSkip = { vm.skip(it) },
                    onDeleteMeal = { vm.deleteMeal(it) },
                    onRestoreMeal = { vm.restoreMeal(it) },
                    contentPadding = tabPadding,
                )
            }
            composable(ROUTE_SETUP) {
                SettingsMenuScreen(
                    contentPadding = tabPadding,
                    onOpenRepeats = { nav.navigate(ROUTE_SETUP_REPEATS) },
                    onOpenSound = { nav.navigate(ROUTE_SETUP_SOUND) },
                    onOpenDelivery = { nav.navigate(ROUTE_SETUP_DELIVERY) },
                    onOpenVisits = { nav.navigate(ROUTE_SETUP_VISITS) },
                    onOpenPrivacy = { nav.navigate(ROUTE_SETUP_PRIVACY) },
                    onOpenStock = { nav.navigate(ROUTE_SETUP_STOCK) },
                    onOpenCharts = { nav.navigate(ROUTE_SETUP_CHARTS) },
                    onOpenBackup = { nav.navigate(ROUTE_SETUP_BACKUP) },
                    onOpenReport = { nav.navigate(ROUTE_SETUP_REPORT) },
                    onOpenTutorial = { nav.navigate(ROUTE_ONBOARDING) },
                    onOpenWidget = { nav.navigate(ROUTE_SETUP_WIDGET) },
                    onOpenTips = { nav.navigate(ROUTE_TIPS) },
                    onOpenArchive = { nav.navigate(ROUTE_SETUP_ARCHIVE) },
                    onOpenUpdates = { nav.navigate(ROUTE_SETUP_UPDATES) },
                )
            }
            composable(ROUTE_SETUP_WIDGET) { WidgetSettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_ARCHIVE) { ArchiveScreen(vm = vm, onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_REPEATS) { RepeatSettingsScreen(onBack = { nav.popBackStack() }, vm = vm) }
            composable(ROUTE_SETUP_SOUND) { SoundSettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_DELIVERY) { DeliverySettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_VISITS) { VisitReminderSettingsScreen(onBack = { nav.popBackStack() }, vm = vm) }
            composable(ROUTE_SETUP_PRIVACY) { PrivacySettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_UPDATES) { UpdateSettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_STOCK) { StockSettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_CHARTS) { ChartSettingsScreen(onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_BACKUP) { BackupScreen(vm = vm, onBack = { nav.popBackStack() }) }
            composable(ROUTE_SETUP_REPORT) { ReportScreen(vm = vm, onBack = { nav.popBackStack() }) }
            composable(ROUTE_CORRELATIONS) { CorrelationScreen(vm = vm, onBack = { nav.popBackStack() }) }
            composable(ROUTE_TIPS) { TipsScreen(onBack = { nav.popBackStack() }) }

            composable(ROUTE_LIBRARY) {
                val library by vm.library.collectAsState()
                LibraryScreen(
                    library = library,
                    onEdit = { nav.navigate("libEdit/" + it) },
                    onAdd = { nav.navigate("libEdit/0") },
                    onDelete = { vm.deleteLibraryEntry(it) },
                    onBack = { nav.popBackStack() },
                )
            }
            composable(ROUTE_EDIT, arguments = listOf(navArgument("medId") { type = NavType.LongType })) { entry ->
                EditMedScreen(
                    vm = vm,
                    medId = entry.arguments?.getLong("medId") ?: 0L,
                    onOpenLibrary = { nav.navigate(ROUTE_LIBRARY) },
                    onOpenLibraryEntry = { nav.navigate("libEdit/" + it) },
                    onDone = { nav.popBackStack() },
                )
            }
            composable(ROUTE_NOTE_VIEW, arguments = listOf(navArgument("noteId") { type = NavType.LongType })) { entry ->
                val id = entry.arguments?.getLong("noteId") ?: 0L
                NoteViewScreen(vm = vm, noteId = id, onEdit = { nav.navigate("noteEdit/" + id) }, onDone = { nav.popBackStack() })
            }
            composable(ROUTE_NOTE_EDIT, arguments = listOf(navArgument("noteId") { type = NavType.LongType })) { entry ->
                EditNoteScreen(vm = vm, noteId = entry.arguments?.getLong("noteId") ?: 0L, onDone = { nav.popBackStack() })
            }
            composable(ROUTE_VISIT_EDIT, arguments = listOf(navArgument("visitId") { type = NavType.LongType })) { entry ->
                EditVisitScreen(
                    vm = vm,
                    visitId = entry.arguments?.getLong("visitId") ?: 0L,
                    onOpenReminderSettings = { nav.navigate(ROUTE_SETUP_VISITS) },
                    onDone = { nav.popBackStack() },
                )
            }
            composable(ROUTE_LIB_EDIT, arguments = listOf(navArgument("entryId") { type = NavType.LongType })) { entry ->
                EditLibraryScreen(vm = vm, entryId = entry.arguments?.getLong("entryId") ?: 0L, onDone = { nav.popBackStack() })
            }
            composable(ROUTE_TRACKER_DETAIL, arguments = listOf(navArgument("trackerId") { type = NavType.LongType })) { entry ->
                val id = entry.arguments?.getLong("trackerId") ?: 0L
                val trackerRows by vm.trackerRows.collectAsState()
                TrackerDetailScreen(
                    vm = vm,
                    trackerId = id,
                    rows = trackerRows,
                    onEditTracker = { nav.navigate("trackerEdit/" + id + "/-") },
                    onDone = { nav.popBackStack() },
                )
            }
            composable(
                ROUTE_TRACKER_EDIT,
                arguments = listOf(
                    navArgument("trackerId") { type = NavType.LongType },
                    navArgument("type") { type = NavType.StringType },
                ),
            ) { entry ->
                EditTrackerScreen(
                    vm = vm,
                    trackerId = entry.arguments?.getLong("trackerId") ?: 0L,
                    presetType = entry.arguments?.getString("type")?.takeIf { it != "-" } ?: "",
                    onDone = { nav.popBackStack() },
                )
            }
        }
    }
}

private val NAV_BAR_HEIGHT = 64.dp

@Composable
private fun RowScope.TabItem(nav: NavHostController, current: String?, route: String, icon: ImageVector, label: String) {
    NavigationBarItem(
        selected = current == route,
        onClick = { navigateTab(nav, route) },
        icon = { Icon(icon, contentDescription = null) },
        // Одна строка без переносов и многоточия: на узком экране «Настройки» в 11 sp с трекингом
        // обрезалось до «Настрой…» — подпись 10 sp без разрядки помещается в пятую часть ширины.
        label = {
            Text(
                label,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.sp),
            )
        },
    )
}

private fun navigateTab(nav: NavHostController, route: String) {
    // Повторный тап по активной вкладке — ничего не делаем, иначе экран мигает.
    if (nav.currentDestination?.route == route) return
    nav.navigate(route) {
        popUpTo(ROUTE_HOME) { inclusive = false }
        launchSingleTop = true
    }
}
