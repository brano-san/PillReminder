# Гайд для агента: неявные связи проекта

Список фич для ручной проверки — в [FEATURES.md](FEATURES.md); новая фича = строчка и там.

Это чек-лист инвариантов, которые НЕ проверяются компилятором. Нарушишь — приложение
соберётся, но сломается на устройстве или будет выглядеть неконсистентно.
Проходи по списку при каждом изменении.

## Локализация — самое частое

- **Ни одной строки литералом в UI.** Каждый видимый текст живёт в
  [ui/Lang.kt](app/src/main/java/tech/unispace/pillreminder/ui/Lang.kt): поле в
  `interface S` + реализация в `object RU` **и** `object EN`. Забудешь EN — не скомпилируется
  (это специально), но следи, чтобы перевод был осмысленным, а не заглушкой.
- Плюрализация по-русски — через `ruPlural(n, "день", "дня", "дней")`.
- Composable-код читает `Lang.s` (реактивно, перерисуется при смене языка).
  Ресиверы/виджет тоже читают `Lang.s` — код выставляется в `App.onCreate` и в
  `PillWidgetProvider.refresh`.
- `MED_FORMS` (RU-строки в БД) ↔ `S.forms` — соответствие **по индексу**. Новая форма
  выпуска = запись в оба списка на одинаковой позиции + ветка в `formIcon()` в
  HomeScreen.kt (и RU, и EN названия). Так же по индексу: `WidgetStyle.presets` ↔ `S.widgetColorNames`.
- Связь с едой печатается **только** через `Lang.s.mealRelation(after, before, kcal)` (карточка,
  `previewFacts`, шторка, виджет). `MEAL_NOW` (1 минута = «сразу») живёт в Entities.kt и словами становится
  только там — никаких `duration(afterMealMinutes)` напрямую, иначе снова будет «через 1 мин после еды».

## Туториал и советы

- **Каждая крупная фича = слайд в туториале**: пара `title to body` в `S.tutorialSlides`
  (RU и EN) + иконка в списке `icons` в `ui/Onboarding.kt` на той же позиции.
  Туториал показывается при первом запуске (`Settings.tutorialSeen`) и из настроек.
- Советы пользователю (почему так делать) — пары в `S.tips` (RU и EN), экран `ui/Tips.kt`.

## Поля ввода и подсказки

- **Каждый `OutlinedTextField` передаёт `colors = fieldColors()`** (`ui/Fields.kt`), иначе
  плейсхолдер рисуется тем же цветом, что и введённый текст, и путает пользователя.
  Проверка: `grep -c "OutlinedTextField(" ui/*.kt` должен совпадать с
  `grep -c "colors = fieldColors()" ui/*.kt` для каждого файла.
- Даты и время — только `DateWheelDialog`/`TimeWheelDialog` (NotesScreens.kt), никаких
  текстовых полей «ДД.ММ.ГГГГ».
- Ряды чипов — `FlowRow` (переносятся), не `Row`.
- Нижние панели мастеров — `imePadding()`, чтобы кнопки не уезжали под клавиатуру.
- `LinearProgressIndicator` — с `gapSize = 0.dp, drawStopIndicator = {}`, иначе M3 рисует
  лишнюю «палочку» справа.

## База данных

- Чистые правила планирования и правки истории живут в `data/Schedule.kt` (`planFixedOn`, `courseOver`, `markMoment`,
  `affectsSchedule`, `isDueNow`, `alarmPlan`, `fixedTimeMillis`, `courseEndDay`, `bedtimeDropCount`, `journalActions`,
  `mealPruneBefore`) — у каждого есть тест. Новое правило расписания сначала пишется там, потом зовётся из `Planner`.
- Мутации и чтения из ViewModel идут на `Dispatchers.Default` (`io` в MainViewModel): `Planner` ставит будильники через
  AlarmManager и обновляет виджет, на главном потоке это видно глазом. `PillWidgetProvider.refresh` — suspend.
- Схема v7 (1.4.0, выпущена 27.10.2026): **все миграции `MIGRATION_1_2` … `MIGRATION_6_7` зафиксированы** — не менять.
  Новое поле или таблица — `version = 8` + `Migration(7, 8)`; SQL копировать из `app/schemas/…/<version>.json`
  (`createSql`), Room сверяет схему при старте.
  `fallbackToDestructiveMigrationOnDowngrade` оставлен.
- **Релиз 1.0 выпущен, схема v1 зафиксирована.** Destructive-фолбэков нет: любое изменение
  entity = `version++` в `@Database` + явная `Migration(from, to)` в `AppDatabase.MIGRATIONS`
  + новый json в `app/schemas/` (генерируется сборкой). Без миграции Room упадёт на старте
  у всех, кто обновился — это хуже, чем не выпустить фичу.
- `Settings` — SharedPreferences, переживают обновление сами; новое поле = дефолт в геттере.
- `versionCode` в build.gradle.kts поднимать на каждый выпуск (Android не установит обновление
  с тем же кодом), `versionName` — по смыслу; версия показывается внизу настроек.
- Новая сущность/поле = entity + DAO + регистрация в `@Database(entities=[...])` +
  **добавить в Backup.kt** (export И import), иначе бэкап молча потеряет данные.
  При изменении полей поднимать `Backup.JSON_VERSION`.
- `doses` — одновременно расписание и история: `PENDING` — план, `TAKEN`/`SKIPPED` — история.

## Будильники и уведомления

- Приёмы ставятся через `setAlarmClock` — единственный тип, который не троттлится
  (повторы раз в 1–3 минуты иначе разъедутся). Остальные напоминания —
  `setExactAndAllowWhileIdle`.
- **Каналы уведомлений неизменяемы после создания.** Смена звука = `channelVersion++`
  и пересоздание каналов с новым id (см. Notifications.createChannels). Никогда не
  пытайся «обновить» канал.
- `Planner.rescheduleAlarms()` — единая точка: она же обновляет виджет и будильник
  «я проснулся». Любая мутация расписания должна заканчиваться её вызовом.
- **Planner сериализует мутации `Mutex`**: публичные методы берут замок и зовут `*Locked`-варианты; внутри
  друг друга — только `*Locked` (Mutex не реентерабелен). Новый публичный метод = обёртка `lock.withLock { }`.
- **Будильники из ресиверов ставятся только через Planner** (`snooze()`, `rememberRepeat()`): момент и номер
  повтора живут в `Dose.remindAt`/`Dose.attempt`, иначе пересборка будильников их затирает. Прямой
  `AlarmScheduler.schedule` вне Planner запрещён. План сдвинулся → `remindAt = null, attempt = 0`.
- Удаление ожидающих приёмов — только `dropPending()`: он снимает будильник и уведомление, иначе кнопка в
  шторке бьёт по несуществующему id.
- «Цикл активен» — одно определение `WakeEvent.isActive(now)` (Planner, ViewModel, виджет, WakeReminder).
  После «Сон» цикла нет: интервальные приёмы дня снимаются, карточки и виджет показывают только «по часам».
- Деактивация таблетки (`finishCourse`/удаление) идёт через `deactivateLocked`: снимает её приёмы и отвязывает
  детей (`linkedToMedId = null`), иначе связанные никогда не планируются.
- Новый BroadcastReceiver обязан быть в AndroidManifest.xml, иначе будильник молча
  не сработает. И его нужно восстановить в BootReceiver (перезагрузка стирает все будильники).
- Диапазоны requestCode PendingIntent'ов (пересечение = молчаливая перезапись чужого):
  - id дозы (int) — напоминания о приёмах (action-интенты «Выпито/Пропустить/Отложить/Еда» различаются action+data);
  - 500_000+ — уведомления визитов; будильники визитов — `hashCode("visit-$id-$offset")`;
  - 700_000+ — «таблетки заканчиваются»; 710_000+ — «курс закончился» (архив по истечении курса);
  - 820_000 + trackerId·MAX_ASK_TIMES + slot — будильники трекеров; уведомление трекеров одно, id 820_000
    (`Notifications.showTrackers`, канал `CHANNEL_TRACKERS` обычной важности; кому пора — `trackerSlotAt`/`trackerNeedsEntry`);
    801_001 — напоминание «я проснулся»;
  - 900_001 — уведомление «день закрыт»; 960_000 + id дозы — кнопка «Выпито» на виджете (data `pill://widget/<id>`).
  - 990_001 — статус сессии установщика обновления (`update/Updater.kt` → `UpdateReceiver`).
  - 990_002 — суточный будильник проверки обновлений (`UpdateCheckReceiver`, ставит `Updater.schedule` из App и BootReceiver);
    990_003 — уведомление «Доступна версия» (канал `CHANNEL_UPDATES`, низкая важность).
- Уведомления объединяются по признаку «пора сейчас» (`ReminderReceiver`: `plannedAt <= now + 1 мин`, не ждёт «Еда»,
  не отложен, не просрочен больше `OVERDUE_GRACE_MS`), а не по одинаковой минуте плана — иначе приёмы «Сразу» и «+30 мин»
  звонят двумя параллельными цепочками. «Старший» (меньший id) приём группы ведёт уведомление (`Notifications.showGroup`),
  ведомые снимают своё одиночное уведомление и молчат, продолжая свою цепочку.
- Повторы уважают тихие часы (`isQuiet`/`quietEndMillis` в ReminderReceiver.kt);
  новый тип повторяющегося уведомления должен тоже.
- Смещения напоминаний о визитах произвольные: при пересборке отменяются все из
  `Settings.visitOffsetsEver` (сеттер `visitOffsetsMinutes` его пополняет автоматически).

## Логика расписания (Planner.kt)

- Всё время отсчитывается от кнопки «я проснулся», не от календарных часов.
- «Принимается ли сегодня» — только `Medication.isDueOn(day)` (Entities.kt, тест): дни недели (`weekdays`, ISO 1..7 CSV)
  имеют приоритет над `everyNDays`. Частота словами — `s.periodWords(everyNDays, weekdays)`; `schedule()` принимает `weekdays`.
- «День» плавающий: он живёт от последнего пробуждения до `CYCLE_MAX_MS` (18 ч) или до нажатия «Ложусь спать» (`WakeEvent.bedAt`), а не до
  полуночи. Текущий день дают `Planner.currentCycle/cycleDay` и `cycleFlow` во ViewModel;
  всё, что раньше брало `today()`, должно спрашивать цикл. Когда все приёмы отмечены —
  `notifyDayDoneIfNeeded` шлёт уведомление, а на главной появляется «Начать новый день».
  Ручной сброс — долгое нажатие на карточку пробуждения (специально спрятан).
- Ограничения («после еды», «разносить») считаются от `Dose.baseAt`, двигают только вперёд,
  ограничены сверху (2 × интервал) и не трогают приёмы «по часам». Правило, двигающее назад,
  добавлять нельзя — иначе пересчёт зациклится.
- Еда: `recordMeal()` пишет `MealEvent`, а `applyIntakeConstraints` двигает ожидающие приёмы
  под `afterMealMinutes` и `apartFromOthersMinutes`. Двигаем только вперёд и только PENDING.
- **«После еды» ждёт «Поел»**: `mealSatisfied()` (data/MealGate.kt) — единственный судья и для будильника
  (`rescheduleAlarms`), и для карточки (`MedRow.waitsMeal` во ViewModel); считать по-разному нельзя, иначе
  экран и звонок разойдутся. Порог — подъём дня для первого приёма набора, иначе фактическое время предыдущего
  приёма этой таблетки. Без еды приём звонит только через `MEAL_WAIT_MAX_MS` (3 ч) после базового времени.
- Следующий приём = **фактическое** время «выпил» + интервал, не плановое.
- Связанные таблетки (`linkedToMedId`) не планируются утром — их день запускает
  `startLinkedMeds` при отметке первого приёма родителя.
- «Выпил» списывает `stockCount`; `undo` обязан вернуть списанное.
- `asNeeded`-таблетки не имеют расписания вообще — только `takeNow`.
- Расписание «по часам» (`Medication.fixedTimes`, CSV минут от полуночи): приёмы не зависят от
  кнопки «я проснулся». Их досоздаёт `syncFixedSchedule()` на сегодня и завтра — она вызывается
  в начале `rescheduleAlarms()`, поэтому любая точка входа (старт приложения, смена суток,
  BootReceiver, отметка приёма) поддерживает расписание живым. `shiftFollowing` такие приёмы
  не двигает: время фиксировано.
- Просроченный больше чем на `OVERDUE_GRACE_MS` (2 ч) приём будильником не озвучивается —
  остаётся в списке дня молча. **Та же константа делит цвета**: наступил и < 2 ч — янтарный (`DUE`), ≥ 2 ч — красный
  (`OVERDUE`) на карточке (`MedCard`) и схеме дня (`TimelineState`). До времени — нейтрально; красить пока не просрочено нельзя.
- **Напоминание о еде**: приём «после еды» без «Еда» в плановое время получает `Notifications.showMealPrompt` (кнопки
  «Еда» = `ACTION_MEAL` → `recordMeal()`, «Выпито»), без цепочки повторов; `rescheduleAlarmsLocked` при `plannedAt <= now`
  ставит страховку на `plannedAt + MEAL_WAIT_MAX_MS`, а `dismiss` делает только для `plannedAt > now` — иначе гасил бы само
  напоминание. `recordMeal()` сбрасывает `remindAt/attempt` ожидавших приёмов.
- **«Отложить» с карточки** = `Planner.snooze()` (attempt = 0). `Dose.snoozedUntil(now)` (DayTimeline.kt) — единственный
  признак «отложено» для карточки и схемы: `remindAt` с `attempt > 0` — это цепочка повторов, не отложенное.
- Промежуток по умолчанию задаёт `defaultIntervalMinutes(n)` в EditMedScreen.kt (2 → 12 ч, 3 → 8 ч,
  4 → 5 ч, ≥5 → 16 ч бодрствования ÷ (N−1)); смена числа приёмов идёт только через `setTimes()`.
- «Выпил» раньше плана более чем на `EARLY_TAKE_THRESHOLD_MS` (1 ч) — через диалог «Ещё рано»
  (`takeChecked` в MedCard). Новая кнопка отметки приёма обязана идти через него, а не звать `onTake` напрямую.

## UI-соглашения

- Мастер таблетки: три шага — `enum Step { WHAT, HOW, COURSE }` (что пьём · как и сколько · курс и контроль с карточкой-превью).
  Новый шаг = enum + ветка `when`; факты (`previewFacts`) — `Fact(text, step, anchor)`, метки `CardPreview` кликабельны:
  `goTo(step, anchor)` листает пейджер и после раскладки прокручивает `scrollStates[step]` к блоку (`anchorMod(Anchor.X)`
  на `SectionCard`; новый блок, до которого ведёт метка, = новое значение `Anchor` + модификатор).
  `CardPreview` повторяет раскладку `MedCard` с главного (иконка, название, время, метки, заметка, кнопки `enabled = false`) —
  меняя карточку на главной, поправь и превью. Связь с едой — `MealMode` (NONE/BEFORE/WITH/AFTER) над полями
  `beforeMeal/afterMeal`; «во время еды» = `MEAL_WITH` (2 мин) в `afterMealMinutes`, словами — только через `mealRelation`.
  Каждая смысловая группа внутри шага — `SectionCard`. Редкие настройки (отсчёт от подъёма, связка, разнос) — за
  `AdvancedSpoiler` (`advancedOpen`, раскрыт при загрузке, если заданы).
- Поля ввода чисел в мастере и настройках показываются только по чипу/ссылке «Другое…/Своё…»
  (`customTimes/customInterval/customDuration/customAmount/customOffset/customLinkDelay`, `customRepeat` в повторах):
  под нажатым пресетом не должно висеть поле с тем же числом. Пресеты — константами (`AMOUNT_PRESETS`, `INTERVAL_PRESETS`,
  `OFFSET_PRESETS`, `LINK_DELAY_PRESETS`, `REPEAT_PRESETS`), флаг при загрузке = «значение не в пресетах».
- Чипы в сетке (`ChipGrid`) — не больше 4 в ряд на шаге мастера и не длиннее ~13 символов подписи; иначе `GridChip`
  режет текст многоточием («0.…», «Д…»). `ChipGrid` убирает 48-dp зону касания чипов (`LocalMinimumInteractiveComponentSize`),
  отступы 6 dp по обеим осям. «другое…» — всегда чипом в той же сетке (при нехватке места — `weight(2f)`
  или отдельной строкой), не ссылкой и не кнопкой.
- Название таблетки в одну строку — только `MarqueeText` (Marquee.kt): длинное едет каруселью, `maxLines = 1`. Не резать
  `TextOverflow.Ellipsis` и не переносить на две строки. Виджет (RemoteViews) — исключение. Карусель — **только у названий**:
  у кнопок и чипов-пресетов текст статичен (`GridChip(marquee = true)` — исключение для чипа с названием таблетки).
- Пресеты в мастере — только `ChipGrid`/`GridChip` (1, 2, 3 или 4 колонки), не россыпью `FlowRow` разной ширины.
- `Planner.wakeUp`: записи в транзакции, `rescheduleAlarmsLocked()` (AlarmManager, виджет) — после коммита, чтобы экран
  увидел приёмы сразу.
- Схема дня (`DayTimeline` + `buildTimelineNodes`) — единственное представление дня: главный экран и превью в календаре
  рисуют её одним компонентом; новые узлы добавляются в `buildTimelineNodes`, а не в отдельные списки.
- Скроллируемый контент под `Scaffold`: `Modifier.padding(padding).verticalScroll(...)`, а не наоборот — иначе контент
  уезжает под шапку и строку состояния (то же для `contentPadding` вкладок).
- Отчёт (`Report.build(..., hideEmpty, medIds)`): файл, PDF и «Поделиться» — `hideEmpty = true` (разделы без данных не
  печатаются), предпросмотр — `false`; `medIds` = null означает «все таблетки», и новая таблетка попадает в отчёт сама.
  Отбор приёмов — единственным правилом `Report.includeDose` (период + «будущее не пропуск» + фильтр таблеток), им же
  пользуются корреляции. Сборка текста — чистая `Report.render(...)`. Тесты: `ReportRenderTest`, `ReportFilterTest`.
- Долгое нажатие по карточке заметки/визита/каталога/записи трекера = удаление через
  `ConfirmDeleteDialog`; по карточке таблетки — выбор «Дублировать / Удалить». Разрушительные действия («Сдвинуть», «Восстановить
  из бэкапа») — через AlertDialog с пояснением.
- Экран деталей сущности, которую могут удалить с другого экрана, обязан обрабатывать
  «сущности больше нет» (`LaunchedEffect { onDone() }`), иначе чёрный экран.
- Повторный тап по активной вкладке — no-op (`navigateTab`), иначе экран мигает.
- Вложенные вкладки — `HorizontalPager` + `TabRow`, синхронизированные (свайп работает).
- Календарь истории: кнопка «к сегодня» появляется только вне текущего месяца (`ChronoUnit.MONTHS.between`).
- Каждому подэкрану — свой Scaffold с TopAppBar и стрелкой назад; вкладкам — паддинги
  из `tabPadding`. Заметка и визит — одноэкранные формы без пейджера (мастер по шагам — только у таблетки).
- Визит: `DoctorVisit.remind = false` → `VisitAlarms.reschedule` только отменяет его будильники; список моментов на экране —
  `visitReminderMoments()` (чистая, тест), те же смещения `Settings.visitOffsetsMinutes`.
- Порядок нижних вкладок: Главная · Записи · Трекеры · История · Настройки —
  «полезное слева, редкое справа». **Больше пяти вкладок нельзя** (M3 NavigationBar);
  заметки, врачи и каталог живут внутри «Записей» (`RecordsScreen`, пейджер). Подписи
  вкладок — `labelSmall`, `maxLines = 1`, иначе «Настройки» переносится.
- Текст на кнопках и чипах — `maxLines = 1, softWrap = false`, иначе Compose переносит
  «Поде-литься» по слогам; ряд кнопок — `FlowRow`.
- Числовые поля (запас, доза) — `KeyboardType.Number` + фильтр `filter { it.isDigit() }`;
  единицы дозы — чипы, а не свободный текст.
- Перетаскивание списка: `animateItem(placementSpec = if (isDragging) null else spring())`,
  иначе элемент «телепортируется» при втором перетаскивании.
- Заметки в списке группируются по давности (`ageGroup`: Сегодня/Вчера/7 дней/30 дней/Давно).
- Графики трекеров: `LineChart(range = chartRange(type, values), smooth = Settings.chartSmooth)`; доп. линии — `extraSeries`
  (пробуждение у сна, нижнее и пульс у давления — `pressureSeries`), в `chartRange` передаются все серии.
  Сетка рисуется всегда (в мини-режиме пунктиром), шкала оценок фиксирована 0–5. Все серии рисует один `drawSeries`.
- Давление: `value` = верхнее, `diastolic`/`pulse` — отдельные поля; печать — только `pressureText`/`pulseText`.
- Таблица утро/вечер у давления — только чистая `pressureTable`/`averagePressure` (data/PressureTable.kt, тест `PressureTableTest`).
- Правка записи трекера — `AddEntryDialog(editing = entry)`: сохраняет `id` и `auto` исходной записи.
- Тема — статичная палитра в `ui/theme/Theme.kt`, динамические цвета отключены намеренно;
  `NavigationBar(containerColor = surface, tonalElevation = 0.dp)`. Выбор «как в системе / светлая / тёмная» живёт
  в `ThemeMode.code` (память процесса, как `Lang.code`): значение приходит из `Settings.theme` в `App.onCreate`,
  а экран настроек обязан менять и то, и другое — иначе тема применится только после перезапуска.
- Переходы NavHost — `EnterTransition.None`/`ExitTransition.None`: fade между вкладками
  «проглатывал» нажатия. Не возвращать анимацию без причины.
- Дробные числа таблеток и остатка печатаются только через `trimNumber(value)` (ui/Format.kt): округление до сотых
  и разделитель по языку. Прямой `Double.toString()` даёт «9.400000000000002» после списаний по 0,1.
- Курс истёк → `archiveExpiredLocked` (деактивация + уведомление «Курс закончился»); ручное удаление и «завершить
  курс» — через `deactivateLocked`, без уведомления.
- Количество за приём — только через `Lang.s.pills(amount, med.form)` / `formatAmount(amount, form)`:
  слово зависит от формы выпуска («3 капли», а не «3 таблетки»). Новая форма = ветка в обоих `pills()`.
- Графики с сеткой (`LineChart(showGrid = true)`, `MultiLineChart`) обязаны получать `xLabels`
  (даты по оси X) — общий хелпер `DrawScope.drawXLabels`, полоса `X_LABELS_PAD`.
- Полноэкранный будильник: система открывает full-screen intent только при заблокированном экране;
  на разблокированном `Notifications.show` сам стартует `AlarmActivity`, если выдано
  «показ поверх других приложений» (`Settings.canDrawOverlays`). Карточка разрешения — в SoundSettingsScreen.
  Для этого в манифесте обязан быть `SYSTEM_ALERT_WINDOW` — без него приложения нет в системном списке.
- Записи сна, собранные кнопками «Ложусь спать» → «Я проснулся», помечаются `auto = true`:
  на графике они рисуются контуром, а оценку можно поставить позже кнопкой «Оценить».
- Новая таблетка из мастера автоматически заводится в каталоге (MainViewModel.save), если
  записи с таким названием ещё нет.
- Клавиатура: `windowSoftInputMode=adjustResize` в манифесте, `@color/window_bg`
  (values + values-night) как `android:windowBackground` и Surface на всё окно в MainActivity —
  иначе под клавиатурой видна чёрная полоса.
- Нижняя кнопка главного экрана — один слот на цикл: «Я проснулся», пока день не начат,
  и «Ложусь спать», пока идёт. Блок «Отчёт · Советы · Туториал» — последний `item` ленты (после трекеров),
  прячется настройкой `Settings.showHomeActions`.
- В макетах виджетов можно использовать только классы с аннотацией `@RemoteView`
  (LinearLayout, RelativeLayout, FrameLayout, TextView, Button, ImageView…). `Space` и `View`
  запрещены: виджет перестаёт добавляться вообще.
- Виджетов два: `PillWidgetProvider` (макет widget_pills) и `PillWidgetWideProvider`
  (widget_pills_wide с подстроками `widget_sub1/2` и кнопкой «Выпил»). Логика одна — `PillWidgetProvider.refresh`
  рисует каждому свой макет; обе строки приёмов показываются в обоих вариантах.
- Фон виджета — `ImageView widget_bg` под содержимым: цвет `setInt(bg, "setColorFilter", …)`, прозрачность
  `setInt(bg, "setImageAlpha", …)`, цвет текста — `WidgetStyle.lightText`. `setBackgroundColor` не использовать:
  теряются скруглённые углы. `widget_bg.xml` остаётся бирюзовым — превью в системном списке рисует XML без кода.
  Любая настройка виджета заканчивается `PillWidgetProvider.refresh(context)`.
- Настройки виджета — свой экран `WidgetSettingsScreen` (маршрут `setup/widget`), пункт меню — `SettingsNavCard`.
  Предпросмотр берёт строки из `PillWidgetProvider.loadData()` (suspend, общий с самим виджетом). Режима текста «авто»
  нет: `Settings.widgetText` читает старое `auto` как `WidgetStyle.textModeFor(color)`; палитра `WidgetStyle.presets`
  ↔ `S.widgetColorNames` по индексу (тест).
- Схема дня на главной — `buildTimelineNodes()` (чистая функция, с тестом) + `DayTimeline` (ui/DayTimeline.kt), отдельная
  карточка под карточкой дня. Новый тип события дня = значение `TimelineKind` + ветки иконки и подписи в `TimelineNodeView`.
  Подпись таблетки — только `timelinePillLabel(name, doseInfo)`; тап по кружку → `onPillTap(medId)` → подсветка карточки
  (`highlightMedId`, индекс для прокрутки считает число элементов перед списком — новый `item` перед карточками = +1 там).
- Точки прогресса набора — `setStatuses(set, size)` (MainViewModel.kt, тест) + `SetDots`; строка «Приём N из M» осталась
  только как `contentDescription`.
- Дозировка и количество на карточке, в итоге мастера и на виджете — только `s.amountFact(amount, form, doseInfo)`
  («10 мг × 2 таб.»); метка формы словами — только для своей формы (не из `MED_FORMS`). Калории — внутри метки «после еды».
- Порядок таблеток — `ReorderDialog` (стрелки) из меню долгого нажатия; перетаскивания в `LazyColumn` нет и возвращать его
  не надо: `detectDragGestures` + `animateItem` конфликтовали с прокруткой («телепорт»).
- Счётчик «N из M» на карточке — через срез `currentSet(doses, size)` (MainViewModel.kt): набор — по номерам
  `indexInDay`, а не по модулю выпитых; «по необходимости» считает все приёмы дня. Серия дней — `streakDays()`.
- Из UI виджет обновляется `PillWidgetProvider.refreshAsync(context)`: `refresh` блокирует поток запросом к базе.
- Имена кнопок в текстах: RU «Подъём», «Сон», «Еда», «Выпито», «Принять сейчас»; EN "I woke up", "Sleep", "Ate",
  "Taken", "Take now". Формы без рода («Поел», «Лёг», «Выпил» — нельзя). Форма выпуска в тексте — `s.formName(form)`.
- Пункт чек-листа доставки `StepCard(done: Boolean?)`: `null` — нейтральный значок для непроверяемого или
  необязательного пункта; красный — только для обязательного и не выданного.
- История версий — `ui/Changelog.kt`, открывается пунктом «Что нового» и нажатием на строку версии внизу настроек
  (в окне сначала только `CHANGELOG.first()`). Новый релиз = запись сверху с датой; невыпущенная версия — с пустой датой.
- Меню настроек сгруппировано подписями `SettingsGroup`; новый пункт кладётся в свою группу, а не в конец списка.
- Служебные уведомления («заканчиваются», «курс закончился», «день закрыт») спрашивают свой выключатель
  (`Settings.notifyLowStock/notifyCourseDone/notifyDayDone`) на месте отправки. Напоминания о приёмах выключателя не имеют.
- Деактивированная таблетка не исчезает навсегда: экран архива (`ArchiveScreen`) зовёт `Planner.restoreFromArchive`
  (курс считается заново от сегодня) и `purgeFromArchive`. Новое поле таблетки, которое нельзя восстанавливать как есть,
  правится там же.
- Подписи на `Canvas` (графики) задаются в sp через `Density.chartTextPx`, а не пикселями: иначе системный крупный
  шрифт не действует на цифры графика.
- Главная имеет два режима карточек (`Settings.homeCompact`); новая информация на
  карточке должна учитывать оба.

## UI/UX & Compose Guidelines

### UI & Layout Rules:
- **No text truncation bugs:** Never allow multi-line chips to break words mid-letter. Always specify `maxLines = 1`, `softWrap = false`, and appropriate text overflow or use flexible 2x2 grids.
- **Progressive Disclosure:** Do NOT show numeric TextFields (like custom quantity) if a preset chip is selected. Only show manual input fields when "Другое / Свой вариант" is active.
- **Visual Feedback:** All preview cards (e.g. Step 3 in wizard) must use the actual domain Card composable with sample state.
- **Touch Targets:** Minimum 48.dp for all clickable elements.
- **Safe Area & AppBars:** Always respect Scaffold contentPadding and WindowInsets. Never let scrolled content go under transparent status bars without solid elevation/background.

### Compose Code Quality:
- Use Material 3 (`androidx.compose.material3`) tokens for colors and typography; avoid hardcoded hex colors.
- Mark all UI state classes with `@Immutable` or `@Stable`.
- Avoid passing raw ViewModels deep into the component tree; pass state and event lambdas.

## Документация рядом с кодом

- [FEATURES.md](FEATURES.md) — список всего, что умеет приложение, разбитый по разделам,
  плюс раздел «как это заказывалось» с требованиями из переписки. Он нужен для ручной
  проверки: по нему сверяют, что фича на месте и не сломалась.
- **Любая заметная для пользователя фича или её изменение = правка FEATURES.md в том же
  коммите.** Если фича исчезла или переехала — строку не удаляют молча, а переписывают.
- CLAUDE.md отвечает за инварианты кода, FEATURES.md — за поведение приложения.
  Не дублируйте: технические детали в FEATURES.md не нужны, списки фич в CLAUDE.md — тоже.

## Тесты

- `./gradlew.bat :app:testDebugUnitTest` — JUnit 4 для чистой логики без Android: строки `RU`/`EN`,
  `mealSatisfied`, `currentSet`, `setStatuses`, `streakDays`, `buildTimelineNodes`/`timelinePillLabel`, `amountFact`,
  `visitReminderMoments`, `WidgetStyle`. Новая чистая функция = тест
  рядом в `app/src/test/java/…` (тот же пакет). Compose и Room в юнит-тестах недоступны — логику из них выносить.
- Инструментальные тесты (`app/src/androidTest`): миграции с каждой версии (`MigrationTest`) и круговорот бэкапа
  (`BackupRoundTripTest`). Компилируются в CI (`assembleDebugAndroidTest`), запускаются на устройстве
  (`connectedDebugAndroidTest`). Меняешь схему или `Backup` — правь их в том же коммите.
- Неиспользуемые ключи `S` удаляются (скрипт-проверка: ключ не встречается как `.key` вне Lang.kt и не нужен
  default-методам интерфейса). Мёртвые строки требуют перевода при каждой правке и вводят в заблуждение.

## Сборка и релиз

- R8 включён. Если что-то падает только в release — проверь `isMinifyEnabled=false`;
  подтвердится — добавь keep-правило в proguard-rules.pro, а не выключай R8.
- Релиз подписан `release.jks` (пароли в keystore.properties, оба в .gitignore).
  **Файл ключа терять нельзя** — без него не выпустить обновление.
- Сборка: `./gradlew.bat assembleRelease`; проверка подписи —
  `apksigner verify DoseDay-<версия>-release.apk` (имя задаёт `applicationVariants` в build.gradle.kts).

## Чек-лист перед сдачей изменения

1. Все новые строки — в Lang.kt, RU + EN.
2. Крупная фича — слайд туториала (RU/EN + иконка).
3. Новый `OutlinedTextField` — `colors = fieldColors()`.
4. Новая сущность/поле БД → Backup.kt (export + import).
5. Новый ресивер → манифест + BootReceiver.
6. Мутация расписания → заканчивается `rescheduleAlarms()`.
7. Новая фича → строка в FEATURES.md.
8. Заметная фича → запись в ui/Changelog.kt.
9. Чистая логика → юнит-тест; `:app:testDebugUnitTest` зелёный.
10. `assembleDebug` без warnings (`Select-String "^w: file"`), затем `assembleRelease`.
11. В ответе пользователю: что не проверено на устройстве.
