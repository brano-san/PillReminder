package tech.unispace.pillreminder.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale
import kotlin.math.abs
import tech.unispace.pillreminder.data.MEAL_NOW
import tech.unispace.pillreminder.data.MEAL_WITH
import tech.unispace.pillreminder.data.MED_FORMS

/**
 * Локализация без ресурсов: все строки — поля объекта, выбор языка — одно состояние.
 * Compose-код читает [Lang.s] и перерисовывается сам при смене [Lang.code];
 * ресиверы и виджет читают то же поле (оно выставляется в App.onCreate).
 */
object Lang {
    var code by mutableStateOf("ru")
    val s: S get() = if (code == "en") EN else RU
}

interface S {
    val locale: Locale

    // Общее
    val back: String
    val closeNoSave: String
    val save: String
    val cancel: String
    val done: String
    val delete: String
    val edit: String
    val next: String
    val undo: String

    // Нижняя навигация
    val tabPills: String
    val tabHistory: String
    val tabNotes: String
    val tabSettings: String

    // Главный экран
    val goodMorning: String
    val wakeIntro: String
    val iWokeUp: String
    fun wokeAt(time: String): String
    val emptyTitle: String
    val emptyBody: String
    val deliveryWarnTitle: String
    val deliveryWarnBody: String
    val asNeededShort: String
    fun takenTodayCount(n: Int): String
    val takeNow: String
    val waitingWake: String
    fun allDone(taken: Int, total: Int): String
    fun intakeOf(n: Int, total: Int): String
    val took: String
    val skip: String
    val pillFab: String
    fun waitsFor(name: String): String
    fun afterMed(name: String, delay: String): String
    fun perIntake(amount: String): String

    // Мастер таблетки
    val newPill: String
    val editPill: String
    val finishCourseNow: String
    val nameLabel: String
    val namePlaceholder: String
    val nameFieldHint: String
    val formQ: String
    val otherForm: String
    val customFormLabel: String
    val customFormPlaceholder: String
    val commentLabel: String
    val commentPlaceholder: String
    val commentHint: String
    val amountLabel: String
    val doseInfoSupport: String
    val asNeededTitle: String
    val asNeededBody: String
    val perDaySection: String
    val otherNumber: String
    val everyNSection: String
    val everyDayChip: String
    val everyOtherDayChip: String
    val otherPeriodLabel: String
    fun scheduleResult(text: String): String
    val durationQ: String
    val durationBody: String
    val durUnlimited: String
    val durWeek: String
    val dur2Weeks: String
    val durMonth: String
    val durationLabel: String
    val durationNote: String
    val intervalBodyMulti: String
    val hoursLabel: String
    val minutesLabel: String
    val firstDoseBody: String
    val fromWake: String
    val afterOtherPill: String
    val linkPickLabel: String
    val linkDelayLabel: String
    val linkNoMeds: String
    val offsetDay: String
    val offsetEvening: String
    val offsetCaption: String
    fun summaryPreview(times: String): String
    val forms: List<String>

    // Статистика
    val tabJournal: String
    val tabCalendar: String
    val noIntakes: String
    fun takenAt(time: String): String
    fun skippedAt(time: String): String
    fun plannedAt(time: String): String
    fun planLabel(time: String): String
    val monthNames: List<String>
    val weekPrev: String
    val weekNext: String

    // Заметки и врачи
    val notesTab2: String
    val visitsTab2: String
    val notesEmptyTitle: String
    val notesEmptyBody: String
    val noteFab: String
    val visitFab: String
    val newNote: String
    val editNote: String
    val noteDescBody: String
    val noteDescLabel: String
    val noteBodyLabel: String
    val timeDialogTitle: String
    val visitsEmptyTitle: String
    val visitsEmptyBody: String
    val upcomingVisits: String
    val pastVisits: String
    val newVisit: String
    val editVisit: String
    val visitTitleLabel: String
    val visitTitlePlaceholder: String
    val visitCommentLabel: String

    // Настройки
    val settingsTitle: String
    val repeatsCard: String
    fun repeatsOn(interval: Int, count: Int): String
    val repeatsOff: String
    val soundCard: String
    val soundAlarmShort: String
    val soundNormalShort: String
    val fullScreenShort: String
    val notifShort: String
    val deliveryCard: String
    val deliveryOkSub: String
    val deliveryBadSub: String
    val visitsCard: String
    fun visitsCardSub(n: Int): String
    val widgetCard: String
    val widgetCardSub: String
    val widgetAdd: String
    val widgetUnsupported: String
    val languageCard: String
    val repeatTitle: String
    val repeatBody: String
    val repeatHowOften: String
    val repeatHowMany: String
    val customIntervalLabel: String
    fun repeatTotal(duration: String): String
    val soundScreenTitle: String
    val alarmSoundTitle: String
    val alarmSoundBody: String
    val notifSoundTitle: String
    val notifSoundBody: String
    val pickSound: String
    val fullScreenTitle: String
    val fullScreenBody: String
    val testSection: String
    val testHint: String
    val testNormal: String
    val testFullScreen: String
    val testScheduled: String
    val testFsScheduled: String
    val deliveryTitle: String
    val deliveryIntro: String
    val stepNotifTitle: String
    val stepNotifBody: String
    val allow: String
    val openBtn: String
    val stepAlarmTitle: String
    val stepAlarmBodyOk: String
    val stepAlarmBodyBad: String
    val stepBatteryTitle: String
    val stepBatteryBody: String
    val configure: String
    val stepDndTitle: String
    val stepDndBody: String
    val grantAccess: String
    val stepAutostartTitle: String
    val openAppSettings: String
    val extrasTitle: String
    val extrasBody: String
    val checkAgain: String
    val allAllowed: String
    fun remaining(items: String): String
    val notifWord: String
    val alarmsWord: String
    val batteryWord: String
    fun diag(notif: Boolean, alarms: Boolean, battery: Boolean, dnd: Boolean): String
    val visitRemindersTitle: String
    val visitRemindersBody: String
    fun vendorHint(manufacturer: String): String

    // Уведомления и будильник
    fun timeToTake(name: String): String
    fun reminderN(n: Int): String
    val testTitle: String
    val testFsTitle: String
    val testBody: String
    val channelDefaultName: String
    val channelDefaultDesc: String
    val channelAlarmName: String
    val channelAlarmDesc: String
    val channelVisitsName: String
    val channelTrackersName: String
    val channelTrackersDesc: String
    val timeToTakeFallback: String
    val visitNotifTitle: String

    // Виджет
    val widgetTitle: String
    val widgetEmpty: String
    val widgetNoPlan: String

    // Форматирование
    /** Количество за приём словами; [form] — форма выпуска из MED_FORMS (RU-ключ). */
    fun pills(amount: Double, form: String = "Таблетка"): String
    fun countdown(deltaMs: Long): String
    fun duration(minutes: Int): String
    /** «3 раза в день, каждые 4 ч»; с днями недели — «1 раз в день по пн, ср, пт». */
    fun schedule(timesPerDay: Int, intervalMinutes: Int, everyNDays: Int, weekdays: List<Int> = emptyList()): String

    /** Частота словами: «каждый день», «через день», «раз в 3 дня», «по будням», «по выходным», «по пн, ср, пт». */
    fun periodWords(everyNDays: Int, weekdays: List<Int>): String = when {
        weekdays.isNotEmpty() && weekdays.toSet() == (1..5).toSet() -> periodWorkdays
        weekdays.isNotEmpty() && weekdays.toSet() == setOf(6, 7) -> periodWeekend
        weekdays.isNotEmpty() -> periodOnDays(weekdayNames(weekdays))
        everyNDays <= 1 -> everyDayChip
        everyNDays == 2 -> everyOtherDayChip
        else -> everyNDaysWords(everyNDays)
    }

    /** «пн, ср, пт» на языке приложения. */
    fun weekdayNames(weekdays: List<Int>): String =
        weekdays.sorted().joinToString(", ") { java.time.DayOfWeek.of(it).getDisplayName(java.time.format.TextStyle.SHORT, locale) }
    val periodWorkdays: String
    val periodWeekend: String
    fun periodOnDays(days: String): String
    fun everyNDaysWords(n: Int): String
    val periodWeekdaysChip: String
    val periodIntervalChip: String
    val weekdaysEmpty: String
    val otherChip: String
    val durCustomChip: String
    fun courseLabel(text: String): String
    fun notTodayPeriod(period: String): String
    val todayWord: String
    val yesterdayWord: String

    // Каталог, запас, приватность, напоминание проснуться
    fun notesCount(n: Int): String
    fun visitsCount(n: Int): String
    fun libraryCount(n: Int): String
    val stockHintEmpty: String
    val reportBtn: String
    val overlayTitle: String
    val overlayBody: String
    val overlayAllow: String
    val overlayOk: String
    val fsLockHint: String
    val confirmDeleteTitle: String
    val stockLabel: String
    val stockSupport: String
    fun stockLeft(n: String): String
    val lowStockTitle: String
    fun lowStockBody(name: String, left: String): String
    val privacyTitle: String
    val privacyBody: String
    val thresholdLabel: String
    val wakeRemindCard: String
    val wakeRemindBody: String
    val wakeRemindTime: String
    val wakeRemindNotifTitle: String
    val wakeRemindNotifBody: String
    val libraryTab: String
    val libraryEmptyTitle: String
    val libraryEmptyBody: String
    val libraryFab: String
    val newLibEntry: String
    val editLibEntry: String
    val libNameLabel: String
    val libStartLabel: String
    val libEndLabel: String
    val libEndHint: String
    val libEffectLabel: String
    val libFeelingLabel: String
    val fromLibraryHint: String
    val fsPermWarn: String

    // Трекеры
    val tabTrackers: String
    val trackerWeight: String
    val trackerMood: String
    val trackerSleep: String
    val trackerPressure: String
    val pressureTemplateBody: String
    val systolicLabel: String
    val diastolicLabel: String
    val pulseLabel: String
    val pressureTableTitle: String
    val pressureTableDate: String
    val pressureTableMorning: String
    val pressureTableEvening: String
    val pressureDayHint: String
    val pressureAverages: String
    val pressureAllReadings: String
    val pressureDivider: String
    val pressureDividerLabel: String
    val pressureDividerExample: String
    fun pressureDividerFrom(date: String): String
    fun pressureAddFor(date: String): String
    fun pressureNightDate(date: String): String
    val pressureAvgMorning: String
    val pressureAvgEvening: String
    val newTracker: String
    val editTracker: String
    val remindSwitch: String
    val addValue: String
    val windowLabel: String
    val customWindowLabel: String
    val minLabel: String
    val maxLabel: String
    val avgLabel: String
    val logTitle: String
    val bmiTitle: String
    fun bmiValue(v: String): String
    val bmiTable: String
    val bmiUnder: String
    val bmiNormal: String
    val bmiPre: String
    val bmiOb1: String
    val bmiOb2: String
    val bmiOb3: String
    val bmiNeedHeight: String
    val weightLabel: String
    val moodLabel: String
    val sleepQualityLabel: String
    val sleepWentLabel: String
    val sleepWokeLabel: String
    fun sleptFor(d: String): String
    val awakeningsLabel: String
    val sleepTagsLabel: String
    val sleepTagPresets: List<String>
    val noteLabel: String
    fun trackerDoneToday(time: String): String
    val trackerNotToday: String
    fun lastEntryAgo(days: Long): String
    val neverRecorded: String
    fun trackerNotifTitle(name: String): String
    val trackerNotifBody: String
    val miniPointsLabel: String
    val notEnoughData: String

    // Отложить, тихие часы, «выпил всё», undo
    fun snoozeAction(n: Int): String
    val quietTitle: String
    val quietBody: String
    val quietFrom: String
    val quietTo: String
    fun takeAllBtn(n: Int): String
    fun snackTaken(name: String): String
    fun snackSkipped(name: String): String

    // Бэкап
    val backupCard: String
    val backupCardSub: String
    val backupTitle: String
    val exportJson: String
    val exportJsonBody: String
    val exportCsvDoses: String
    val exportCsvTrackers: String
    val exportBackupBtn: String
    val exportDosesBtn: String
    val exportTrackersBtn: String
    val importJson: String
    val importBody: String
    val importDone: String
    val importError: String
    val exportDone: String

    // Отчёт для врача
    val reportCard: String
    val reportCardSub: String
    val reportTitle: String
    val periodLabel: String
    fun periodDays(n: Int): String
    val reportShare: String
    val repAdherence: String
    val repPlanned: String
    val repTaken: String
    val repSkipped: String
    val repMeds: String
    val repNotes: String
    val repVisits: String
    val repNoData: String

    // Корреляции
    val corrTitle: String
    val corrButton: String
    val seriesSleepHours: String
    val seriesAdherence: String
    val corrNotEnough: String

    // Фото
    val photoPick: String
    val photoRemove: String

    // Разнос разделов, туториал, шаблоны трекеров, отчёт-PDF и прочее
    val openLibrary: String
    val privacyCard: String
    val stockCard: String
    val repJournal: String
    val repMissed: String
    val repTrackers: String
    fun visitOffsetLabel(minutes: Int): String
    val addBtn: String
    val restoreConfirmTitle: String
    val restoreConfirmBody: String
    val addTime: String
    val createTracker: String
    val weightTemplateBody: String
    val moodTemplateBody: String
    val sleepTemplateBody: String
    val windowAll: String
    val fsOpenNow: String
    val tutorialCard: String
    val tutorialCardSub: String
    val tutorialStart: String
    val tutorialSkip: String
    val tutorialSlides: List<Pair<String, String>>

    // Советы, внешний вид, фото
    val tipsButton: String
    val tipsTitle: String
    val tips: List<Pair<String, String>>
    val photoWhyHint: String
    val appearanceCard: String
    val appearanceCardSub: String
    val homeModeLabel: String
    val homeFull: String
    val homeCompact: String

    // Дозировка, группы заметок, прочие мелочи UX
    val doseValueLabel: String
    val doseUnits: List<String>
    val otherUnit: String
    val customUnitLabel: String
    val amountSection: String
    val doseSection: String
    val stockSection: String
    val intervalSection: String
    val earlyTitle: String
    fun earlyBody(time: String, left: String): String
    val earlyConfirm: String
    val toToday: String
    fun versionLabel(v: String): String

    // Расписание «по часам», напоминания о визитах, «отложить»
    val scheduleSection: String
    val scheduleBody: String
    val modeWake: String
    val modeClock: String
    val clockTimesTitle: String
    val clockTimesHint: String
    val byClockShort: String
    val visitCustomAdd: String
    val visitCustomTitle: String
    val daysField: String
    val hoursField: String
    val snoozeOptionsTitle: String
    val snoozeOptionsBody: String
    fun snoozeFor(minutes: String): String

    // Плавающий день, сон по кнопкам, еда, справка по корреляциям
    val later: String
    val dayDoneTitle: String
    val dayDoneBody: String
    val dayDoneHome: String
    val newDayBtn: String
    val resetDayTitle: String
    val resetDayBody: String
    val resetDayConfirm: String
    val bedtimeBtn: String
    fun bedtimeSaved(time: String): String
    val mealBtn: String
    fun mealSaved(time: String): String
    val sleepWakeQuality: String
    val sleepRateBtn: String
    val sleepAutoBadge: String
    val sleepAdviceTitle: String
    fun sleepAdvice(bed: String, wake: String, duration: String): String
    fun sleepAdviceNeedMore(n: Int): String
    val sleepRateTitle: String
    val askSleepTitle: String
    val askSleepBody: String
    val mealSectionBody: String
    val apartSection: String
    val apartSectionBody: String
    val apartNo: String
    fun apartFor(duration: String): String
    val corrInfoTitle: String
    val corrInfoBody: String
    val corrPairsTitle: String

    // Быстрое сохранение, шаблоны, дубли, поиск, теги, биометрия
    fun durationLabelShort(days: Int): String
    val homeActionsTitle: String

    // Третий пакет правок: сон, журнал, виджеты, конфликты правил
    val periodDaysLabel: String
    val periodCustomBtn: String
    fun periodCustomSet(period: String): String
    val mealImmediately: String
    val wakeRatingLine: String
    val sleepShortTitle: String
    fun sleepShortBody(duration: String): String
    val sleepShortConfirm: String
    val importFromHistoryTitle: String
    fun importFromHistoryBody(n: Int): String
    val importBtn: String
    val heightFieldLabel: String
    val journalFilters: String
    val filterDoses: String
    val filterMeals: String
    val filterSleep: String
    val eventWokeUp: String
    val eventBed: String
    val eventMeal: String
    val pickWidgetTitle: String
    val widgetNarrowName: String
    val widgetWideName: String
    val apartConflictHint: String

    // Второй пакет UX-правок: цикл дня, графики, рекомендации, отчёт
    fun bedtimeShort(time: String): String
    val newDayConfirmTitle: String
    val newDayConfirmBody: String
    val recommendBtn: String
    val recommendTitle: String
    val recommendBody: String
    val chartStyleTitle: String
    val chartStyleBody: String
    val chartSmooth: String
    val chartSharp: String
    val corrReportSection: String
    val overlayMissing: String
    val heightSubsection: String
    val visitsCalendarHint: String

    // Пакет правок UX: мастер, трекеры, отчёт, еда, полноэкранный будильник, история версий
    val formSection: String
    val commentSection: String
    val firstDoseSection: String
    val apartPickLabel: String
    val apartAny: String
    val mealCustom: String
    val mealCustomTitle: String
    fun mealAfterShort(duration: String): String
    fun mealBeforeShort(duration: String): String
    val mealAfterNow: String
    val mealBeforeNow: String
    fun mealCalories(kcal: Int): String
    val mealCaloriesLabel: String
    val mealCaloriesHint: String
    /** Подпись под временем приёма, который ждёт кнопку «Поел». */
    val waitsMealShort: String

    // Внешний вид: схема дня и виджет
    val timelineTitle: String
    val timelineBody: String
    val widgetStyleTitle: String
    val widgetStyleBody: String
    /** Подписи пресетов фона — по индексу `WidgetStyle.presets`. */
    val widgetColorNames: List<String>
    fun widgetTransparency(percent: Int): String
    val widgetTextTitle: String
    val widgetTextLight: String
    val widgetTextDark: String

    /**
     * Связь приёма с едой одной строкой: «сразу после еды», «через 30 мин после еды», «за 1 ч до еды»,
     * «перед самой едой»; несколько правил — через « · ». null — правила нет.
     * Единственное место, где [MEAL_NOW] превращается в слова; реализация общая для языков.
     */
    fun mealRelation(afterMinutes: Int, beforeMinutes: Int, minCalories: Int = 0): String? =
        mealRelationParts(afterMinutes, beforeMinutes, minCalories).takeIf { it.isNotEmpty() }?.joinToString(" · ")

    /** Те же правила отдельными метками — на карточке каждая часть своим чипом, чтобы длинная строка не обрезалась. */
    fun mealRelationParts(afterMinutes: Int, beforeMinutes: Int, minCalories: Int = 0): List<String> = buildList {
        if (afterMinutes > 0) {
            val after = when (afterMinutes) {
                MEAL_NOW -> mealAfterNow
                MEAL_WITH -> mealWith
                else -> mealAfterShort(duration(afterMinutes))
            }
            // Калории — часть того же правила («после еды от 400 ккал»), а не отдельная метка рядом.
            add(if (minCalories > 0) after + ", " + mealCalories(minCalories) else after)
        }
        if (beforeMinutes > 0) add(if (beforeMinutes == MEAL_NOW) mealBeforeNow else mealBeforeShort(duration(beforeMinutes)))
    }

    /**
     * Дозировка и количество одной меткой: «10 мг × 2 таб.», без дозировки — «2 таб.», для других форм —
     * «2 капли», «1 инъекция». Одна и та же метка на карточке, в итоге мастера и на виджете; отдельная метка
     * «Таблетка» рядом с ней не нужна — форму показывает иконка.
     */
    fun amountFact(amount: Double, form: String, doseInfo: String): String {
        val pcs = if (form == MED_FORMS.first()) pillsShort(amount) else pills(amount, form)
        return if (doseInfo.isNotBlank()) doseInfo.trim() + " × " + pcs else pcs
    }

    /** «2 таб.» / "2 tab." — короткая форма только для таблеток. */
    fun pillsShort(amount: Double): String

    /** Локализованное название формы выпуска: MED_FORMS ↔ [forms] по индексу, своя строка — как есть. */
    fun formName(form: String): String = MED_FORMS.indexOf(form).let { if (it >= 0) forms.getOrElse(it) { form } else form }
    val trackerRemindSection: String
    val trackerTimesSection: String
    val trackerPresetsLabel: String
    val trackerAddOwnTime: String
    val trackerBodySection: String
    val trackerNoTimes: String
    val chartPointsLabel: String
    val reportPeriodSection: String
    val reportSectionsTitle: String
    val reportExportTitle: String
    val reportPreviewTitle: String
    fun fsCloseIn(duration: String): String
    val fsCloseNoRepeat: String
    val changelogTitle: String
    val versionUnreleased: String
    val homeActionsBody: String
    val quickSaveBtn: String
    val quickSaveTitle: String
    val quickSaveBody: String
    val quickSaveMore: String
    val photoPromptTitle: String
    val photoPromptBody: String
    val photoPromptAdd: String
    val duplicateBtn: String
    val copySuffix: String
    val quickMoodTitle: String
    val savedShort: String
    fun groupNotifTitle(n: Int): String
    val takeAllAction: String
    val widgetTake: String
    fun stockUntil(date: String): String
    val streakTitle: String
    fun streakDays(n: Int): String
    val adherenceTitle: String
    val searchHint: String
    val noteTagsLabel: String
    val noteMedLabel: String
    val noteMedNone: String
    val lockTitle: String
    val lockBody: String
    val lockPrompt: String
    val lockUnlock: String
    val lockUnavailable: String
    val groupToday: String
    val groupYesterday: String
    val groupWeek: String
    val groupMonth: String
    val groupOlder: String
    val tutorialBtn: String
    val stockThresholdTitle: String
    fun thresholdFieldHint(min: Int, max: Int): String
    val windowOther: String
    val sleepTimesSwitch: String
    val corrPick: String
    val noEntriesYet: String
    val repSchedule: String
    // ---- Добавлено ревью 1.2 ----
    val mealNotMarked: String
    fun setClosedPartial(taken: Int, total: Int): String
    val deletedPill: String
    val notTodayShort: String
    val waitingWakeShort: String
    fun waitsForShort(name: String): String
    val allDoneShort: String
    val weightStepMinus: String
    val weightStepPlus: String
    val goodNight: String
    fun sleepSince(time: String): String
    fun snackTakenAll(n: Int): String
    val timelineMeal: String
    val timelineBed: String
    fun courseEnds(date: String): String
    val courseRestart: String
    val nextDayMark: String
    val dayOverflowWarn: String
    val discardTitle: String
    val discardBody: String
    val finishCourseBody: String
    val removeTime: String
    val intervalInvalid: String
    val linkParentGone: String
    val mealBeforeBody: String
    val mealBeforeNowPick: String
    fun moreInLibrary(n: Int): String
    val offsetNow: String
    fun rangeHint(min: Int, max: Int): String
    val amountInvalid: String
    val widgetNothingPlanned: String
    val widgetAllMarked: String
    fun widgetProgress(taken: Int, total: Int): String
    fun widgetTakeDesc(line: String): String
    val widgetPreviewLine1: String
    val widgetPreviewLine2: String
    val widgetColorTitle: String
    val homeSectionTitle: String
    fun stockCardSub(n: Int): String
    val privacyOnSub: String
    val privacyOffSub: String
    val stepAutostartBody: String
    val allAllowedDndOptional: String
    fun soundCurrent(name: String): String
    val soundDefault: String
    val soundSaved: String
    val exportError: String
    val importTooNew: String
    val visitOffsetRemovedMsg: String
    val skipAllAction: String
    fun fsCloseAt(time: String): String
    val untitledNote: String
    val searchNothingFound: String
    val corrConstant: String
    val libEndBeforeStart: String
    val libStartShort: String
    val libEndShort: String
    fun noteAboutMed(name: String): String

    // 1.2.1: напоминание о еде, «Отложить» на карточке, порядок, визит, заметка, экран «Виджет»
    fun mealPromptTitle(name: String): String
    val mealPromptTitleFallback: String
    fun mealPromptBody(relation: String): String
    fun snoozedUntilShort(time: String): String
    val snoozeBtn: String
    val reorderBtn: String
    val reorderTitle: String
    val moveUp: String
    val moveDown: String
    val streakStartToday: String
    val visitPlaceLabel: String
    val visitPlacePlaceholder: String
    val visitRemindTitle: String
    val visitRemindBody: String
    val visitRemindNone: String
    fun visitRemindAt(moments: String): String
    val visitRemindChange: String
    val noteTitlePlaceholder: String
    val noteBodyPlaceholder: String
    val noteMoreBtn: String
    val widgetPreviewLight: String
    val widgetPreviewDark: String
    val widgetPreviewSample: String
    val widgetTextHint: String
    // 1.2.3: правка истории прошлого дня
    val editHistoryBtn: String
    val editHistoryTitle: String
    val editHistoryBody: String
    val editHistoryConfirm: String
    val legendAll: String
    val legendPartial: String
    val legendMissed: String
    val legendToday: String
    val legendNone: String
    val openJournalBtn: String
    // 1.2.3: мастер в три шага, один селектор еды
    val stepWhatQ: String
    val stepWhatBody: String
    val stepHowQ: String
    val stepHowBody: String
    val stepCourseQ: String
    val stepCourseBody: String
    val mealSection: String
    val mealModeNone: String
    val mealModeBefore: String
    val mealModeWith: String
    val mealModeAfter: String
    val mealWith: String
    val summaryTapHint: String
    val advancedSpoiler: String
    val advancedSpoilerSub: String
    val customOffsetChip: String
    val cardPreviewTitle: String
    val previewWakeNote: String
    val reportEmptyHidden: String
    val stepDown: String
    val stepUp: String
    val duplicateTitle: String
    fun duplicateBody(name: String): String
    val duplicateAdd: String
    val duplicateHint: String
    val longPressBody: String
    val importNotBackup: String
    val bedtimeConfirmTitle: String
    fun bedtimeConfirmBody(n: Int): String
    val bedtimeConfirmBtn: String
    val lockErrorHint: String
    val lockRetry: String
    val defaultGroupName: String
    val repNoIntakes: String
    val fixIt: String
    fun heatCellDesc(taken: Int, planned: Int): String
    val spoilerOpen: String
    val spoilerClosed: String
    val timelineStateTaken: String
    val timelineStateDue: String
    val timelineStateOverdue: String
    val timelineStateSkipped: String
    val timelineStatePending: String
    fun setClosedPartialShort(taken: Int, total: Int): String
    val photoDesc: String
    val noteDeleted: String
    val visitDeleted: String
    val entryDeleted: String
    val mealDeleted: String
    val trackerEntryDeleted: String
    val copyCreated: String
    fun courseLeft(days: Int): String
    fun missedIntakes(count: Int, time: String): String
    fun andMore(n: Int): String
    fun dueNowLine(n: Int): String
    fun nextIntakeLine(time: String): String
    val allDoneForToday: String
    val bedtimeConfirmBodyEmpty: String
    fun skippedAllTitle(n: Int): String
    val skippedAllBody: String
    val wakeAction: String
    fun plannedAtShort(time: String): String
    val widgetOpen: String
    val intervalNotSet: String
    val stepShortWhat: String
    fun savedMed(name: String): String
    val stepShortHow: String
    val stepShortCourse: String
    val hiddenByFilter: String
    val legendDotTaken: String
    val legendDotMissed: String
    val legendDotAhead: String
    val legendFuture: String
    val kgShort: String
    val photoCamera: String
    val snoozeRowLabel: String

    // Меню настроек: группы и новые пункты
    val setGroupReminders: String
    val setGroupPills: String
    val setGroupData: String
    val setGroupApp: String
    val repeatsCardMore: String
    val tipsCard: String
    val tipsCardSub: String
    val changelogCard: String
    val changelogCardSub: String
    val changelogShowAll: String
    val updatesCard: String
    fun updatesCardSub(auto: Boolean): String
    val updateAutoTitle: String
    val updateAutoBody: String
    val updateCheckNow: String
    val updateChecking: String
    fun updateUpToDate(version: String): String
    fun updateAvailable(version: String): String
    val updateInstall: String
    fun updateDownloading(percent: Int): String
    val updateInstalling: String
    fun updateFailed(message: String): String
    val updateNotifBody: String
    val channelUpdatesName: String
    val channelUpdatesDesc: String
    val archiveCard: String
    val archiveCardSub: String
    val archiveEmpty: String
    val archiveRestore: String
    val archivePurge: String
    val archiveRestored: String
    val archivePurgeConfirm: String
    val archiveRestoreHint: String
    val themeSection: String
    val themeSystem: String
    val themeLight: String
    val themeDark: String
    val notifySection: String
    val notifyLowStockTitle: String
    val notifyCourseDoneTitle: String
    val notifyDayDoneTitle: String
    val showDiag: String
    val photoClose: String
    val cameraMissing: String
    val bmiSetHeight: String
    val mealWithBody: String
    fun stockEnough(amount: String): String
    val courseDoneTitle: String
    fun courseDoneBody(name: String): String
    val courseDoneBodyPrivate: String
    val snoozeAtLeastOne: String
    val blockName: String
    val blockAmount: String
    val blockTimes: String
    val blockInterval: String
    val blockWeekdays: String
    val blockPeriod: String
    val lockCheckFailed: String
    val systemScreenMissing: String
    val lowStockPrivate: String
    val widgetPrivateName: String
    val repFilterSection: String
    val repFilterGuide: String
    fun repFilterCount(n: Int, total: Int): String
    val repFilterAll: String
    val repFilterNone: String
    val repFilterEmpty: String
    val repArchivedMark: String
    val repPresetsTitle: String
    val repPresetSave: String
    val repPresetNameLabel: String
    val repPresetSaved: String
    val repPresetRemoved: String
    val repPresetReplace: String
    val courseSpoiler: String
}

private fun ruPlural(n: Int, one: String, few: String, many: String): String = when {
    n % 10 == 1 && n % 100 != 11 -> one
    n % 10 in 2..4 && n % 100 !in 12..14 -> few
    else -> many
}

object RU : S {
    override val locale: Locale = Locale("ru")

    override val back = "Назад"
    override val closeNoSave = "Закрыть без сохранения"
    override val save = "Сохранить"
    override val cancel = "Отмена"
    override val done = "Готово"
    override val delete = "Удалить"
    override val edit = "Изменить"
    override val next = "Далее"
    override val undo = "Вернуть"

    override val tabPills = "Главная"
    override val tabHistory = "История"
    override val tabNotes = "Записи"
    override val tabSettings = "Настройки"

    override val goodMorning = "Доброе утро"
    override val wakeIntro = "Расписание на сегодня ещё не построено. Нажмите, когда проснулись, — " +
        "все приёмы отсчитаются от этого момента."
    override val iWokeUp = "Подъём"
    override fun wokeAt(time: String) = "Проснулись в $time"
    override val emptyTitle = "Пока пусто"
    override val emptyBody = "Добавьте первую таблетку кнопкой внизу."
    override val deliveryWarnTitle = "Напоминания могут не прийти"
    override val deliveryWarnBody = "Не все разрешения выданы. Нажмите, чтобы настроить."
    override val asNeededShort = "по необходимости"
    override fun takenTodayCount(n: Int) = "Сегодня принято: $n"
    override val takeNow = "Принять сейчас"
    override val waitingWake = "Ждём кнопку «Подъём»"
    override fun allDone(taken: Int, total: Int) = "Всё выпито на сегодня · $taken из $total"
    override fun intakeOf(n: Int, total: Int) = "Приём $n из $total"
    override val took = "Выпито"
    override val skip = "Пропустить"
    override val pillFab = "Таблетка"
    override fun waitsFor(name: String) = "Ждёт таблетку «$name»"
    override fun afterMed(name: String, delay: String) = "через $delay после «$name»"
    override fun perIntake(amount: String) = "$amount за приём"

    override val newPill = "Новая таблетка"
    override val editPill = "Изменить"
    override val finishCourseNow = "Завершить курс сейчас"
    override val nameLabel = "Название"
    override val namePlaceholder = "Магний B6"
    override val nameFieldHint = "Название видно на карточке и в уведомлении"
    override val formQ = "Форма выпуска"
    override val otherForm = "Другое"
    override val customFormLabel = "Своя форма"
    override val customFormPlaceholder = "пластырь"
    override val commentLabel = "Заметка о приёме"
    override val commentPlaceholder = "Запивать полным стаканом воды"
    override val commentHint = "Личная пометка: чем запивать, куда колоть, что проверить, " +
        "«не вместе с кальцием». Связь с едой задаётся отдельным блоком. Можно оставить пустым."
    override val amountLabel = "Количество"
    override val doseInfoSupport = "Отображается на карточке, чтобы не перепутать дозировку."
    override val asNeededTitle = "По необходимости"
    override val asNeededBody = "Расписание и напоминания не строятся — на главном " +
        "экране будет кнопка, просто фиксирующая приём."
    override val perDaySection = "Сколько раз в день"
    override val otherNumber = "Другое число"
    override val everyNSection = "В какие дни принимать"
    override val everyDayChip = "каждый день"
    override val everyOtherDayChip = "через день"
    override val otherPeriodLabel = "Раз в сколько дней"
    override fun scheduleResult(text: String) = "Получается: $text"
    override val durationQ = "Как долго длится курс?"
    override val durationBody = "После завершения курс автоматически уйдёт в архив: таблетка перестанет показываться " +
        "на главном экране, история приёмов сохранится. Отсчёт с первого дня приёма."
    override val durUnlimited = "бессрочно"
    override val durWeek = "неделя"
    override val dur2Weeks = "2 недели"
    override val durMonth = "месяц"
    override val durationLabel = "Дней курса"
    override val durationNote = "Курс можно закончить и досрочно — кнопкой ниже."
    override val intervalBodyMulti = "Через сколько после предыдущего приёма пить следующий. " +
        "Отсчёт идёт от момента, когда нажато «Выпито», а не от плана."
    override val hoursLabel = "часов"
    override val minutesLabel = "минут"
    override val firstDoseBody = "От чего отсчитывать первую таблетку дня: от кнопки " +
        "«Подъём» или от приёма другой таблетки. Так разводятся утренние: одна " +
        "«за 15 минут до еды» — сразу, другая — через 2 часа после первой."
    override val fromWake = "От подъёма"
    override val afterOtherPill = "После другой таблетки"
    override val linkPickLabel = "После какой таблетки"
    override val linkDelayLabel = "Через сколько после неё"
    override val linkNoMeds = "Пока не с чем связывать — добавьте сначала другую таблетку."
    override val offsetDay = "+6 ч от подъёма"
    override val offsetEvening = "+12 ч от подъёма"
    override val offsetCaption = "Через сколько после подъёма"
    override fun summaryPreview(times: String) =
        "Если проснуться в 8:00, приёмы встанут на $times"
    override val forms = listOf("Таблетка", "Инъекция", "Раствор", "Капли", "Ингалятор", "Порошок", "Свечи")

    override val tabJournal = "Журнал"
    override val tabCalendar = "Календарь"
    override val noIntakes = "В этот день приёмов не было."
    override fun takenAt(time: String) = "Выпито в $time"
    override fun skippedAt(time: String) = "Пропущено в $time"
    override fun plannedAt(time: String) = "Запланировано на $time"
    override fun planLabel(time: String) = "план $time"
    override val monthNames = listOf(
        "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
        "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь",
    )
    override val weekPrev = "Неделя назад"
    override val weekNext = "Неделя вперёд"

    override val notesTab2 = "Заметки"
    override val visitsTab2 = "Визиты"
    override val notesEmptyTitle = "Заметок пока нет"
    override val notesEmptyBody = "Самочувствие, побочные эффекты, вопросы врачу — всё сюда."
    override val noteFab = "Заметка"
    override val visitFab = "Визит"
    override val newNote = "Новая заметка"
    override val editNote = "Изменить заметку"
    override val noteDescBody = "Видно в списке заметок под названием. Можно пропустить."
    override val noteDescLabel = "Описание"
    override val noteBodyLabel = "Текст"
    override val timeDialogTitle = "Время"
    override val visitsEmptyTitle = "Визитов пока нет"
    override val visitsEmptyBody = "Добавьте приём у врача — и приложение напомнит о нём заранее."
    override val upcomingVisits = "Предстоящие"
    override val pastVisits = "Прошедшие"
    override val newVisit = "Новый визит"
    override val editVisit = "Изменить визит"
    override val visitTitleLabel = "Врач или клиника"
    override val visitTitlePlaceholder = "Терапевт Иванова"
    override val visitCommentLabel = "Комментарий"

    override val settingsTitle = "Настройки"
    override val repeatsCard = "Напоминания"
    override fun repeatsOn(interval: Int, count: Int) = "Каждые $interval мин, до $count раз"
    override val repeatsOff = "Выключены — напомнит один раз"
    override val soundCard = "Звук и экран"
    override val soundAlarmShort = "Звук будильника"
    override val soundNormalShort = "Обычный звук"
    override val fullScreenShort = "во весь экран"
    override val notifShort = "обычное уведомление"
    override val deliveryCard = "Доставка уведомлений"
    override val deliveryOkSub = "Все разрешения выданы"
    override val deliveryBadSub = "Есть невыданные разрешения — напоминания могут не прийти"
    override val visitsCard = "Напоминания о врачах"
    override fun visitsCardSub(n: Int) =
        "Выбрано напоминаний: $n"
    override val widgetCard = "Виджет"
    override val widgetCardSub = "Ближайшие приёмы на рабочем столе: добавить, цвет, прозрачность"
    override val widgetAdd = "Добавить виджет на главный экран"
    override val widgetUnsupported = "Оболочка не поддерживает добавление виджета кнопкой — " +
        "добавьте его долгим нажатием по рабочему столу."
    override val languageCard = "Язык / Language"
    override val repeatTitle = "Повторы напоминаний"
    override val repeatBody = "Смахнули уведомление и забыли — оно вернётся. " +
        "Повторы прекращаются, как только нажато «Выпито» или «Пропустить»."
    override val repeatHowOften = "Как часто повторять"
    override val repeatHowMany = "Сколько раз повторить"
    override val customIntervalLabel = "Свой интервал, минут"
    override fun repeatTotal(duration: String) =
        "Итого будет напоминать в течение $duration, затем отключится."
    override val soundScreenTitle = "Звук и экран"
    override val alarmSoundTitle = "Звук будильника"
    override val alarmSoundBody = "Звук идёт по каналу будильника, а не уведомлений. Беззвучный и " +
        "вибро-режим этот канал не глушат — телефон зазвонит даже с выключенным звонком. " +
        "Громкость берётся из ползунка «Будильник». Режим «Не беспокоить» обходится, " +
        "только если выдать доступ (см. «Доставка уведомлений»)."
    override val notifSoundTitle = "Мелодия напоминания"
    override val notifSoundBody = "Какой звук играть, когда пора пить таблетку."
    override val pickSound = "Выбрать мелодию"
    override val fullScreenTitle = "Во весь экран"
    override val fullScreenBody = "При погашенном или заблокированном экране напоминание " +
        "откроется во весь экран с большими кнопками, как входящий звонок. " +
        "При разблокированном — обычное уведомление сверху."
    override val testSection = "Проверка"
    override val testHint = "Заблокируйте экран после нажатия и подождите 3 секунды. " +
        "Не пришло — смотрите «Доставку уведомлений»."
    override val testNormal = "Проверить обычное уведомление"
    override val testFullScreen = "Проверить во весь экран"
    override val testScheduled = "Сигнал поставлен — придёт через 3 секунды"
    override val testFsScheduled = "Полноэкранный сигнал через 3 секунды — заблокируйте экран"
    override val deliveryTitle = "Доставка уведомлений"
    override val deliveryIntro = "Пройдите по пунктам сверху вниз. Пока у какого-то пункта красный значок, " +
        "система может задержать или проглотить уведомление."
    override val stepNotifTitle = "Разрешить уведомления"
    override val stepNotifBody = "Без этого приложение вообще не сможет ничего показать."
    override val allow = "Разрешить"
    override val openBtn = "Открыть"
    override val stepAlarmTitle = "Будильники и напоминания"
    override val stepAlarmBodyOk = "Разрешено. Приложение ставит настоящий будильник — " +
        "такой система не сдвигает и не глушит в спящем режиме."
    override val stepAlarmBodyBad = "Android 12 и новее иначе сдвигает напоминание на удобный " +
        "системе момент — иногда на десятки минут. На Samsung пункт называется " +
        "«Будильники и напоминания»."
    override val stepBatteryTitle = "Снять ограничения батареи"
    override val stepBatteryBody = "В «Батарея» для этого приложения выберите " +
        "«Без ограничений» / «Не оптимизировать»."
    override val configure = "Настроить"
    override val stepDndTitle = "Доступ к режиму «Не беспокоить»"
    override val stepDndBody = "Нужен только для того, чтобы звук будильника пробивался сквозь " +
        "«Не беспокоить». Если этот режим вы не включаете — пункт можно пропустить."
    override val grantAccess = "Выдать доступ"
    override val stepAutostartTitle = "Автозапуск и работа в фоне"
    override val openAppSettings = "Открыть настройки приложения"
    override val extrasTitle = "Ещё пара мелочей"
    override val extrasBody = "• Не смахивайте приложение из списка недавних — на некоторых " +
        "телефонах это отменяет запланированные будильники.\n" +
        "• После перезагрузки телефона расписание восстанавливается само — " +
        "открывать приложение не нужно."
    override val checkAgain = "Проверить снова"
    override val allAllowed = "Всё разрешено — напоминания должны приходить"
    override fun remaining(items: String) = "Осталось разрешить: $items"
    override val notifWord = "уведомления"
    override val alarmsWord = "будильники"
    override val batteryWord = "батарея"
    override fun diag(notif: Boolean, alarms: Boolean, battery: Boolean, dnd: Boolean): String {
        fun yn(v: Boolean) = if (v) "да" else "нет"
        return "уведомления: " + yn(notif) + " · точные будильники: " + yn(alarms) +
            " · батарея без ограничений: " + yn(battery) + " · доступ к «Не беспокоить»: " + yn(dnd)
    }
    override val visitRemindersTitle = "Напоминания о врачах"
    override val visitRemindersBody = "За сколько напоминать о визите. Можно выбрать несколько — " +
        "придёт по уведомлению на каждый пункт."
    override fun vendorHint(manufacturer: String): String = when (manufacturer.lowercase()) {
        "xiaomi", "redmi", "poco" -> "Xiaomi/MIUI: Настройки → Приложения → «День приёма» → " +
            "«Автозапуск» включить, «Контроль активности» → «Нет ограничений». " +
            "Плюс в списке недавних закрепите приложение замочком."
        "huawei", "honor" -> "Huawei/Honor: Настройки → Приложения → «День приёма» → Батарея → " +
            "«Запуск приложений» переключить на ручное управление и включить все три пункта."
        "samsung" -> "Samsung (One UI) — самый строгий случай, пройдите все четыре пункта:\n" +
            "1. Настройки → Приложения → «День приёма» → Батарея → «Без ограничений».\n" +
            "2. Настройки → Приложения → «День приёма» → «Будильники и напоминания» — включить.\n" +
            "3. Настройки → Обслуживание устройства → Батарея → «Ограничения фоновой работы»: " +
            "приложения не должно быть ни в «Спящих», ни в «Глубоко спящих».\n" +
            "4. Там же выключите «Переводить неиспользуемые приложения в спящий режим»."
        "oppo", "realme", "oneplus" -> "OPPO/realme/OnePlus: Настройки → Батарея → Оптимизация → " +
            "«Не оптимизировать», и включите автозапуск в менеджере приложений."
        "vivo" -> "vivo: i Manager → Управление приложениями → Автозапуск — включить; " +
            "в настройках батареи снять ограничения фоновой работы."
        else -> "Найдите в настройках телефона раздел автозапуска или фоновой активности " +
            "и разрешите приложению работать в фоне."
    }

    override fun timeToTake(name: String) = "Пора принять: $name"
    override fun reminderN(n: Int) = "Напоминание $n"
    override val testTitle = "Проверка связи"
    override val testFsTitle = "Проверка полноэкранного режима"
    override val testBody = "Если вы это видите — уведомления доходят."
    override val channelDefaultName = "Напоминания о таблетках"
    override val channelDefaultDesc = "Уведомление в момент, когда пора выпить таблетку"
    override val channelAlarmName = "Напоминания со звуком будильника"
    override val channelAlarmDesc = "То же самое, но звук идёт как у будильника — " +
        "слышно даже в беззвучном режиме"
    override val channelVisitsName = "Визиты к врачу"
    override val channelTrackersName = "Опросы трекеров"
    override val channelTrackersDesc = "«Пора записать вес, настроение, сон» — обычная важность, без плашки поверх экрана."
    override val timeToTakeFallback = "Пора выпить таблетку"
    override val visitNotifTitle = "Приём у врача"

    override val widgetTitle = "День приёма"
    override val widgetEmpty = "Всё выпито"
    override val widgetNoPlan = "Нажмите «Подъём» в приложении"

    override fun pills(amount: Double, form: String): String {
        // Слово подбирается по форме выпуска: «3 капли», а не «капли · 3 таблетки».
        val words = when (form) {
            "Таблетка" -> Triple("таблетка", "таблетки", "таблеток")
            "Инъекция" -> Triple("инъекция", "инъекции", "инъекций")
            "Раствор" -> Triple("доза", "дозы", "доз")
            "Капли" -> Triple("капля", "капли", "капель")
            "Ингалятор" -> Triple("вдох", "вдоха", "вдохов")
            "Порошок" -> Triple("порция", "порции", "порций")
            "Свечи" -> Triple("свеча", "свечи", "свечей")
            else -> Triple("шт.", "шт.", "шт.")
        }
        if (amount % 1.0 != 0.0) return trimNumber(amount) + " " + words.second
        val n = amount.toInt()
        return n.toString() + " " + ruPlural(n, words.first, words.second, words.third)
    }

    override fun pillsShort(amount: Double) =
        (if (amount % 1.0 == 0.0) amount.toInt().toString() else amount.toString()) + " таб."

    override fun countdown(deltaMs: Long): String {
        val totalMinutes = deltaMs / 60_000
        if (totalMinutes in -1..0) return "сейчас"
        val late = totalMinutes < 0
        val minutes = abs(totalMinutes)
        val h = minutes / 60
        val m = minutes % 60
        val body = when {
            h > 0 && m > 0 -> "$h ч $m мин"
            h > 0 -> "$h ч"
            else -> "$m мин"
        }
        return if (late) "опоздание $body" else "через $body"
    }

    override fun duration(minutes: Int): String {
        val h = minutes / 60
        val m = minutes % 60
        return when {
            h > 0 && m > 0 -> "$h ч $m мин"
            h > 0 -> "$h ч"
            else -> "$m мин"
        }
    }

    override fun schedule(timesPerDay: Int, intervalMinutes: Int, everyNDays: Int, weekdays: List<Int>): String {
        val times = timesPerDay.toString() + " " + ruPlural(timesPerDay, "раз", "раза", "раз")
        val period = when {
            weekdays.isNotEmpty() -> "в день " + periodWords(1, weekdays)
            everyNDays <= 1 -> "в день"
            else -> "в $everyNDays " + ruPlural(everyNDays, "день", "дня", "дней")
        }
        val gap = if (timesPerDay > 1) ", каждые " + duration(intervalMinutes) else ""
        return "$times $period$gap"
    }
    override val periodWorkdays = "по будням"
    override val periodWeekend = "по выходным"
    override fun periodOnDays(days: String) = "по $days"
    override fun everyNDaysWords(n: Int) = "раз в $n " + ruPlural(n, "день", "дня", "дней")
    override val periodWeekdaysChip = "по дням недели"
    override val periodIntervalChip = "раз в N дней…"
    override val weekdaysEmpty = "Выберите хотя бы один день недели."
    override val otherChip = "другое…"
    override val durCustomChip = "свой срок…"
    override fun courseLabel(text: String) = "курс: $text"
    override fun notTodayPeriod(period: String) = "Сегодня не нужно — приём $period"

    override val todayWord = "Сегодня"
    override val yesterdayWord = "Вчера"

    override fun notesCount(n: Int) =
        "$n " + ruPlural(n, "заметка", "заметки", "заметок")
    override val confirmDeleteTitle = "Удалить?"
    override val stockLabel = "Остаток, штук"
    override fun visitsCount(n: Int) = "$n " + ruPlural(n, "визит", "визита", "визитов")
    override fun libraryCount(n: Int) = "$n " + ruPlural(n, "запись", "записи", "записей")
    override val stockHintEmpty = "Пусто — не считать."
    override val reportBtn = "Отчёт"
    override val overlayTitle = "Показывать поверх других приложений"
    override val overlayBody = "Android открывает экран будильника сам только при заблокированном экране. " +
        "С этим разрешением приложение откроет его и на разблокированном телефоне."
    override val overlayAllow = "Разрешить показ поверх"
    override val overlayOk = "Разрешение выдано"
    override val fsLockHint = "После нажатия заблокируйте экран — на разблокированном Android показывает обычное уведомление."
    override val stockSupport = "Каждый приём уменьшает остаток упаковки. Как только он " +
        "опустится до порога, придёт уведомление «Таблетки заканчиваются»."
    override fun stockLeft(n: String) = "осталось $n"
    override val lowStockTitle = "Таблетки заканчиваются"
    override fun lowStockBody(name: String, left: String) = "$name: осталось $left"
    override val privacyTitle = "Скрывать названия таблеток"
    override val privacyBody = "В уведомлении и на виджете будет просто «пора выпить таблетку», " +
        "без названия и комментария — на случай чужих глаз на экране."
    override val thresholdLabel = "Напоминать о покупке, когда остаток опустится до этого числа или ниже"
    override val wakeRemindCard = "Напоминание «Подъём»"
    override val wakeRemindBody = "Если к выбранному времени день не начат — придёт " +
        "уведомление с напоминанием нажать кнопку."
    override val wakeRemindTime = "Время напоминания"
    override val wakeRemindNotifTitle = "Проснулись?"
    override val wakeRemindNotifBody = "Нажмите «Подъём», чтобы построить " +
        "расписание таблеток на день."
    override val libraryTab = "Каталог"
    override val libraryEmptyTitle = "Каталог пуст"
    override val libraryEmptyBody = "Записывайте сюда лекарства: когда пили, на что влияли, " +
        "как переносились. При добавлении таблетки название можно взять отсюда."
    override val libraryFab = "Лекарство"
    override val newLibEntry = "Новое лекарство"
    override val editLibEntry = "Изменить запись"
    override val libNameLabel = "Название"
    override val libStartLabel = "Начало приёма"
    override val libEndLabel = "Конец приёма"
    override val libEndHint = "не указан — принимаю сейчас"
    override val libEffectLabel = "На что влияет"
    override val libFeelingLabel = "Самочувствие, побочные эффекты"
    override val fromLibraryHint = "Из каталога:"
    override val fsPermWarn = "Сначала выдайте разрешение на полноэкранные уведомления"

    override val tabTrackers = "Трекеры"
    override val trackerWeight = "Вес"
    override val trackerMood = "Настроение"
    override val trackerSleep = "Сон"
    override val trackerPressure = "Давление"
    override val pressureTemplateBody = "Верхнее и нижнее давление и пульс — три линии на одном графике, журнал по дням."
    override val systolicLabel = "Верхнее"
    override val diastolicLabel = "Нижнее"
    override val pulseLabel = "Пульс"
    override val pressureTableTitle = "Утро и вечер"
    override val pressureTableDate = "Дата"
    override val pressureTableMorning = "Утро (АД / ЧСС)"
    override val pressureTableEvening = "Вечер (АД / ЧСС)"
    override val pressureDayHint = "Утро с 06:00 до 17:59, вечер с 18:00 до 05:59. Повторные замеры усредняются за каждый период."
    override val pressureAverages = "Средние"
    override val pressureAllReadings = "Все замеры"
    override val pressureDivider = "Разделитель"
    override val pressureDividerLabel = "Подпись (необязательно)"
    override val pressureDividerExample = "Начало курса"
    override fun pressureDividerFrom(date: String) = "С $date"
    override fun pressureAddFor(date: String) = "Добавить замер за $date"
    override fun pressureNightDate(date: String) = "Вечер за $date"
    override val pressureAvgMorning = "Среднее за утро"
    override val pressureAvgEvening = "Среднее за вечер"
    override val newTracker = "Новый трекер"
    override val editTracker = "Настроить трекер"
    override val remindSwitch = "Напоминать уведомлением"
    override val addValue = "Записать"
    override val windowLabel = "Записей на графике"
    override val customWindowLabel = "Своё число"
    override val minLabel = "мин"
    override val maxLabel = "макс"
    override val avgLabel = "сред"
    override val logTitle = "Журнал записей"
    override val bmiTitle = "ИМТ"
    override fun bmiValue(v: String) = "ИМТ: $v"
    override val bmiTable = "Таблица ИМТ"
    override val bmiUnder = "Недовес"
    override val bmiNormal = "Норма"
    override val bmiPre = "Предожирение"
    override val bmiOb1 = "Ожирение I"
    override val bmiOb2 = "Ожирение II"
    override val bmiOb3 = "Ожирение III"
    override val bmiNeedHeight = "Укажите рост в настройках трекера, чтобы считать ИМТ."
    override val weightLabel = "Вес, кг"
    override val moodLabel = "Настроение"
    override val sleepQualityLabel = "Как спалось?"
    override val sleepWentLabel = "Начало сна"
    override val sleepWokeLabel = "Подъём"
    override fun sleptFor(d: String) = "Сон $d"
    override val awakeningsLabel = "Пробуждений за ночь"
    override val sleepTagsLabel = "Пометки"
    override val sleepTagPresets = listOf(
        "наушники", "маска", "раньше обычного", "позже обычного", "кофе", "алкоголь",
    )
    override val noteLabel = "Заметка"
    override fun trackerDoneToday(time: String) = "Сегодня записано в $time"
    override val trackerNotToday = "Сегодня данных нет"
    override fun lastEntryAgo(days: Long) = "последняя запись " + when {
        days <= 1L -> "вчера"
        else -> "$days " + ruPlural(days.toInt(), "день", "дня", "дней") + " назад"
    }
    override val neverRecorded = "записей ещё не было"
    override fun trackerNotifTitle(name: String) = "Пора записать: $name"
    override val trackerNotifBody = "Откройте приложение и внесите данные."
    override val miniPointsLabel = "Точек на мини-графике трекера"
    override val notEnoughData = "Мало данных для графика — нужно хотя бы две записи."

    override fun snoozeAction(n: Int) = "Отложить $n мин"
    override val quietTitle = "Тихие часы"
    override val quietBody = "Повторы напоминаний в это время не приходят — отложатся до конца " +
        "тихих часов. Первое напоминание о приёме приходит всегда."
    override val quietFrom = "С"
    override val quietTo = "До"
    override fun takeAllBtn(n: Int) = "Выпить всё, что пора ($n)"
    override fun snackTaken(name: String) = "«$name» — выпито"
    override fun snackSkipped(name: String) = "«$name» — пропущено"

    override val backupCard = "Экспорт и бэкап"
    override val backupCardSub = "Сохранить данные в файл или восстановить из него"
    override val backupTitle = "Экспорт и бэкап"
    override val exportJson = "Полный бэкап (JSON)"
    override val exportJsonBody = "Всё: лекарства, история приёмов, заметки, визиты, каталог, " +
        "трекеры. Из этого файла можно полностью восстановиться."
    override val exportCsvDoses = "История приёмов (CSV)"
    override val exportCsvTrackers = "Записи трекеров (CSV)"
    override val exportBackupBtn = "Сохранить бэкап"
    override val exportDosesBtn = "Сохранить историю приёмов"
    override val exportTrackersBtn = "Сохранить записи трекеров"
    override val importJson = "Восстановить из бэкапа"
    override val importBody = "Заменит ВСЕ текущие данные содержимым файла. Отменить нельзя."
    override val importDone = "Данные восстановлены"
    override val importError = "Не удалось прочитать файл"
    override val exportDone = "Файл сохранён"

    override val reportCard = "Отчёт для врача"
    override val reportCardSub = "Сводка за период: приёмы, вес, сон, настроение, заметки"
    override val reportTitle = "Отчёт для врача"
    override val periodLabel = "Период"
    override fun periodDays(n: Int) = "$n " + ruPlural(n, "день", "дня", "дней")
    override val reportShare = "Поделиться"
    override val repAdherence = "Дисциплина приёма"
    override val repPlanned = "запланировано"
    override val repTaken = "выпито"
    override val repSkipped = "пропущено"
    override val repMeds = "Таблетки"
    override val repNotes = "Заметки"
    override val repVisits = "Визиты к врачу"
    override val repNoData = "нет данных"

    override val corrTitle = "Корреляции"
    override val corrButton = "Корреляции"
    override val seriesSleepHours = "Сон, часы"
    override val seriesAdherence = "Дисциплина, %"
    override val corrNotEnough = "Мало пересекающихся дней — нужно хотя бы 3."

    override val photoPick = "Выбрать фото"
    override val photoRemove = "Убрать фото"

    override val openLibrary = "Открыть каталог"
    override val privacyCard = "Конфиденциальность"
    override val stockCard = "Остаток таблеток"
    override val repJournal = "Журнал приёмов по дням"
    override val repMissed = "не отмечено"
    override val repTrackers = "Трекеры"
    override fun visitOffsetLabel(minutes: Int): String = when {
        minutes % 1440 == 0 -> {
            val d = minutes / 1440
            if (d == 7) "За неделю" else "За $d " + ruPlural(d, "день", "дня", "дней")
        }
        minutes % 60 == 0 -> {
            val h = minutes / 60
            "За $h " + ruPlural(h, "час", "часа", "часов")
        }
        else -> "За $minutes мин"
    }
    override val addBtn = "Добавить"
    override val restoreConfirmTitle = "Восстановить из бэкапа?"
    override val restoreConfirmBody = "Все текущие таблетки, история, заметки, визиты, каталог, трекеры " +
        "и настройки приложения (язык, звук, повторы, тихие часы, вид главного экрана) будут удалены " +
        "и заменены содержимым файла. Отменить это нельзя."
    override val addTime = "Добавить время"
    override val createTracker = "Создать"
    override val weightTemplateBody = "Взвешивание по расписанию, график, ИМТ с цветовой шкалой."
    override val moodTemplateBody = "Оценка настроения смайликами, заметка к каждой записи."
    override val sleepTemplateBody = "Оценка сна, время лёг/встал, пробуждения, пометки."
    override val windowAll = "все"
    override val fsOpenNow = "Открыть экран будильника"
    override val tutorialCard = "Туториал"
    override val tutorialCardSub = "Показать вводный экран ещё раз"
    override val tutorialStart = "Начать"
    override val tutorialSkip = "Пропустить"
    override val tutorialSlides = listOf(
        "Всё начинается с кнопки «Подъём»" to
            "Расписание не привязано к часам. Утром нажмите кнопку — и все приёмы " +
            "отсчитаются от этого момента. Следующий приём считается от фактического " +
            "«Выпито», а не от плана.",
        "Таблетки" to
            "Мастер в три шага: что пьём, как принимать, курс. Итог кликабелен — строка ведёт к своему полю. " +
            "Долгое нажатие по карточке: дублировать, удалить, поменять порядок.",
        "Уведомления" to
            "Напоминание повторяется, пока не нажато «Выпито» или «Пропустить». «Отложить» есть и в шторке, " +
            "и на карточке. Пройдите чек-лист «Доставка уведомлений» — иначе система их заглушит.",
        "Заметки, врачи, каталог" to
            "Заметки о самочувствии с датой, визиты к врачу с напоминаниями заранее, " +
            "каталог лекарств — что пили, как переносилось, фото упаковки.",
        "Трекеры" to
            "Вес с ИМТ, настроение, сон, давление с пульсом — приложение спросит само в назначенное время. " +
            "Графики, статистика, корреляции между сериями.",
        "История и отчёт" to
            "Журнал по дням, тепловая карта дисциплины, отчёт для врача за период " +
            "(текст или PDF), бэкап всех данных в файл.",
        "Как можно планировать приём" to
            "Через промежуток — от кнопки «Подъём» и от фактического «Выпито». " +
            "По часам — фиксированное время, кнопку не ждут. " +
            "После другой таблетки, по необходимости — вручную. " +
            "Плюс «через N дней» и курс с автоокончанием.",
        "Что ещё внутри" to
            "Виджет на рабочий стол, повторы напоминаний и «Отложить», тихие часы, будильник во весь экран, " +
            "режим без названий в шторке, учёт остатка, выбор темы, архив снятых таблеток и два языка.",
        "День, сон и еда — по кнопкам" to
            "День идёт от «Подъём» и живёт до 18 часов, а не до полуночи. " +
            "Кнопка «Сон» наполняет трекер сна, «Еда» запускает приёмы «после еды».",
        "Схема дня и виджет" to
            "В карточке дня — цепочка «подъём → таблетки → еда → сон»; тап по кружку подсвечивает карточку. " +
            "Таблетка «после еды» ждёт кнопку «Еда». Виджет настраивается в «Настройки → Виджет».",
    )

    override val tipsButton = "Советы"
    override val tipsTitle = "Советы"
    override val tips = listOf(
        "Фотографируйте упаковку" to
            "Одно и то же действующее вещество у разных производителей — не одно и то же " +
            "лекарство. Дженерики отличаются вспомогательными веществами, чистотой субстанции " +
            "и качеством производства, поэтому переносимость и эффект могут быть другими. Если " +
            "препарат подошёл — покупайте именно его: фото упаковки в каталоге поможет не " +
            "перепутать в аптеке.",
        "Не меняйте дозу сами" to
            "Поле «дозировка» в приложении — справочное. Любое изменение дозы или отмена — " +
            "только с врачом. Отчёт за период из настроек удобно взять с собой на приём.",
        "Пейте по расписанию, а не «как вспомнится»" to
            "Кнопка «Подъём» строит день так, чтобы промежутки между приёмами были " +
            "ровными. Пропустили — не удваивайте следующую дозу, отметьте «Пропустить».",
        "Следите за запасом" to
            "Укажите, сколько таблеток осталось — приложение напомнит о покупке заранее, " +
            "порог настраивается.",
        "Выдайте разрешения один раз" to
            "Android любит усыплять приложения. Пройдите чек-лист «Доставка уведомлений» — " +
            "иначе напоминание может прийти с опозданием или не прийти вовсе.",
    )
    override val photoWhyHint = "Зачем фото: дженерики с тем же веществом могут переноситься " +
        "иначе — состав вспомогательных веществ и качество разные. Нашли подходящий препарат — " +
        "сфотографируйте упаковку, чтобы покупать именно его."
    override val appearanceCard = "Внешний вид"
    override val appearanceCardSub = "Главный экран, схема дня, мини-графики"
    override val homeModeLabel = "Карточки таблеток на главной"
    override val homeFull = "Полные"
    override val homeCompact = "Сокращённые"

    override val doseValueLabel = "Дозировка"
    override val doseUnits = listOf("мг", "мкг", "г", "мл", "МЕ", "%", "капель", "шт")
    override val otherUnit = "другое"
    override val customUnitLabel = "Своя единица"
    override val amountSection = "Штук за приём"
    override val doseSection = "Дозировка (для справки)"
    override val stockSection = "Остаток в упаковке"
    override val earlyTitle = "Ещё рано"
    override fun earlyBody(time: String, left: String) = "Этот приём запланирован на $time (через $left). Отметить как выпитый сейчас? Следующий приём отсчитается от этого момента."
    override val earlyConfirm = "Всё равно принять"
    override val scheduleSection = "Когда напоминать"
    override val scheduleBody = "По промежутку — приёмы отсчитываются от кнопки «Подъём» и от фактического «Выпито», " +
        "следующий через выбранный промежуток. По часам — приёмы стоят на выбранных временах и не ждут кнопку."
    override val modeWake = "От подъёма"
    override val modeClock = "В точное время"
    override val clockTimesTitle = "Времена приёма"
    override val clockTimesHint = "Нажмите на время, чтобы изменить."
    override val byClockShort = "по часам"
    override val visitCustomAdd = "Добавить своё время"
    override val visitCustomTitle = "За сколько до визита"
    override val daysField = "Дней"
    override val hoursField = "Часов"
    override val snoozeOptionsTitle = "Кнопки «Отложить»"
    override val snoozeOptionsBody = "Выбранные варианты появятся кнопками на полноэкранном напоминании. Первый из них — кнопка в обычном уведомлении."
    override val later = "Позже"
    override val dayDoneTitle = "Все приёмы отмечены"
    override val dayDoneBody = "На сегодня всё. Когда проснётесь — нажмите «Подъём», и день начнётся заново."
    override val dayDoneHome = "Все приёмы на сегодня отмечены."
    override val newDayBtn = "Начать новый день"
    override val resetDayTitle = "Начать день заново?"
    override val resetDayBody = "Ожидающие приёмы перепланируются от текущего момента. Уже отмеченные останутся в истории. " +
        "Пригодится, если цикл дня получился коротким и пора пить снова."
    override val resetDayConfirm = "Начать заново"
    override val bedtimeBtn = "Сон"
    override fun bedtimeSaved(time: String) = "Записано: сон с $time"
    override val mealBtn = "Еда"
    override fun mealSaved(time: String) = "Записано: еда в $time"
    override val sleepWakeQuality = "Как проснулись"
    override val sleepRateBtn = "Оценить"
    override val sleepAutoBadge = "по кнопкам"
    override val sleepAdviceTitle = "Когда лучше ложиться"
    override fun sleepAdvice(bed: String, wake: String, duration: String) =
        "По ночам, которые вы оценили выше среднего: ложиться около $bed, вставать около $wake, спать примерно $duration."
    override fun sleepAdviceNeedMore(n: Int) =
        "Для объективной подсказки нужно ещё хотя бы " + ruPlural(n, "$n ночь", "$n ночи", "$n ночей") +
            " со временем сна и оценкой."
    override val sleepRateTitle = "Как спалось?"
    override val askSleepTitle = "Спрашивать про сон при пробуждении"
    override val askSleepBody = "Если вы нажали «Сон», то по кнопке «Подъём» появится запись сна и просьба оценить его."
    override val mealSectionBody = "Приём ждёт кнопку «Еда» на главном экране: напоминание придёт через выбранное время после неё. " +
        "В расчётное время без отметки придёт мягкое напоминание «Поели? Нажмите «Еда»», а через 3 часа — обычное."
    override val apartSection = "Разносить с другими таблетками"
    override val apartSectionBody = "Приём отодвинется, если рядом по времени выпита другая таблетка."
    override val apartNo = "Неважно"
    override fun apartFor(duration: String) = "не ближе $duration"
    override val corrInfoTitle = "Как читать графики и пары"
    override val corrInfoBody = "На графике каждая серия нормирована по своему диапазону: сравнивать нужно форму линий, а не высоту.\n\n" +
        "Числа под графиком — коэффициент корреляции Пирсона (r) для пары серий по дням, где есть обе величины.\n\n" +
        "• r близко к +1 — растут вместе;\n" +
        "• r близко к −1 — одно растёт, другое падает;\n" +
        "• около 0 — связи не видно.\n\n" +
        "Грубо: |r| до 0,3 — слабо, 0,3–0,7 — средне, выше 0,7 — сильно. «—» значит, что общих дней меньше трёх.\n\n" +
        "Корреляция не доказывает причину: совпадение может объясняться третьим фактором или случайностью. " +
        "Это подсказка для наблюдения и разговора с врачом, а не вывод."
    override fun durationLabelShort(days: Int) = "курс " + ruPlural(days, "$days день", "$days дня", "$days дней")
    override val formSection = "Форма выпуска"
    override val commentSection = "Заметка о приёме"
    override val firstDoseSection = "Первый приём"
    override val apartPickLabel = "С какими таблетками разносить"
    override val apartAny = "С любыми"
    override val mealCustom = "Своё…"
    override val mealCustomTitle = "Своё время"
    override fun mealAfterShort(duration: String) = "через $duration после еды"
    override fun mealBeforeShort(duration: String) = "за $duration до еды"
    override val mealAfterNow = "сразу после еды"
    override val mealBeforeNow = "перед самой едой"
    override fun mealCalories(kcal: Int) = "еда от $kcal ккал"
    override val mealCaloriesLabel = "Минимум калорий в еде"
    override val mealCaloriesHint = "Необязательно: если препарат нужно пить после плотной еды."
    override val waitsMealShort = "ждёт «Еда»"
    override val timelineTitle = "Схема дня на главной"
    override val timelineBody = "Цепочка «подъём → таблетки → еда → сон» отдельной карточкой под карточкой дня."
    override val widgetStyleTitle = "Виджет"
    override val widgetStyleBody = "Цвет и прозрачность фона, цвет текста на рабочем столе; изменения видны сразу."
    override val widgetColorNames = listOf(
        "Бирюзовый", "Тёмно-бирюзовый", "Зелёный", "Оливковый", "Синий", "Индиго", "Фиолетовый", "Малиновый",
        "Красный", "Оранжевый", "Жёлтый", "Коричневый", "Серо-синий", "Графит", "Молочный", "Белый",
    )
    override fun widgetTransparency(percent: Int) = "Прозрачность фона: $percent %"
    override val widgetTextTitle = "Цвет текста"
    override val widgetTextLight = "Светлый"
    override val widgetTextDark = "Тёмный"
    override val trackerRemindSection = "Напоминания"
    override val trackerTimesSection = "Когда спрашивать"
    override val trackerPresetsLabel = "Добавить быстро"
    override val trackerAddOwnTime = "Своё время"
    override val trackerBodySection = "Параметры тела"
    override val trackerNoTimes = "Времена не выбраны — напоминаний не будет."
    override val chartPointsLabel = "Точек"
    override val reportPeriodSection = "Период"
    override val reportSectionsTitle = "Что включить"
    override val reportExportTitle = "Сохранить и отправить"
    override val reportPreviewTitle = "Предпросмотр"
    override fun fsCloseIn(duration: String) = "Закрыть — напомнит через $duration"
    override val fsCloseNoRepeat = "Закрыть — повторов нет, напоминания не будет"
    override val changelogTitle = "Что нового"
    override val versionUnreleased = "в разработке"

    override fun bedtimeShort(time: String) = "Сон с $time"
    override val newDayConfirmTitle = "Начать новый день?"
    override val newDayConfirmBody = "Текущий день закроется, а приёмы будут назначены заново от этого момента. " +
        "Уже отмеченные приёмы останутся в истории. Делайте это, только если действительно начали новый цикл — " +
        "иначе таблетки сместятся."
    override val recommendBtn = "Рекомендации"
    override val recommendTitle = "Как выбрать промежуток"
    override val recommendBody = "Это только ориентир, а не назначение: 2 приёма — примерно 12 часов, 3 — 8 часов, " +
        "4 — 5 часов, больше — равномерно по времени бодрствования.\n\n" +
        "Если врач назначил другую схему — следуйте назначению врача, а не подсказке приложения."
    override val chartStyleTitle = "Вид графиков"
    override val chartStyleBody = "Сглаженная линия читается легче, ломаная точнее показывает отдельные замеры."
    override val chartSmooth = "Сглаженный"
    override val chartSharp = "Ломаный"
    override val corrReportSection = "Связи между показателями"
    override val overlayMissing = "Разрешение не выдано — экран будильника не откроется на разблокированном телефоне"
    override val heightSubsection = "Рост"
    override val visitsCalendarHint = "Точка под числом — в этот день есть визит"

    override val periodDaysLabel = "Сколько дней"
    override val periodCustomBtn = "Свой период…"
    override fun periodCustomSet(period: String) = "Свой период: $period — изменить"
    override val mealImmediately = "Сразу"
    override val wakeRatingLine = "Пробуждение"
    override val sleepShortTitle = "Совсем мало сна"
    override fun sleepShortBody(duration: String) = "С момента «Сон» прошло всего $duration. " +
        "Взрослому нужно 7–9 часов: короткий сон бьёт по вниманию, настроению и давлению. " +
        "Начать новый день всё равно?"
    override val sleepShortConfirm = "Всё равно начать день"
    override val importFromHistoryTitle = "Подтянуть данные из истории?"
    override fun importFromHistoryBody(n: Int) = "В истории есть " + ruPlural(n, "$n ночь", "$n ночи", "$n ночей") +
        " с отметками «Сон» и «Подъём». Их можно сразу перенести в трекер — оценку поставите позже."
    override val importBtn = "Перенести"
    override val heightFieldLabel = "Сантиметров"
    override val journalFilters = "Показывать"
    override val filterDoses = "Приёмы"
    override val filterMeals = "Еда"
    override val filterSleep = "Сон"
    override val eventWokeUp = "Подъём"
    override val eventBed = "Сон"
    override val eventMeal = "Еда"
    override val pickWidgetTitle = "Какой виджет добавить?"
    override val widgetNarrowName = "Компактный"
    override val widgetWideName = "С кнопкой «Выпито»"
    override val apartConflictHint = "Связанная таблетка исключена: её промежуток задаётся полем «Через сколько после неё»."

    override val homeActionsTitle = "Кнопки на главном экране"
    override val homeActionsBody = "Блок «Отчёт · Советы · Туториал» в самом низу главного экрана. Кнопки «Сон» и «Еда» внизу остаются всегда."
    override val quickSaveBtn = "Сохранить"
    override val quickSaveTitle = "Сохранить так?"
    override val quickSaveBody = "Остальное можно настроить позже. На главном экране карточка будет выглядеть так:"
    override val quickSaveMore = "Настроить подробнее"
    override val photoPromptTitle = "Добавить фото упаковки?"
    override val photoPromptBody = "Дженерики разных производителей отличаются, и фото помогает не перепутать в аптеке. " +
        "Это можно сделать и позже: «Записи» → «Каталог» → карточка лекарства."
    override val photoPromptAdd = "Добавить фото"
    override val duplicateBtn = "Дублировать"
    override val copySuffix = "копия"
    override val quickMoodTitle = "Как настроение?"
    override val savedShort = "Записано"
    override fun groupNotifTitle(n: Int) = ruPlural(n, "$n таблетка", "$n таблетки", "$n таблеток")
    override val takeAllAction = "Принять все"
    override val widgetTake = "Выпито"
    override fun stockUntil(date: String) = "хватит до $date"
    override val streakTitle = "Без пропусков"
    override fun streakDays(n: Int) = ruPlural(n, "$n день", "$n дня", "$n дней")
    override val adherenceTitle = "Дисциплина по таблеткам"
    override val searchHint = "Поиск"
    override val noteTagsLabel = "Теги через запятую"
    override val noteMedLabel = "О какой таблетке"
    override val noteMedNone = "Общая"
    override val lockTitle = "Вход по отпечатку или коду"
    override val lockBody = "Спрашивать отпечаток или код устройства при каждом открытии приложения."
    override val lockPrompt = "Разблокируйте, чтобы открыть приложение"
    override val lockUnlock = "Разблокировать"
    override val lockUnavailable = "На устройстве не настроены отпечаток или код блокировки"

    override val corrPairsTitle = "Пары"

    override fun snoozeFor(minutes: String) = "Отложить на $minutes"

    override fun versionLabel(v: String) = "День приёма · версия $v"
    override val toToday = "К сегодняшней дате"
    override val intervalSection = "Промежуток между приёмами"
    override val groupToday = "Сегодня"
    override val groupYesterday = "Вчера"
    override val groupWeek = "Последние 7 дней"
    override val groupMonth = "Последние 30 дней"
    override val groupOlder = "Давно"
    override val tutorialBtn = "Туториал"
    override val stockThresholdTitle = "Когда напоминать о покупке"
    override fun thresholdFieldHint(min: Int, max: Int) = "Порог в штуках, от $min до $max"
    override val windowOther = "другое…"
    override val sleepTimesSwitch = "Указать время отбоя и подъёма"
    override val corrPick = "Что рисовать на графике"
    override val noEntriesYet = "Записей пока нет — нажмите «Записать»."
    override val repSchedule = "схема"
    // ---- Добавлено ревью 1.2 ----
    override val mealNotMarked = "еда не отмечена"
    override fun setClosedPartial(taken: Int, total: Int) = "Приёмы отмечены · выпито $taken из $total"
    override val deletedPill = "удалённая таблетка"
    override val notTodayShort = "не сегодня"
    override val waitingWakeShort = "ждёт «Подъём»"
    override fun waitsForShort(name: String) = "после «$name»"
    override val allDoneShort = "выпито"
    override val weightStepMinus = "−0,1"
    override val weightStepPlus = "+0,1"
    override val goodNight = "Спокойной ночи"
    override fun sleepSince(time: String) = "Сон с $time — нажмите «Подъём», когда проснётесь."
    override fun snackTakenAll(n: Int) = "Выпито: " + ruPlural(n, "$n приём", "$n приёма", "$n приёмов")
    override val timelineMeal = "Еда"
    override val timelineBed = "Сон"
    override fun courseEnds(date: String) = "Курс закончится $date"
    override val courseRestart = "Курс уже закончился — отсчёт начнётся с сегодня."
    override val nextDayMark = "(завтра)"
    override val dayOverflowWarn = "Последний приём выйдет за пределы дня — уменьшите смещение или промежуток."
    override val discardTitle = "Закрыть без сохранения?"
    override val discardBody = "Введённое не сохранится."
    override val finishCourseBody = "Таблетка уйдёт с главного экрана, сегодняшние ожидающие приёмы удалятся. " +
        "Несохранённые изменения мастера пропадут."
    override val removeTime = "Убрать время"
    override val intervalInvalid = "Укажите промежуток — не меньше 5 минут"
    override val linkParentGone = "Связанная таблетка удалена — приём теперь отсчитывается от подъёма."
    override val mealBeforeBody = "Только подсказка на карточке и в уведомлении — время напоминания не меняет."
    override val mealBeforeNowPick = "Перед самой едой"
    override fun moreInLibrary(n: Int) = "ещё $n в каталоге"
    override val offsetNow = "Сразу"
    override fun rangeHint(min: Int, max: Int) = "От $min до $max"
    override val amountInvalid = "Укажите количество"
    override val widgetNothingPlanned = "На сегодня приёмов нет"
    override val widgetAllMarked = "Все приёмы отмечены"
    override fun widgetProgress(taken: Int, total: Int) = "Выпито $taken из $total"
    override fun widgetTakeDesc(line: String) = "Выпито: $line"
    override val widgetPreviewLine1 = "08:00  Витамин D · 1 таблетка"
    override val widgetPreviewLine2 = "12:00  Магний B6 · 2 таблетки"
    override val widgetColorTitle = "Цвет фона"
    override val homeSectionTitle = "Главный экран"
    override fun stockCardSub(n: Int) = "Напоминать о покупке, когда осталось $n или меньше"
    override val privacyOnSub = "Названия скрыты в уведомлениях и на виджете"
    override val privacyOffSub = "Названия видны в уведомлениях и на виджете"
    override val stepAutostartBody = "Приложение не может проверить это само — сверьтесь с подсказкой для вашего телефона."
    override val allAllowedDndOptional = "Всё обязательное разрешено. «Не беспокоить» — по желанию, если пользуетесь этим режимом."
    override fun soundCurrent(name: String) = "Сейчас: $name"
    override val soundDefault = "Стандартный будильник"
    override val soundSaved = "Мелодия сохранена"
    override val exportError = "Не удалось сохранить файл"
    override val importTooNew = "Файл создан более новой версией приложения"
    override val visitOffsetRemovedMsg = "Своё время удалено"
    override val skipAllAction = "Пропустить все"
    override fun fsCloseAt(time: String) = "Закрыть — напомнит в $time"
    override val untitledNote = "Без названия"
    override val searchNothingFound = "Ничего не найдено"
    override val corrConstant = "Один из показателей не менялся — связь посчитать нельзя."
    override val libEndBeforeStart = "Конец раньше начала"
    override val libStartShort = "Начало"
    override val libEndShort = "Конец"
    override fun noteAboutMed(name: String) = "Таблетка: $name"

    override fun mealPromptTitle(name: String) = "«$name» ждёт «Еда»"
    override val mealPromptTitleFallback = "Приём ждёт «Еда»"
    override fun mealPromptBody(relation: String) = "Поели? Нажмите «Еда» — приём $relation. Без отметки напомним через 3 часа."
    override fun snoozedUntilShort(time: String) = "отложено до $time"
    override val snoozeBtn = "Отложить"
    override val reorderBtn = "Порядок таблеток…"
    override val reorderTitle = "Порядок таблеток"
    override val moveUp = "Выше"
    override val moveDown = "Ниже"
    override val streakStartToday = "Сегодня отличный день, чтобы начать серию без пропусков."
    override val visitPlaceLabel = "Адрес или кабинет"
    override val visitPlacePlaceholder = "ул. Ленина 5, каб. 12"
    override val visitRemindTitle = "Напомнить о визите"
    override val visitRemindBody = "Сроки общие для всех визитов — задаются в настройках."
    override val visitRemindNone = "Все выбранные сроки уже прошли — напоминаний не будет. Добавьте более короткий срок."
    override fun visitRemindAt(moments: String) = "Напомним: $moments"
    override val visitRemindChange = "Изменить сроки"
    override val noteTitlePlaceholder = "Например: тошнота после утренней таблетки"
    override val noteBodyPlaceholder = "Что случилось, как себя чувствуете, что спросить у врача"
    override val noteMoreBtn = "Ещё: описание, теги, таблетка"
    override val widgetPreviewLight = "Светлые обои"
    override val widgetPreviewDark = "Тёмные обои"
    override val widgetPreviewSample = "Пример содержимого: реальные приёмы появятся, когда день начат."
    override val widgetTextHint = "При выборе цвета фона текст подбирается сам; здесь его можно переключить под свои обои."
    override val editHistoryBtn = "Изменить историю"
    override val editHistoryTitle = "Изменить прошлый день?"
    override val editHistoryBody = "Отметки за этот день уже в истории и в отчёте для врача. Исправляйте только ошибочные записи."
    override val editHistoryConfirm = "Изменить"
    override val legendAll = "Всё выпито"
    override val legendPartial = "Частично"
    override val legendMissed = "Пропуск"
    override val legendToday = "Сегодня"
    override val legendNone = "Нет приёмов"
    override val openJournalBtn = "В журнал"
    override val stepWhatQ = "Что пьём?"
    override val stepWhatBody = "Название, форма выпуска и дозировка — так таблетка выглядит на карточке."
    override val stepHowQ = "Как и сколько принимать?"
    override val stepHowBody = "Штук за приём, расписание и связь с едой. Или «по необходимости» — без расписания."
    override val stepCourseQ = "Курс и контроль"
    override val stepCourseBody = "Длительность курса, остаток в упаковке и личная заметка. Проверьте карточку и нажмите «Готово»."
    override val mealSection = "Связь с едой"
    override val mealModeNone = "Неважно"
    override val mealModeBefore = "До еды"
    override val mealModeWith = "Во время"
    override val mealModeAfter = "После еды"
    override val mealWith = "во время еды"
    override val summaryTapHint = "Нажмите на карточку или на метку, чтобы изменить."
    override val advancedSpoiler = "Дополнительные параметры расписания"
    override val advancedSpoilerSub = "после другой таблетки, разнос с другими лекарствами, отсчёт от подъёма"
    override val customOffsetChip = "Своё время…"
    override val cardPreviewTitle = "Так будет выглядеть карточка"
    override val previewWakeNote = "при подъёме в 8:00"
    override val reportEmptyHidden = "Разделы без данных в файл и в отправку не попадают."
    override val stepDown = "Меньше"
    override val stepUp = "Больше"
    override val duplicateTitle = "Такая таблетка уже есть"
    override fun duplicateBody(name: String) = "«$name» уже в расписании. Добавить ещё одну — например, с другим расписанием?"
    override val duplicateAdd = "Всё равно добавить"
    override val duplicateHint = "Уже есть в расписании"
    override val longPressBody = "Что сделать с таблеткой?"
    override val importNotBackup = "Это не файл резервной копии приложения — данные не тронуты"
    override val bedtimeConfirmTitle = "Закончить день?"
    override fun bedtimeConfirmBody(n: Int) =
        "Неотмеченных приёмов: $n. Они будут сняты с сегодняшнего дня и не попадут в историю. " +
            "Отметьте их, если уже выпили."
    override val bedtimeConfirmBtn = "Закончить день"
    override val lockErrorHint = "Если отпечаток или код устройства недоступны, отключите замок на другом " +
        "устройстве с восстановленной копией или обратитесь к резервной копии данных."
    override val lockRetry = "Повторить"
    override val defaultGroupName = "Мои таблетки"
    override val repNoIntakes = "за период приёмов не было"
    override val fixIt = "Исправить"
    override fun heatCellDesc(taken: Int, planned: Int) = "выпито $taken из $planned"
    override val spoilerOpen = "развёрнуто"
    override val spoilerClosed = "свёрнуто"
    override val timelineStateTaken = "выпито"
    override val timelineStateDue = "пора"
    override val timelineStateOverdue = "опоздание"
    override val timelineStateSkipped = "пропущено"
    override val timelineStatePending = "впереди"
    override fun setClosedPartialShort(taken: Int, total: Int) = "выпито $taken из $total"
    override val photoDesc = "Фото упаковки"
    override val noteDeleted = "Заметка удалена"
    override val visitDeleted = "Визит удалён"
    override val entryDeleted = "Запись каталога удалена"
    override val mealDeleted = "Отметка «Еда» убрана"
    override val trackerEntryDeleted = "Запись удалена"
    override val copyCreated = "Создана копия"
    override fun courseLeft(days: Int) = when {
        days <= 0 -> "курс закончился"
        days == 1 -> "курс: последний день"
        else -> "курс: ещё " + ruPlural(days, "день", "дня", "дней")
    }
    override fun missedIntakes(count: Int, time: String) =
        if (count == 1) "Пропущен приём на $time" else "Пропущено приёмов: $count, первый на $time"
    override fun andMore(n: Int) = "и ещё $n"
    override fun dueNowLine(n: Int) = "Пора выпить: " + ruPlural(n, "приём", "приёма", "приёмов")
    override fun nextIntakeLine(time: String) = "Ближайший приём в $time"
    override val allDoneForToday = "На сегодня всё отмечено"
    override fun skippedAllTitle(n: Int) = "Пропущено приёмов: $n"
    override val skippedAllBody = "Если нажали случайно — верните их одним касанием."
    override val wakeAction = "Подъём"
    override fun plannedAtShort(time: String) = "на $time"
    override val widgetOpen = "Открыть"
    override val intervalNotSet = "промежуток не задан"
    override fun savedMed(name: String) = "Сохранено: $name"
    override val stepShortWhat = "что"
    override val stepShortHow = "как"
    override val stepShortCourse = "курс"
    override val hiddenByFilter = "Скрыто фильтром — включите нужное в меню справа."
    override val legendDotTaken = "точка: выпито"
    override val legendDotMissed = "точка: пропущено"
    override val legendDotAhead = "точка: впереди"
    override val legendFuture = "бледный — день ещё не наступил"
    override val kgShort = "кг"
    override val photoCamera = "Снимок"
    override val snoozeRowLabel = "Отложить на"
    override val setGroupReminders = "Напоминания"
    override val setGroupPills = "Таблетки"
    override val setGroupData = "Данные"
    override val setGroupApp = "Приложение"
    override val repeatsCardMore = "тихие часы, «Отложить», подъём"
    override val tipsCard = "Советы"
    override val tipsCardSub = "Как удобнее пользоваться приложением"
    override val changelogCard = "Что нового"
    override val changelogCardSub = "История версий приложения"
    override val changelogShowAll = "Показать все версии"
    override val updatesCard = "Обновления"
    override fun updatesCardSub(auto: Boolean) = if (auto) "Проверять новую версию раз в день" else "Автопроверка выключена"
    override val updateAutoTitle = "Проверять обновления"
    override val updateAutoBody = "Раз в сутки в фоне приложение спрашивает GitHub о новой версии и присылает тихое уведомление. Выключено — нет ни фоновых проверок, ни запросов в сеть."
    override val updateCheckNow = "Проверить сейчас"
    override val updateChecking = "Проверяем…"
    override fun updateUpToDate(version: String) = "Установлена последняя версия $version"
    override fun updateAvailable(version: String) = "Доступна версия $version"
    override val updateInstall = "Обновить"
    override fun updateDownloading(percent: Int) = "Скачиваем… $percent %"
    override val updateInstalling = "Устанавливаем…"
    override fun updateFailed(message: String) = "Не получилось: $message"
    override val updateNotifBody = "Нажмите, чтобы посмотреть изменения и обновиться"
    override val channelUpdatesName = "Обновления"
    override val channelUpdatesDesc = "Новая версия приложения на GitHub"
    override val archiveCard = "Архив таблеток"
    override val archiveCardSub = "Снятые с расписания: вернуть или удалить"
    override val archiveEmpty = "Архив пуст. Сюда попадают таблетки, у которых закончился курс, и те, что вы сняли с расписания."
    override val archiveRestore = "Вернуть в расписание"
    override val archivePurge = "Удалить навсегда"
    override val archiveRestored = "Таблетка снова в расписании"
    override val archivePurgeConfirm = "Запись о таблетке будет удалена. История приёмов останется."
    override val archiveRestoreHint = "Курс начнётся заново с сегодняшнего дня."
    override val themeSection = "Тема"
    override val themeSystem = "Как в системе"
    override val themeLight = "Светлая"
    override val themeDark = "Тёмная"
    override val notifySection = "Какие уведомления присылать"
    override val notifyLowStockTitle = "Таблетки заканчиваются"
    override val notifyCourseDoneTitle = "Курс закончился"
    override val notifyDayDoneTitle = "Все приёмы дня отмечены"
    override val showDiag = "Показать данные о телефоне"
    override val photoClose = "Закрыть фото"
    override val cameraMissing = "Камера недоступна"
    override val bmiSetHeight = "Указать рост"
    override val mealWithBody = "Приём ждёт кнопку «Еда» и напомнит сразу после неё."
    override val bedtimeConfirmBodyEmpty = "День закроется: кнопки «Еда» и «Сон» уйдут до следующего «Подъёма». Вернуть можно сразу после."
    override fun stockEnough(amount: String) = "осталось $amount — хватит до конца курса"
    override val courseDoneTitle = "Курс закончился"
    override fun courseDoneBody(name: String) =
        "$name: курс завершён, таблетка убрана в архив. История приёмов сохранена; " +
            "чтобы продолжить, задайте новый курс в карточке таблетки."
    override val courseDoneBodyPrivate = "Курс одной таблетки завершён, она убрана в архив."
    override val snoozeAtLeastOne = "Хотя бы один вариант должен остаться."
    override val blockName = "Без названия сохранить нельзя"
    override val blockAmount = "Укажите, сколько штук за приём"
    override val blockTimes = "Сколько раз в день — от 1 до 24"
    override val blockInterval = "Промежуток между приёмами слишком мал"
    override val blockWeekdays = "Выберите хотя бы один день недели"
    override val blockPeriod = "Частота приёма — от 1 до 365 дней"
    override val lockCheckFailed = "Проверка входа недоступна — замок не изменён"
    override val systemScreenMissing = "Этот телефон не открывает нужный системный экран. Найдите разрешение вручную в настройках Android."
    override val lowStockPrivate = "Таблетки заканчиваются"
    override val widgetPrivateName = "Приём"
    override val repFilterSection = "Таблетки в отчёте"
    override val repFilterGuide = "По умолчанию в отчёт идут все таблетки. Снимите галочки с тех, что не относятся " +
        "к этому врачу: они не попадут ни в списки, ни в процент дисциплины. Набор можно сохранить под именем " +
        "врача — «Кардиолог», «Эндокринолог» — и в следующий раз выбрать одним нажатием."
    override fun repFilterCount(n: Int, total: Int) = "Выбрано $n из $total"
    override val repFilterAll = "Все"
    override val repFilterNone = "Снять все"
    override val repFilterEmpty = "Не выбрано ни одной таблетки — разделы о приёмах будут пустыми."
    override val repArchivedMark = "архив"
    override val repPresetsTitle = "Наборы для врача"
    override val repPresetSave = "Сохранить выбор как набор…"
    override val repPresetNameLabel = "Врач или специальность"
    override val repPresetSaved = "Набор сохранён"
    override val repPresetRemoved = "Набор удалён"
    override val repPresetReplace = "Набор с таким именем будет перезаписан."
    override val courseSpoiler = "Ограничить курс по дням…"
}

object EN : S {
    override val locale: Locale = Locale.ENGLISH

    override val back = "Back"
    override val closeNoSave = "Close without saving"
    override val save = "Save"
    override val cancel = "Cancel"
    override val done = "Done"
    override val delete = "Delete"
    override val edit = "Edit"
    override val next = "Next"
    override val undo = "Undo"

    override val tabPills = "Home"
    override val tabHistory = "History"
    override val tabNotes = "Records"
    override val tabSettings = "Settings"

    override val goodMorning = "Good morning"
    override val wakeIntro = "Today's schedule isn't built yet. Tap when you wake up — " +
        "every intake will be counted from that moment."
    override val iWokeUp = "I woke up"
    override fun wokeAt(time: String) = "Woke up at $time"
    override val emptyTitle = "Nothing here yet"
    override val emptyBody = "Add your first pill with the button below."
    override val deliveryWarnTitle = "Reminders may not arrive"
    override val deliveryWarnBody = "Some permissions are missing. Tap to fix."
    override val asNeededShort = "as needed"
    override fun takenTodayCount(n: Int) = "Taken today: $n"
    override val takeNow = "Take now"
    override val waitingWake = "Waiting for the \"I woke up\" button"
    override fun allDone(taken: Int, total: Int) = "All done for today · $taken of $total"
    override fun intakeOf(n: Int, total: Int) = "Intake $n of $total"
    override val took = "Taken"
    override val skip = "Skip"
    override val pillFab = "Pill"
    override fun waitsFor(name: String) = "Waiting for \"$name\""
    override fun afterMed(name: String, delay: String) = "$delay after \"$name\""
    override fun perIntake(amount: String) = "$amount per intake"

    override val newPill = "New pill"
    override val editPill = "Edit"
    override val finishCourseNow = "Finish the course now"
    override val nameLabel = "Name"
    override val namePlaceholder = "Magnesium B6"
    override val nameFieldHint = "The name is shown on the card and in the notification"
    override val formQ = "Dosage form"
    override val otherForm = "Other"
    override val customFormLabel = "Custom form"
    override val customFormPlaceholder = "patch"
    override val commentLabel = "Intake note"
    override val commentPlaceholder = "Wash down with a full glass of water"
    override val commentHint = "A personal note: what to wash it down with, where to inject, " +
        "\"not together with calcium\". Food relation is a separate setting. Can be left empty."
    override val amountLabel = "Amount"
    override val doseInfoSupport = "Shown on the card so the strength is not mixed up."
    override val asNeededTitle = "As needed"
    override val asNeededBody = "No schedule or reminders — the main screen will show a button " +
        "that simply records an intake."
    override val perDaySection = "Times per day"
    override val otherNumber = "Other number"
    override val everyNSection = "Which days"
    override val everyDayChip = "every day"
    override val everyOtherDayChip = "every other day"
    override val otherPeriodLabel = "Every how many days"
    override fun scheduleResult(text: String) = "Result: $text"
    override val durationQ = "How long is the course?"
    override val durationBody = "When the course ends it is archived automatically: the pill leaves the home screen, " +
        "the intake history stays. Counted from the first day."
    override val durUnlimited = "unlimited"
    override val durWeek = "a week"
    override val dur2Weeks = "2 weeks"
    override val durMonth = "a month"
    override val durationLabel = "Course days"
    override val durationNote = "You can also finish the course early — button below."
    override val intervalBodyMulti = "How long after the previous intake to take the next one. " +
        "Counted from the moment you tapped \"Taken\", not from the plan."
    override val hoursLabel = "hours"
    override val minutesLabel = "minutes"
    override val firstDoseBody = "What to count the first intake from: the \"I woke up\" button " +
        "or another pill. That's how morning pills are separated: one right away, " +
        "another 2 hours after the first."
    override val fromWake = "From waking up"
    override val afterOtherPill = "After another pill"
    override val linkPickLabel = "After which pill"
    override val linkDelayLabel = "How long after it"
    override val linkNoMeds = "Nothing to link to yet — add another pill first."
    override val offsetDay = "+6 h from wake-up"
    override val offsetEvening = "+12 h from wake-up"
    override val offsetCaption = "How long after waking up"
    override fun summaryPreview(times: String) = "If you wake up at 8:00, intakes land on $times"
    override val forms = listOf("Pill", "Injection", "Solution", "Drops", "Inhaler", "Powder", "Suppository")

    override val tabJournal = "Journal"
    override val tabCalendar = "Calendar"
    override val noIntakes = "No intakes on this day."
    override fun takenAt(time: String) = "Taken at $time"
    override fun skippedAt(time: String) = "Skipped at $time"
    override fun plannedAt(time: String) = "Planned for $time"
    override fun planLabel(time: String) = "plan $time"
    override val monthNames = listOf(
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December",
    )
    override val weekPrev = "Previous week"
    override val weekNext = "Next week"

    override val notesTab2 = "Notes"
    override val visitsTab2 = "Visits"
    override val notesEmptyTitle = "No notes yet"
    override val notesEmptyBody = "How you feel, side effects, questions for the doctor — all here."
    override val noteFab = "Note"
    override val visitFab = "Visit"
    override val newNote = "New note"
    override val editNote = "Edit note"
    override val noteDescBody = "Shown in the list under the title. Optional."
    override val noteDescLabel = "Description"
    override val noteBodyLabel = "Text"
    override val timeDialogTitle = "Time"
    override val visitsEmptyTitle = "No visits yet"
    override val visitsEmptyBody = "Add a doctor's appointment — the app will remind you in advance."
    override val upcomingVisits = "Upcoming"
    override val pastVisits = "Past"
    override val newVisit = "New visit"
    override val editVisit = "Edit visit"
    override val visitTitleLabel = "Doctor or clinic"
    override val visitTitlePlaceholder = "Dr. Smith"
    override val visitCommentLabel = "Comment"

    override val settingsTitle = "Settings"
    override val repeatsCard = "Reminders"
    override fun repeatsOn(interval: Int, count: Int) = "Every $interval min, up to $count times"
    override val repeatsOff = "Off — reminds once"
    override val soundCard = "Sound & screen"
    override val soundAlarmShort = "Alarm sound"
    override val soundNormalShort = "Normal sound"
    override val fullScreenShort = "full screen"
    override val notifShort = "regular notification"
    override val deliveryCard = "Notification delivery"
    override val deliveryOkSub = "All permissions granted"
    override val deliveryBadSub = "Missing permissions — reminders may not arrive"
    override val visitsCard = "Doctor visit reminders"
    override fun visitsCardSub(n: Int) = "Reminders selected: $n"
    override val widgetCard = "Widget"
    override val widgetCardSub = "Next intakes on the home screen: add, color, transparency"
    override val widgetAdd = "Add widget to home screen"
    override val widgetUnsupported = "This launcher doesn't support pinning by button — " +
        "add the widget by long-pressing the home screen."
    override val languageCard = "Язык / Language"
    override val repeatTitle = "Reminder repeats"
    override val repeatBody = "Swiped the notification away and forgot — it comes back. " +
        "Repeats stop as soon as you tap \"Taken\" or \"Skip\"."
    override val repeatHowOften = "How often to repeat"
    override val repeatHowMany = "How many times"
    override val customIntervalLabel = "Custom interval, minutes"
    override fun repeatTotal(duration: String) = "In total it will remind for $duration, then stop."
    override val soundScreenTitle = "Sound & screen"
    override val alarmSoundTitle = "Alarm sound"
    override val alarmSoundBody = "Sound goes through the alarm channel, not notifications. " +
        "Silent and vibrate modes don't mute it — the phone will ring even with the ringer off. " +
        "Volume comes from the \"Alarm\" slider. \"Do not disturb\" is bypassed only with " +
        "granted access (see \"Notification delivery\")."
    override val notifSoundTitle = "Reminder melody"
    override val notifSoundBody = "Which sound to play when it's time to take a pill."
    override val pickSound = "Pick a melody"
    override val fullScreenTitle = "Full screen"
    override val fullScreenBody = "With the screen off or locked, the reminder opens full screen " +
        "with big buttons, like an incoming call. When unlocked — a regular heads-up notification."
    override val testSection = "Test"
    override val testHint = "Lock the screen after tapping and wait 3 seconds. " +
        "Nothing arrived — check \"Notification delivery\"."
    override val testNormal = "Test regular notification"
    override val testFullScreen = "Test full screen"
    override val testScheduled = "Scheduled — arrives in 3 seconds"
    override val testFsScheduled = "Full-screen signal in 3 seconds — lock the screen"
    override val deliveryTitle = "Notification delivery"
    override val deliveryIntro = "Go through the items top to bottom. While any item has a red icon, " +
        "the system may delay or swallow a notification."
    override val stepNotifTitle = "Allow notifications"
    override val stepNotifBody = "Without this the app can't show anything at all."
    override val allow = "Allow"
    override val openBtn = "Open"
    override val stepAlarmTitle = "Alarms & reminders"
    override val stepAlarmBodyOk = "Granted. The app sets a real alarm clock — " +
        "the system doesn't shift or throttle those."
    override val stepAlarmBodyBad = "Android 12+ otherwise shifts the reminder to a convenient " +
        "moment — sometimes by tens of minutes. On Samsung the item is called " +
        "\"Alarms & reminders\"."
    override val stepBatteryTitle = "Lift battery restrictions"
    override val stepBatteryBody = "In \"Battery\" for this app pick \"Unrestricted\" / " +
        "\"Don't optimize\"."
    override val configure = "Configure"
    override val stepDndTitle = "\"Do not disturb\" access"
    override val stepDndBody = "Only needed so the alarm sound cuts through \"Do not disturb\". " +
        "If you never use that mode — skip this."
    override val grantAccess = "Grant access"
    override val stepAutostartTitle = "Autostart & background work"
    override val openAppSettings = "Open app settings"
    override val extrasTitle = "A couple more things"
    override val extrasBody = "• Don't swipe the app away from recents — some launchers cancel " +
        "scheduled alarms.\n" +
        "• After a reboot the schedule restores itself — no need to open the app."
    override val checkAgain = "Check again"
    override val allAllowed = "Everything is allowed — reminders should arrive"
    override fun remaining(items: String) = "Still to allow: $items"
    override val notifWord = "notifications"
    override val alarmsWord = "alarms"
    override val batteryWord = "battery"
    override fun diag(notif: Boolean, alarms: Boolean, battery: Boolean, dnd: Boolean): String {
        fun yn(v: Boolean) = if (v) "yes" else "no"
        return "notifications: " + yn(notif) + " · exact alarms: " + yn(alarms) +
            " · battery unrestricted: " + yn(battery) + " · DND access: " + yn(dnd)
    }
    override val visitRemindersTitle = "Doctor visit reminders"
    override val visitRemindersBody = "How far in advance to remind about a visit. " +
        "Pick several — each fires its own notification."
    override fun vendorHint(manufacturer: String): String = when (manufacturer.lowercase()) {
        "xiaomi", "redmi", "poco" -> "Xiaomi/MIUI: Settings → Apps → Dose Day → enable " +
            "\"Autostart\", set \"Battery saver\" to \"No restrictions\", and lock the app " +
            "in recents with the padlock."
        "huawei", "honor" -> "Huawei/Honor: Settings → Apps → Dose Day → Battery → " +
            "\"App launch\" to manual, enable all three toggles."
        "samsung" -> "Samsung (One UI) is the strictest — do all four:\n" +
            "1. Settings → Apps → Dose Day → Battery → \"Unrestricted\".\n" +
            "2. Settings → Apps → Dose Day → \"Alarms & reminders\" — enable.\n" +
            "3. Device care → Battery → background limits: the app must not be in " +
            "\"Sleeping\" or \"Deep sleeping\".\n" +
            "4. There, disable \"Put unused apps to sleep\"."
        "oppo", "realme", "oneplus" -> "OPPO/realme/OnePlus: Settings → Battery → Optimization → " +
            "\"Don't optimize\", and enable autostart in the app manager."
        "vivo" -> "vivo: i Manager → App manager → Autostart — enable; lift background " +
            "battery limits."
        else -> "Find the autostart or background activity section in your phone settings " +
            "and allow this app to run in background."
    }

    override fun timeToTake(name: String) = "Time to take: $name"
    override fun reminderN(n: Int) = "Reminder $n"
    override val testTitle = "Connectivity check"
    override val testFsTitle = "Full-screen check"
    override val testBody = "If you can see this — notifications arrive."
    override val channelDefaultName = "Pill reminders"
    override val channelDefaultDesc = "Notification at the moment a pill is due"
    override val channelAlarmName = "Reminders with alarm sound"
    override val channelAlarmDesc = "Same, but the sound plays like an alarm — " +
        "audible even in silent mode"
    override val channelVisitsName = "Doctor visits"
    override val channelTrackersName = "Tracker prompts"
    override val channelTrackersDesc = "\"Time to record weight, mood, sleep\" — normal importance, no heads-up banner."
    override val timeToTakeFallback = "Time to take a pill"
    override val visitNotifTitle = "Doctor appointment"

    override val widgetTitle = "Dose Day"
    override val widgetEmpty = "All taken"
    override val widgetNoPlan = "Tap \"I woke up\" in the app"

    override fun pills(amount: Double, form: String): String {
        val n = trimNumber(amount)
        val one = amount == 1.0
        val unit = when (form) {
            "Таблетка" -> if (one) "pill" else "pills"
            "Инъекция" -> if (one) "injection" else "injections"
            "Раствор" -> if (one) "dose" else "doses"
            "Капли" -> if (one) "drop" else "drops"
            "Ингалятор" -> if (one) "puff" else "puffs"
            "Порошок" -> if (one) "sachet" else "sachets"
            "Свечи" -> if (one) "suppository" else "suppositories"
            else -> "pcs"
        }
        return "$n $unit"
    }

    override fun pillsShort(amount: Double) =
        (if (amount % 1.0 == 0.0) amount.toInt().toString() else amount.toString()) + " tab."

    override fun countdown(deltaMs: Long): String {
        val totalMinutes = deltaMs / 60_000
        if (totalMinutes in -1..0) return "now"
        val late = totalMinutes < 0
        val minutes = abs(totalMinutes)
        val h = minutes / 60
        val m = minutes % 60
        val body = when {
            h > 0 && m > 0 -> "$h h $m min"
            h > 0 -> "$h h"
            else -> "$m min"
        }
        return if (late) "$body late" else "in $body"
    }

    override fun duration(minutes: Int): String {
        val h = minutes / 60
        val m = minutes % 60
        return when {
            h > 0 && m > 0 -> "$h h $m min"
            h > 0 -> "$h h"
            else -> "$m min"
        }
    }

    override fun schedule(timesPerDay: Int, intervalMinutes: Int, everyNDays: Int, weekdays: List<Int>): String {
        val times = if (timesPerDay == 1) "once" else "$timesPerDay times"
        val period = when {
            weekdays.isNotEmpty() -> "a day " + periodWords(1, weekdays)
            everyNDays <= 1 -> "a day"
            else -> "every $everyNDays days"
        }
        val gap = if (timesPerDay > 1) ", every " + duration(intervalMinutes) else ""
        return "$times $period$gap"
    }
    override val periodWorkdays = "on weekdays"
    override val periodWeekend = "on weekends"
    override fun periodOnDays(days: String) = "on $days"
    override fun everyNDaysWords(n: Int) = "every $n days"
    override val periodWeekdaysChip = "days of the week"
    override val periodIntervalChip = "every N days…"
    override val weekdaysEmpty = "Pick at least one day of the week."
    override val otherChip = "other…"
    override val durCustomChip = "custom length…"
    override fun courseLabel(text: String) = "course: $text"
    override fun notTodayPeriod(period: String) = "Not today — taken $period"

    override val todayWord = "Today"
    override val yesterdayWord = "Yesterday"

    override fun notesCount(n: Int) = if (n == 1) "1 note" else "$n notes"
    override val confirmDeleteTitle = "Delete?"
    override val stockLabel = "Pills left"
    override fun visitsCount(n: Int) = if (n == 1) "1 visit" else "$n visits"
    override fun libraryCount(n: Int) = if (n == 1) "1 entry" else "$n entries"
    override val stockHintEmpty = "Empty — don't track."
    override val reportBtn = "Report"
    override val overlayTitle = "Display over other apps"
    override val overlayBody = "Android opens the alarm screen by itself only while the screen is locked. " +
        "With this permission the app opens it on an unlocked phone as well."
    override val overlayAllow = "Allow display over apps"
    override val overlayOk = "Permission granted"
    override val fsLockHint = "Lock the screen after tapping — on an unlocked phone Android shows a regular notification."
    override val stockSupport = "Each intake decreases the pack stock. Once it drops to the " +
        "threshold, a \"Pills running out\" notification arrives."
    override fun stockLeft(n: String) = "$n left"
    override val lowStockTitle = "Pills running out"
    override fun lowStockBody(name: String, left: String) = "$name: $left left"
    override val privacyTitle = "Hide pill names"
    override val privacyBody = "Notifications and the widget will just say \"time to take a pill\", " +
        "no name or comment — in case someone else sees the screen."
    override val thresholdLabel = "Remind to buy when the stock drops to this number or below"
    override val wakeRemindCard = "\"I woke up\" reminder"
    override val wakeRemindBody = "If the day isn't started by the chosen time, " +
        "a notification reminds you to press the button."
    override val wakeRemindTime = "Reminder time"
    override val wakeRemindNotifTitle = "Awake?"
    override val wakeRemindNotifBody = "Press \"I woke up\" to build today's pill schedule."
    override val libraryTab = "Catalog"
    override val libraryEmptyTitle = "Catalog is empty"
    override val libraryEmptyBody = "Keep medications here: when you took them, what they " +
        "affected, how they felt. When adding a pill you can pick the name from here."
    override val libraryFab = "Medication"
    override val newLibEntry = "New medication"
    override val editLibEntry = "Edit entry"
    override val libNameLabel = "Name"
    override val libStartLabel = "Started taking"
    override val libEndLabel = "Stopped taking"
    override val libEndHint = "not set — still taking"
    override val libEffectLabel = "What it affects"
    override val libFeelingLabel = "How it felt, side effects"
    override val fromLibraryHint = "From catalog:"
    override val fsPermWarn = "Grant the full-screen notification permission first"

    override val tabTrackers = "Trackers"
    override val trackerWeight = "Weight"
    override val trackerMood = "Mood"
    override val trackerSleep = "Sleep"
    override val trackerPressure = "Blood pressure"
    override val pressureTemplateBody = "Systolic, diastolic and pulse — three lines on one chart, log grouped by day."
    override val systolicLabel = "Systolic"
    override val diastolicLabel = "Diastolic"
    override val pulseLabel = "Pulse"
    override val pressureTableTitle = "Morning and evening"
    override val pressureTableDate = "Date"
    override val pressureTableMorning = "Morning (BP / HR)"
    override val pressureTableEvening = "Evening (BP / HR)"
    override val pressureDayHint = "Morning runs from 06:00 to 17:59 and evening from 18:00 to 05:59. Readings are averaged within each period."
    override val pressureAverages = "Averages"
    override val pressureAllReadings = "All readings"
    override val pressureDivider = "Divider"
    override val pressureDividerLabel = "Label (optional)"
    override val pressureDividerExample = "Started treatment"
    override fun pressureDividerFrom(date: String) = "From $date"
    override fun pressureAddFor(date: String) = "Add reading for $date"
    override fun pressureNightDate(date: String) = "Evening of $date"
    override val pressureAvgMorning = "Average morning"
    override val pressureAvgEvening = "Average evening"
    override val newTracker = "New tracker"
    override val editTracker = "Tracker settings"
    override val remindSwitch = "Remind with a notification"
    override val addValue = "Record"
    override val windowLabel = "Entries on the chart"
    override val customWindowLabel = "Custom"
    override val minLabel = "min"
    override val maxLabel = "max"
    override val avgLabel = "avg"
    override val logTitle = "Entry log"
    override val bmiTitle = "BMI"
    override fun bmiValue(v: String) = "BMI: $v"
    override val bmiTable = "BMI table"
    override val bmiUnder = "Underweight"
    override val bmiNormal = "Normal"
    override val bmiPre = "Overweight"
    override val bmiOb1 = "Obesity I"
    override val bmiOb2 = "Obesity II"
    override val bmiOb3 = "Obesity III"
    override val bmiNeedHeight = "Set your height in tracker settings to compute BMI."
    override val weightLabel = "Weight, kg"
    override val moodLabel = "Mood"
    override val sleepQualityLabel = "How was the sleep?"
    override val sleepWentLabel = "Went to bed"
    override val sleepWokeLabel = "Woke up"
    override fun sleptFor(d: String) = "Slept $d"
    override val awakeningsLabel = "Woke up during the night, times"
    override val sleepTagsLabel = "Tags"
    override val sleepTagPresets = listOf(
        "earphones", "mask", "earlier than usual", "later than usual", "coffee", "alcohol",
    )
    override val noteLabel = "Note"
    override fun trackerDoneToday(time: String) = "Recorded today at $time"
    override val trackerNotToday = "No data today"
    override fun lastEntryAgo(days: Long) = "last entry " + when {
        days <= 1L -> "yesterday"
        else -> "$days days ago"
    }
    override val neverRecorded = "no entries yet"
    override fun trackerNotifTitle(name: String) = "Time to record: $name"
    override val trackerNotifBody = "Open the app and enter the data."
    override val miniPointsLabel = "Points on the tracker mini chart"
    override val notEnoughData = "Not enough data — at least two entries needed."

    override fun snoozeAction(n: Int) = "Snooze $n min"
    override val quietTitle = "Quiet hours"
    override val quietBody = "Reminder repeats don't fire during this time — they wait until " +
        "quiet hours end. The first reminder always arrives."
    override val quietFrom = "From"
    override val quietTo = "Until"
    override fun takeAllBtn(n: Int) = "Take all due ($n)"
    override fun snackTaken(name: String) = "\"$name\" — taken"
    override fun snackSkipped(name: String) = "\"$name\" — skipped"

    override val backupCard = "Export & backup"
    override val backupCardSub = "Save data to a file or restore from one"
    override val backupTitle = "Export & backup"
    override val exportJson = "Full backup (JSON)"
    override val exportJsonBody = "Everything: medications, intake history, notes, visits, " +
        "catalog, trackers. Fully restorable from this file."
    override val exportCsvDoses = "Intake history (CSV)"
    override val exportCsvTrackers = "Tracker entries (CSV)"
    override val exportBackupBtn = "Save backup"
    override val exportDosesBtn = "Save intake history"
    override val exportTrackersBtn = "Save tracker entries"
    override val importJson = "Restore from backup"
    override val importBody = "Replaces ALL current data with the file contents. Irreversible."
    override val importDone = "Data restored"
    override val importError = "Couldn't read the file"
    override val exportDone = "File saved"

    override val reportCard = "Doctor report"
    override val reportCardSub = "Period summary: intakes, weight, sleep, mood, notes"
    override val reportTitle = "Doctor report"
    override val periodLabel = "Period"
    override fun periodDays(n: Int) = if (n == 1) "1 day" else "$n days"
    override val reportShare = "Share"
    override val repAdherence = "Intake adherence"
    override val repPlanned = "planned"
    override val repTaken = "taken"
    override val repSkipped = "skipped"
    override val repMeds = "Pills"
    override val repNotes = "Notes"
    override val repVisits = "Doctor visits"
    override val repNoData = "no data"

    override val corrTitle = "Correlations"
    override val corrButton = "Correlations"
    override val seriesSleepHours = "Sleep, hours"
    override val seriesAdherence = "Adherence, %"
    override val corrNotEnough = "Too few overlapping days — need at least 3."

    override val photoPick = "Pick a photo"
    override val photoRemove = "Remove photo"

    override val openLibrary = "Open catalog"
    override val privacyCard = "Privacy"
    override val stockCard = "Pill stock"
    override val repJournal = "Day-by-day intake log"
    override val repMissed = "not marked"
    override val repTrackers = "Trackers"
    override fun visitOffsetLabel(minutes: Int): String = when {
        minutes % 1440 == 0 -> {
            val d = minutes / 1440
            if (d == 7) "1 week before" else "$d day" + (if (d > 1) "s" else "") + " before"
        }
        minutes % 60 == 0 -> {
            val h = minutes / 60
            "$h hour" + (if (h > 1) "s" else "") + " before"
        }
        else -> "$minutes min before"
    }
    override val addBtn = "Add"
    override val restoreConfirmTitle = "Restore from backup?"
    override val restoreConfirmBody = "All current pills, history, notes, visits, catalog, trackers " +
        "and app settings (language, sound, repeats, quiet hours, home screen layout) will be replaced " +
        "by the file contents. This cannot be undone."
    override val addTime = "Add time"
    override val createTracker = "Create"
    override val weightTemplateBody = "Scheduled weigh-ins, chart, BMI with color scale."
    override val moodTemplateBody = "Mood rating with emojis, a note per entry."
    override val sleepTemplateBody = "Sleep rating, bed/wake times, awakenings, tags."
    override val windowAll = "all"
    override val fsOpenNow = "Open the alarm screen"
    override val tutorialCard = "Tutorial"
    override val tutorialCardSub = "Show the intro again"
    override val tutorialStart = "Start"
    override val tutorialSkip = "Skip"
    override val tutorialSlides = listOf(
        "It all starts with \"I woke up\"" to
            "The schedule isn't tied to the clock. Press the button in the morning — every " +
            "intake counts from that moment. The next intake counts from the actual " +
            "\"Taken\", not the plan.",
        "Pills" to
            "A three-step wizard: what you take, how, and the course. The summary is tappable — a line leads " +
            "to its field. Long-press a card to duplicate, delete or reorder.",
        "Notifications" to
            "A reminder repeats until you tap \"Taken\" or \"Skip\". Snooze is both in the shade and on the " +
            "card. Go through the \"Notification delivery\" checklist — otherwise the system will mute them.",
        "Notes, doctors, catalog" to
            "Dated notes about how you feel, doctor visits with advance reminders, a " +
            "medication catalog — what you took, how it went, package photo.",
        "Trackers" to
            "Weight with BMI, mood, sleep, blood pressure with pulse — the app asks by itself at set times. Charts, " +
            "stats, correlations between series.",
        "History & report" to
            "Day journal, adherence heatmap, doctor report for a period (text or PDF), " +
            "full data backup to a file.",
        "Ways to plan an intake" to
            "By interval — from the \"I woke up\" button and the actual \"Taken\". " +
            "By clock — fixed times, no button needed. " +
            "After another pill, or as needed — by hand. " +
            "Plus \"every N days\" and a course that ends by itself.",
        "What else is inside" to
            "A home-screen widget, repeating reminders and \"Snooze\", quiet hours, a full-screen alarm, " +
            "a mode without names in the shade, stock tracking, a theme choice, an archive and two languages.",
        "Day, sleep and meals by buttons" to
            "The day runs from \"I woke up\" and lives up to 18 hours, not until midnight. " +
            "\"Sleep\" fills the sleep tracker, \"Ate\" starts the \"after a meal\" intakes.",
        "Day timeline & widget" to
            "The day card shows the chain \"wake-up → pills → meals → bed\"; tapping a pill highlights its card. " +
            "An \"after a meal\" pill waits for the \"Ate\" button. The widget is set up in \"Settings → Widget\".",
    )

    override val tipsButton = "Tips"
    override val tipsTitle = "Tips"
    override val tips = listOf(
        "Photograph the package" to
            "The same active ingredient from different manufacturers is not the same medicine. " +
            "Generics differ in excipients, substance purity and manufacturing quality, so " +
            "tolerance and effect can differ. If a product works for you — buy exactly that one: " +
            "a package photo in the catalog helps not to mix it up at the pharmacy.",
        "Don't change the dose yourself" to
            "The \"dosage\" field in the app is for reference. Any dose change or discontinuation " +
            "— only with your doctor. The period report from settings is handy for appointments.",
        "Take on schedule, not \"when remembered\"" to
            "The \"I woke up\" button builds the day so gaps between intakes are even. Missed " +
            "one — don't double the next dose, mark it \"Skip\".",
        "Watch your stock" to
            "Enter how many pills are left — the app reminds you to buy in advance; the " +
            "threshold is configurable.",
        "Grant permissions once" to
            "Android loves putting apps to sleep. Go through the \"Notification delivery\" " +
            "checklist — otherwise a reminder may be late or never arrive.",
    )
    override val photoWhyHint = "Why a photo: generics with the same substance may feel " +
        "different — excipients and quality vary. Found a product that works — photograph " +
        "the package to buy exactly it."
    override val appearanceCard = "Appearance"
    override val appearanceCardSub = "Home screen, day timeline, mini charts"
    override val homeModeLabel = "Pill cards on Home"
    override val homeFull = "Full"
    override val homeCompact = "Compact"

    override val doseValueLabel = "Dosage"
    override val doseUnits = listOf("mg", "mcg", "g", "ml", "IU", "%", "drops", "pcs")
    override val otherUnit = "other"
    override val customUnitLabel = "Custom unit"
    override val amountSection = "Amount per intake"
    override val doseSection = "Dosage (for reference)"
    override val stockSection = "Stock in the package"
    override val earlyTitle = "Too early"
    override fun earlyBody(time: String, left: String) = "This intake is planned for $time (in $left). Mark it as taken now? The next intake will count from this moment."
    override val earlyConfirm = "Take it anyway"
    override val scheduleSection = "When to remind"
    override val scheduleBody = "By interval — intakes count from the \"I woke up\" button and from the actual \"Taken\", " +
        "the next one after the chosen gap. By clock — intakes sit at the chosen times and don't wait for the button."
    override val modeWake = "From wake-up"
    override val modeClock = "At exact times"
    override val clockTimesTitle = "Intake times"
    override val clockTimesHint = "Tap a time to change it."
    override val byClockShort = "by clock"
    override val visitCustomAdd = "Add your own lead time"
    override val visitCustomTitle = "How long before the visit"
    override val daysField = "Days"
    override val hoursField = "Hours"
    override val snoozeOptionsTitle = "\"Snooze\" buttons"
    override val snoozeOptionsBody = "The chosen options appear as buttons on the full-screen reminder. The first one is the button in the regular notification."
    override val later = "Later"
    override val dayDoneTitle = "Everything is marked"
    override val dayDoneBody = "That's all for today. When you wake up, tap \"I woke up\" and the day starts over."
    override val dayDoneHome = "All intakes for today are marked."
    override val newDayBtn = "Start a new day"
    override val resetDayTitle = "Start the day over?"
    override val resetDayBody = "Pending intakes will be re-planned from now. Already marked ones stay in history. " +
        "Useful when your day cycle turned out short and it's time to take pills again."
    override val resetDayConfirm = "Start over"
    override val bedtimeBtn = "Sleep"
    override fun bedtimeSaved(time: String) = "Saved: went to bed at $time"
    override val mealBtn = "Ate"
    override fun mealSaved(time: String) = "Saved: meal at $time"
    override val sleepWakeQuality = "How you woke up"
    override val sleepRateBtn = "Rate"
    override val sleepAutoBadge = "by buttons"
    override val sleepAdviceTitle = "Best time to sleep"
    override fun sleepAdvice(bed: String, wake: String, duration: String) =
        "Based on the nights you rated above average: go to bed around $bed, get up around $wake, sleep about $duration."
    override fun sleepAdviceNeedMore(n: Int) =
        "More data is needed for a meaningful suggestion: at least $n more night(s) with sleep times and a rating."
    override val sleepRateTitle = "How did you sleep?"
    override val askSleepTitle = "Ask about sleep on wake-up"
    override val askSleepBody = "If you tapped \"Sleep\", the \"I woke up\" button creates a sleep entry and asks you to rate it."
    override val mealSectionBody = "The intake waits for the \"Ate\" button on the home screen: the reminder comes after the chosen delay. " +
        "At the planned time without a meal you get a gentle \"Had a meal? Tap Ate\" nudge, and a regular reminder 3 hours later."
    override val apartSection = "Keep apart from other pills"
    override val apartSectionBody = "The intake moves later if another pill was taken close to it."
    override val apartNo = "Doesn't matter"
    override fun apartFor(duration: String) = "$duration apart"
    override val corrInfoTitle = "How to read the chart and pairs"
    override val corrInfoBody = "On the chart every series is normalized to its own range: compare the shape of the lines, not their height.\n\n" +
        "The numbers below the chart are Pearson's correlation coefficient (r) for a pair of series, over days where both values exist.\n\n" +
        "• r near +1 — they grow together;\n" +
        "• r near −1 — one grows while the other falls;\n" +
        "• near 0 — no visible link.\n\n" +
        "Roughly: |r| up to 0.3 is weak, 0.3–0.7 moderate, above 0.7 strong. \"—\" means fewer than three shared days.\n\n" +
        "Correlation does not prove cause: a match can come from a third factor or from chance. " +
        "Treat it as a hint for observation and for a talk with your doctor, not as a conclusion."
    override fun durationLabelShort(days: Int) = if (days == 1) "1-day course" else "$days-day course"
    override val formSection = "Dosage form"
    override val commentSection = "Intake note"
    override val firstDoseSection = "First intake"
    override val apartPickLabel = "Keep apart from"
    override val apartAny = "Any pill"
    override val mealCustom = "Custom…"
    override val mealCustomTitle = "Custom time"
    override fun mealAfterShort(duration: String) = "$duration after a meal"
    override fun mealBeforeShort(duration: String) = "$duration before a meal"
    override val mealAfterNow = "right after a meal"
    override val mealBeforeNow = "just before a meal"
    override fun mealCalories(kcal: Int) = "meal of $kcal kcal or more"
    override val mealCaloriesLabel = "Minimum meal calories"
    override val mealCaloriesHint = "Optional: if the medicine needs a substantial meal."
    override val waitsMealShort = "waits for \"Ate\""
    override val timelineTitle = "Day timeline on the home screen"
    override val timelineBody = "The chain \"wake-up → pills → meals → bed\" as a separate card below the day card."
    override val widgetStyleTitle = "Widget"
    override val widgetStyleBody = "Background color, transparency and text color on the home screen; changes apply at once."
    override val widgetColorNames = listOf(
        "Teal", "Dark teal", "Green", "Olive", "Blue", "Indigo", "Purple", "Crimson",
        "Red", "Orange", "Yellow", "Brown", "Blue grey", "Graphite", "Milky", "White",
    )
    override fun widgetTransparency(percent: Int) = "Background transparency: $percent %"
    override val widgetTextTitle = "Text color"
    override val widgetTextLight = "Light"
    override val widgetTextDark = "Dark"
    override val trackerRemindSection = "Reminders"
    override val trackerTimesSection = "When to ask"
    override val trackerPresetsLabel = "Quick add"
    override val trackerAddOwnTime = "Custom time"
    override val trackerBodySection = "Body parameters"
    override val trackerNoTimes = "No times selected — there will be no reminders."
    override val chartPointsLabel = "Points"
    override val reportPeriodSection = "Period"
    override val reportSectionsTitle = "What to include"
    override val reportExportTitle = "Save and share"
    override val reportPreviewTitle = "Preview"
    override fun fsCloseIn(duration: String) = "Close — will remind in $duration"
    override val fsCloseNoRepeat = "Close — repeats are off, there will be no reminder"
    override val changelogTitle = "What's new"
    override val versionUnreleased = "in development"

    override fun bedtimeShort(time: String) = "Sleep from $time"
    override val newDayConfirmTitle = "Start a new day?"
    override val newDayConfirmBody = "The current day closes and intakes are planned again from this moment. " +
        "Already marked intakes stay in history. Do this only if a new cycle really started — " +
        "otherwise the pills will shift."
    override val recommendBtn = "Guidance"
    override val recommendTitle = "How to choose the gap"
    override val recommendBody = "This is a hint, not a prescription: 2 intakes — about 12 hours, 3 — 8 hours, " +
        "4 — 5 hours, more — spread evenly over waking hours.\n\n" +
        "If your doctor prescribed a different schedule — follow the doctor, not the app."
    override val chartStyleTitle = "Chart style"
    override val chartStyleBody = "A smooth line is easier to read, a sharp one shows every single measurement."
    override val chartSmooth = "Smooth"
    override val chartSharp = "Sharp"
    override val corrReportSection = "Links between metrics"
    override val overlayMissing = "Permission not granted — the alarm screen won't open on an unlocked phone"
    override val heightSubsection = "Height"
    override val visitsCalendarHint = "A dot under the date means there is a visit that day"

    override val periodDaysLabel = "How many days"
    override val periodCustomBtn = "Custom period…"
    override fun periodCustomSet(period: String) = "Custom period: $period — change"
    override val mealImmediately = "Right away"
    override val wakeRatingLine = "Wake-up"
    override val sleepShortTitle = "Very little sleep"
    override fun sleepShortBody(duration: String) = "Only $duration passed since \"Sleep\". " +
        "An adult needs 7–9 hours: short sleep hits attention, mood and blood pressure. " +
        "Start a new day anyway?"
    override val sleepShortConfirm = "Start the day anyway"
    override val importFromHistoryTitle = "Import data from history?"
    override fun importFromHistoryBody(n: Int) = "History has $n night(s) with \"Sleep\" and \"I woke up\" marks. " +
        "They can be moved into the tracker right away — you can rate them later."
    override val importBtn = "Import"
    override val heightFieldLabel = "Centimetres"
    override val journalFilters = "Show"
    override val filterDoses = "Intakes"
    override val filterMeals = "Meals"
    override val filterSleep = "Sleep"
    override val eventWokeUp = "Woke up"
    override val eventBed = "Went to bed"
    override val eventMeal = "Ate"
    override val pickWidgetTitle = "Which widget to add?"
    override val widgetNarrowName = "Compact"
    override val widgetWideName = "With a \"Taken\" button"
    override val apartConflictHint = "The linked pill is excluded: its gap is set by the \"How long after it\" field."

    override val homeActionsTitle = "Buttons on the home screen"
    override val homeActionsBody = "The \"Report · Tips · Tutorial\" block at the very bottom of the home screen. The bottom \"Sleep\" and \"Ate\" buttons always stay."
    override val quickSaveBtn = "Save"
    override val quickSaveTitle = "Save it like this?"
    override val quickSaveBody = "You can adjust the rest later. The home screen card will look like this:"
    override val quickSaveMore = "Set up in detail"
    override val photoPromptTitle = "Add a package photo?"
    override val photoPromptBody = "Generics from different makers differ, and a photo helps not to mix them up at the pharmacy. " +
        "You can also do it later: \"Records\" → \"Catalog\" → the medication card."
    override val photoPromptAdd = "Add a photo"
    override val duplicateBtn = "Duplicate"
    override val copySuffix = "copy"
    override val quickMoodTitle = "How do you feel?"
    override val savedShort = "Saved"
    override fun groupNotifTitle(n: Int) = if (n == 1) "1 pill" else "$n pills"
    override val takeAllAction = "Take all"
    override val widgetTake = "Taken"
    override fun stockUntil(date: String) = "lasts until $date"
    override val streakTitle = "No misses"
    override fun streakDays(n: Int) = if (n == 1) "1 day" else "$n days"
    override val adherenceTitle = "Adherence per pill"
    override val searchHint = "Search"
    override val noteTagsLabel = "Tags, comma separated"
    override val noteMedLabel = "About which pill"
    override val noteMedNone = "General"
    override val lockTitle = "Unlock with fingerprint or PIN"
    override val lockBody = "Ask for a fingerprint or the device PIN every time the app opens."
    override val lockPrompt = "Unlock to open the app"
    override val lockUnlock = "Unlock"
    override val lockUnavailable = "No fingerprint or screen lock is set up on this device"

    override val corrPairsTitle = "Pairs"

    override fun snoozeFor(minutes: String) = "Snooze for $minutes"

    override fun versionLabel(v: String) = "Dose Day · version $v"
    override val toToday = "Go to today"
    override val intervalSection = "Gap between intakes"
    override val groupToday = "Today"
    override val groupYesterday = "Yesterday"
    override val groupWeek = "Last 7 days"
    override val groupMonth = "Last 30 days"
    override val groupOlder = "Older"
    override val tutorialBtn = "Tutorial"
    override val stockThresholdTitle = "When to remind about a refill"
    override fun thresholdFieldHint(min: Int, max: Int) = "Threshold in pieces, $min to $max"
    override val windowOther = "other…"
    override val sleepTimesSwitch = "Set bed and wake times"
    override val corrPick = "What to draw on the chart"
    override val noEntriesYet = "No entries yet — tap \"Record\"."
    override val repSchedule = "schedule"

    // ---- Added by the 1.2 review ----
    override val mealNotMarked = "meal not marked"
    override fun setClosedPartial(taken: Int, total: Int) = "All marked · $taken of $total taken"
    override val deletedPill = "deleted pill"
    override val notTodayShort = "not today"
    override val waitingWakeShort = "waits for \"I woke up\""
    override fun waitsForShort(name: String) = "after \"$name\""
    override val allDoneShort = "done"
    override val weightStepMinus = "−0.1"
    override val weightStepPlus = "+0.1"
    override val goodNight = "Good night"
    override fun sleepSince(time: String) = "Asleep since $time — tap \"I woke up\" when you get up."
    override fun snackTakenAll(n: Int) = "Taken: " + (if (n == 1) "1 intake" else "$n intakes")
    override val timelineMeal = "Ate"
    override val timelineBed = "Sleep"
    override fun courseEnds(date: String) = "Course ends $date"
    override val courseRestart = "The course is already over — counting restarts today."
    override val nextDayMark = "(next day)"
    override val dayOverflowWarn = "The last intake falls outside the day — reduce the offset or the gap."
    override val discardTitle = "Discard changes?"
    override val discardBody = "What you entered won't be saved."
    override val finishCourseBody = "The pill leaves the home screen and today's pending intakes are removed. " +
        "Unsaved wizard changes are lost."
    override val removeTime = "Remove time"
    override val intervalInvalid = "Set a gap of at least 5 minutes"
    override val linkParentGone = "The linked pill was deleted — the intake now counts from waking up."
    override val mealBeforeBody = "Just a hint on the card and in the notification — it doesn't change the reminder time."
    override val mealBeforeNowPick = "Just before the meal"
    override fun moreInLibrary(n: Int) = "$n more in the catalog"
    override val offsetNow = "Right away"
    override fun rangeHint(min: Int, max: Int) = "$min to $max"
    override val amountInvalid = "Enter the amount"
    override val widgetNothingPlanned = "Nothing planned for today"
    override val widgetAllMarked = "All intakes marked"
    override fun widgetProgress(taken: Int, total: Int) = "Taken $taken of $total"
    override fun widgetTakeDesc(line: String) = "Taken: $line"
    override val widgetPreviewLine1 = "08:00  Vitamin D · 1 pill"
    override val widgetPreviewLine2 = "12:00  Magnesium B6 · 2 pills"
    override val widgetColorTitle = "Background color"
    override val homeSectionTitle = "Home screen"
    override fun stockCardSub(n: Int) = "Remind to buy when $n or fewer are left"
    override val privacyOnSub = "Names hidden in notifications and the widget"
    override val privacyOffSub = "Names shown in notifications and the widget"
    override val stepAutostartBody = "The app can't verify this itself — follow the hint for your phone brand."
    override val allAllowedDndOptional = "Everything required is allowed. \"Do not disturb\" access is optional — only if you use that mode."
    override fun soundCurrent(name: String) = "Current: $name"
    override val soundDefault = "Default alarm"
    override val soundSaved = "Melody saved"
    override val exportError = "Couldn't save the file"
    override val importTooNew = "The file was made by a newer app version"
    override val visitOffsetRemovedMsg = "Custom lead time removed"
    override val skipAllAction = "Skip all"
    override fun fsCloseAt(time: String) = "Close — will remind at $time"
    override val untitledNote = "Untitled"
    override val searchNothingFound = "Nothing found"
    override val corrConstant = "One of the metrics did not change — correlation is undefined."
    override val libEndBeforeStart = "End is before start"
    override val libStartShort = "Start"
    override val libEndShort = "End"
    override fun noteAboutMed(name: String) = "Pill: $name"

    override fun mealPromptTitle(name: String) = "\"$name\" waits for \"Ate\""
    override val mealPromptTitleFallback = "An intake waits for \"Ate\""
    override fun mealPromptBody(relation: String) = "Had a meal? Tap \"Ate\" — the intake is $relation. Without it we remind in 3 hours."
    override fun snoozedUntilShort(time: String) = "snoozed until $time"
    override val snoozeBtn = "Snooze"
    override val reorderBtn = "Pill order…"
    override val reorderTitle = "Pill order"
    override val moveUp = "Move up"
    override val moveDown = "Move down"
    override val streakStartToday = "Today is a great day to start a streak without misses."
    override val visitPlaceLabel = "Address or room"
    override val visitPlacePlaceholder = "5 Main St, room 12"
    override val visitRemindTitle = "Remind about the visit"
    override val visitRemindBody = "The lead times are shared by all visits — set them in Settings."
    override val visitRemindNone = "All chosen lead times have passed — no reminders. Add a shorter one."
    override fun visitRemindAt(moments: String) = "Reminders: $moments"
    override val visitRemindChange = "Change lead times"
    override val noteTitlePlaceholder = "E.g. nausea after the morning pill"
    override val noteBodyPlaceholder = "What happened, how you feel, what to ask the doctor"
    override val noteMoreBtn = "More: description, tags, pill"
    override val widgetPreviewLight = "Light wallpaper"
    override val widgetPreviewDark = "Dark wallpaper"
    override val widgetPreviewSample = "Sample content: real intakes appear once the day has started."
    override val widgetTextHint = "Picking a background color sets the text color automatically; switch it here to match your wallpaper."
    override val editHistoryBtn = "Edit history"
    override val editHistoryTitle = "Edit a past day?"
    override val editHistoryBody = "Marks for this day are already in the history and the doctor's report. Fix only mistaken entries."
    override val editHistoryConfirm = "Edit"
    override val legendAll = "All taken"
    override val legendPartial = "Partially"
    override val legendMissed = "Missed"
    override val legendToday = "Today"
    override val legendNone = "No intakes"
    override val openJournalBtn = "Open journal"
    override val stepWhatQ = "What are you taking?"
    override val stepWhatBody = "Name, dosage form and strength — that's how the pill looks on its card."
    override val stepHowQ = "How and how much?"
    override val stepHowBody = "Amount per intake, schedule and relation to food. Or \"as needed\" — no schedule."
    override val stepCourseQ = "Course and control"
    override val stepCourseBody = "Course length, package stock and a personal note. Check the card and tap \"Done\"."
    override val mealSection = "Relation to food"
    override val mealModeNone = "Any time"
    override val mealModeBefore = "Before meal"
    override val mealModeWith = "With meal"
    override val mealModeAfter = "After meal"
    override val mealWith = "with a meal"
    override val summaryTapHint = "Tap the card or a label to change it."
    override val advancedSpoiler = "Advanced schedule options"
    override val advancedSpoilerSub = "after another pill, spacing from other pills, offset from wake-up"
    override val customOffsetChip = "Custom time…"
    override val cardPreviewTitle = "This is how the card will look"
    override val previewWakeNote = "if you wake up at 8:00"
    override val reportEmptyHidden = "Sections without data are left out of the file and the share."
    override val stepDown = "Less"
    override val stepUp = "More"
    override val duplicateTitle = "This pill is already scheduled"
    override fun duplicateBody(name: String) = "\"$name\" is already on the schedule. Add another one — for example, with a different schedule?"
    override val duplicateAdd = "Add anyway"
    override val duplicateHint = "Already scheduled"
    override val longPressBody = "What to do with this pill?"
    override val importNotBackup = "This is not an app backup file — your data is untouched"
    override val bedtimeConfirmTitle = "End the day?"
    override fun bedtimeConfirmBody(n: Int) =
        "Unmarked intakes: $n. They will be dropped from today and will not appear in history. " +
            "Mark them first if you have already taken them."
    override val bedtimeConfirmBtn = "End the day"
    override val lockErrorHint = "If the fingerprint or device code is unavailable, turn the lock off on another " +
        "device with a restored copy, or fall back to your backup file."
    override val lockRetry = "Try again"
    override val defaultGroupName = "My pills"
    override val repNoIntakes = "no intakes in this period"
    override val fixIt = "Fix"
    override fun heatCellDesc(taken: Int, planned: Int) = "$taken of $planned taken"
    override val spoilerOpen = "expanded"
    override val spoilerClosed = "collapsed"
    override val timelineStateTaken = "taken"
    override val timelineStateDue = "due"
    override val timelineStateOverdue = "late"
    override val timelineStateSkipped = "skipped"
    override val timelineStatePending = "ahead"
    override fun setClosedPartialShort(taken: Int, total: Int) = "$taken of $total taken"
    override val photoDesc = "Package photo"
    override val noteDeleted = "Note deleted"
    override val visitDeleted = "Visit deleted"
    override val entryDeleted = "Catalog entry deleted"
    override val mealDeleted = "\"Ate\" mark removed"
    override val trackerEntryDeleted = "Entry deleted"
    override val copyCreated = "Copy created"
    override fun courseLeft(days: Int) = when {
        days <= 0 -> "course finished"
        days == 1 -> "course: last day"
        else -> "course: $days days left"
    }
    override fun missedIntakes(count: Int, time: String) =
        if (count == 1) "Missed intake at $time" else "Missed intakes: $count, first at $time"
    override fun andMore(n: Int) = "and $n more"
    override fun dueNowLine(n: Int) = "Due now: $n"
    override fun nextIntakeLine(time: String) = "Next intake at $time"
    override val allDoneForToday = "Everything is marked for today"
    override fun skippedAllTitle(n: Int) = "Skipped intakes: $n"
    override val skippedAllBody = "If that was a mistake, bring them back with one tap."
    override val wakeAction = "I woke up"
    override fun plannedAtShort(time: String) = "for $time"
    override val widgetOpen = "Open"
    override val intervalNotSet = "gap is not set"
    override fun savedMed(name: String) = "Saved: $name"
    override val stepShortWhat = "what"
    override val stepShortHow = "how"
    override val stepShortCourse = "course"
    override val hiddenByFilter = "Hidden by the filter — turn it on in the menu on the right."
    override val legendDotTaken = "dot: taken"
    override val legendDotMissed = "dot: missed"
    override val legendDotAhead = "dot: ahead"
    override val legendFuture = "pale — the day has not come yet"
    override val kgShort = "kg"
    override val photoCamera = "Take photo"
    override val snoozeRowLabel = "Snooze for"
    override val setGroupReminders = "Reminders"
    override val setGroupPills = "Pills"
    override val setGroupData = "Data"
    override val setGroupApp = "App"
    override val repeatsCardMore = "quiet hours, snooze, wake-up"
    override val tipsCard = "Tips"
    override val tipsCardSub = "How to get more out of the app"
    override val changelogCard = "What's new"
    override val changelogCardSub = "Version history"
    override val changelogShowAll = "Show all versions"
    override val updatesCard = "Updates"
    override fun updatesCardSub(auto: Boolean) = if (auto) "Check for a new version once a day" else "Automatic check is off"
    override val updateAutoTitle = "Check for updates"
    override val updateAutoBody = "Once a day in the background the app asks GitHub for a new version and sends a quiet notification. When off, there are no background checks and no network requests."
    override val updateCheckNow = "Check now"
    override val updateChecking = "Checking…"
    override fun updateUpToDate(version: String) = "You have the latest version $version"
    override fun updateAvailable(version: String) = "Version $version is available"
    override val updateInstall = "Update"
    override fun updateDownloading(percent: Int) = "Downloading… $percent%"
    override val updateInstalling = "Installing…"
    override fun updateFailed(message: String) = "Failed: $message"
    override val updateNotifBody = "Tap to see what changed and update"
    override val channelUpdatesName = "Updates"
    override val channelUpdatesDesc = "A new app version on GitHub"
    override val archiveCard = "Pill archive"
    override val archiveCardSub = "Off the schedule: restore or delete"
    override val archiveEmpty = "The archive is empty. Pills land here when their course ends or when you take them off the schedule."
    override val archiveRestore = "Back to the schedule"
    override val archivePurge = "Delete for good"
    override val archiveRestored = "The pill is back on the schedule"
    override val archivePurgeConfirm = "The pill record will be deleted. The intake history stays."
    override val archiveRestoreHint = "The course starts over from today."
    override val themeSection = "Theme"
    override val themeSystem = "Follow the system"
    override val themeLight = "Light"
    override val themeDark = "Dark"
    override val notifySection = "Which notifications to send"
    override val notifyLowStockTitle = "Pills running out"
    override val notifyCourseDoneTitle = "Course finished"
    override val notifyDayDoneTitle = "All of today's intakes marked"
    override val showDiag = "Show phone details"
    override val photoClose = "Close photo"
    override val cameraMissing = "Camera unavailable"
    override val bmiSetHeight = "Set height"
    override val mealWithBody = "The intake waits for the \"Ate\" button and reminds right after it."
    override val bedtimeConfirmBodyEmpty = "The day will close: the \"Ate\" and \"Sleep\" buttons go away until the next \"I woke up\". You can undo it right after."
    override fun stockEnough(amount: String) = "$amount left — enough for the whole course"
    override val courseDoneTitle = "Course finished"
    override fun courseDoneBody(name: String) =
        "$name: the course is over and the pill is archived. The intake history is kept; " +
            "to continue, set a new course in the pill card."
    override val courseDoneBodyPrivate = "A course has finished and the pill is archived."
    override val snoozeAtLeastOne = "At least one option must stay."
    override val blockName = "A pill cannot be saved without a name"
    override val blockAmount = "Set how many units per intake"
    override val blockTimes = "Times per day — from 1 to 24"
    override val blockInterval = "The gap between intakes is too short"
    override val blockWeekdays = "Pick at least one day of the week"
    override val blockPeriod = "Frequency — from 1 to 365 days"
    override val lockCheckFailed = "Identity check is unavailable — the lock is unchanged"
    override val systemScreenMissing = "This skin does not open the system screen. Find the permission manually in Android settings."
    override val lowStockPrivate = "Pills running out"
    override val widgetPrivateName = "Intake"
    override val repFilterSection = "Pills in the report"
    override val repFilterGuide = "By default the report covers every pill. Uncheck the ones this doctor is not " +
        "treating: they stay out of the lists and out of the adherence percentage. Save a set under the doctor's " +
        "name — \"Cardiologist\", \"Endocrinologist\" — and pick it with one tap next time."
    override fun repFilterCount(n: Int, total: Int) = "$n of $total selected"
    override val repFilterAll = "All"
    override val repFilterNone = "Clear"
    override val repFilterEmpty = "No pills selected — the intake sections will be empty."
    override val repArchivedMark = "archived"
    override val repPresetsTitle = "Doctor sets"
    override val repPresetSave = "Save selection as a set…"
    override val repPresetNameLabel = "Doctor or speciality"
    override val repPresetSaved = "Preset saved"
    override val repPresetRemoved = "Preset removed"
    override val repPresetReplace = "A set with this name will be overwritten."
    override val courseSpoiler = "Limit the course by days…"
}
