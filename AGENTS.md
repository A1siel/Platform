# Правила для проектов на `platform`

- Действует для нового и переписываемого кода.
- О конкретном проекте: его `AGENTS.md` и HANDOFF.
- Правило мешает задаче: спросить владельца.
- Поменялось правило или базовый класс: поправить этот файл в том же шаге.
- Держать файл короче 20 000 байт: вместе с корневым `AGENTS.md` Antigravity читает 24 000.
- Новый проект: скопировать в корень `AGENTS.md`, `CLAUDE.md` и `.editorconfig` из готового и переписать в первом всё о проекте.
- В скобках после имени модуль из папки `common`. Версии библиотек: `gradle/platformLibs.versions.toml`. Имена в примерах условные.

## Как работаем

1. Отвечать по-русски, имена классов и термины оставлять на английском.
2. Состояние работ хранит `docs/architecture/HANDOFF.md` проекта. Прочитать его до начала и поправить в том же шаге.
3. До начала посмотреть `git status`: черновик мог оставить другой агент.
4. Экраны переводим шагами: один экран или группа одинаковых. Сначала короткий план, код после согласия владельца. Согласие на шаг не действует на следующий.
5. До правок прочитать готовый экран того же типа и выписать поведение старого.
6. Нашли проблему: записать в HANDOFF и сказать. Исправлять только с согласия.
7. В конце пройти раздел «Перед сдачей».
8. Коммитит и пушит владелец.
9. `platform` лежит в отдельном репозитории, его берут несколько проектов. Без отдельного согласия ничего в нём не переименовывать и не удалять.

## Состав экрана

```
navigation/      ключ XKey, Navigator.navigateToX(), entry<XKey> { XRoute(…) }
ui/              XRoute, XScreen, XContent
viewmodel/       XViewModel, event/XEvent, event/XSideEffect, state/XUiState
XFeatureModule   @ComponentScan @Module @Configuration
```

| Файл | Отвечает за | Чего в нём нет |
|---|---|---|
| `XRoute` | состояние, камера, сообщения, единственный `collectSideEffect` | вёрстки |
| `XScreen` | каркас: `AppScaffold`, верхняя панель, кнопки | ViewModel |
| `XContent` | содержимое экрана, приватные `XItem` | сортировки, вычислений, поиска ошибок |
| `XViewModel` | события, загрузка, сохранение | `Navigator`, toast, `Context` |
| `XUiState` | данные, тексты ошибок, флаги | полей без значения по умолчанию |

- Всё `internal`, кроме ключа, функций навигации и Koin-модуля.
- Порядок параметров: `XRoute(onNavigateX, viewModel)`, `XScreen(uiState, onEvent, onSideEffect)`, `XContent(scaffoldPadding, uiState, onEvent, onSideEffect)`. Ненужный параметр не передаём.
- ViewModel создаёт запись навигации: `koinViewModel { parametersOf(it) }`. Ключ приходит в конструктор через `@InjectedParam`.
- Если модуль разделён на `api` и `impl`, ключ и `navigateToX` лежат в `api`.

## ViewModel

```kotlin
@KoinViewModel
internal class StreetFormViewModel(
    @InjectedParam key: StreetFormKey,
    private val streetRepository: StreetRepository,
) : SimpleMviViewModel<StreetFormUiState, StreetFormEvent, StreetFormSideEffect>(
    initialState = StreetFormUiState(),
) {
    private val id = key.id

    override fun onEvent(event: StreetFormEvent) {
        when (event) {
            StreetFormEvent.SaveClicked -> save()
            is StreetFormEvent.PhotoTaken -> updatePhotos { listOf(event.path) + it }
            is StreetFormEvent.DeletePhotoClicked -> updatePhotos { it.deleteItem(event.index) }
        }
    }

    override suspend fun Syntax<StreetFormUiState, StreetFormSideEffect>.onCreate() {
        loadStreet()
    }

    private suspend fun loadStreet() = subIntent {
        if (id != null) {
            val street = streetRepository.get(id)
            reduceModel { street }
        }
    }

    private fun updatePhotos(transform: (List<String>) -> List<String>) = intent {
        reduceModel { copy(photos = transform(photos)) }
    }

    private fun save() = intent {
        validateModel { street ->
            streetRepository.save(street)
            postSideEffect(StreetFormSideEffect.NavigateBack)
        }
    }
}
```

- Базовый класс `SimpleMviViewModel` (`base:feature`). `MviViewModel` с отдельным состоянием для UI берём только по решению владельца.
- `onEvent`: плоский `when`, одна строка на событие.
- Шаги `onCreate`: `private suspend fun … = subIntent { }`. Последним `launchAll(::observeA, ::observeB)` запускает подписки: код после него не выполнится.
- Каждая работа с репозиторием вынесена в отдельную функцию.
- `viewModelScope` нужен только для `cachedIn`.

## События и эффекты

```kotlin
internal sealed interface StreetFormEvent {
    data object SaveClicked : StreetFormEvent
    data class PhotoTaken(val path: String) : StreetFormEvent
    data class DeletePhotoClicked(val index: Int) : StreetFormEvent
}

internal sealed interface StreetFormSideEffect {
    data object NavigateBack : StreetFormSideEffect
    data object LaunchCamera : StreetFormSideEffect
}

// XRoute
val uiState by viewModel.collectAsState()
val cameraPermission = rememberPermissions(PermissionConstants.CAMERA)
val camera = rememberCameraLauncher(
    onSuccess = { path, _ -> viewModel.onEvent(StreetFormEvent.PhotoTaken(path)) },
)
viewModel.collectSideEffect { sideEffect ->
    when (sideEffect) {
        StreetFormSideEffect.NavigateBack -> onNavigateBack()
        StreetFormSideEffect.LaunchCamera -> cameraPermission.requestPermissions { camera.launch() }
    }
}
StreetFormScreen(
    uiState = uiState,
    onEvent = viewModel::onEvent,
    onSideEffect = viewModel::onSideEffect,
    appSnackbarState = cameraPermission.appSnackbarState,
)
```

- Событие говорит, что произошло: `SaveClicked`, `DeleteConfirmed`, `PhotoTaken`. Команды вроде `Save` и `ShowQrCode` не подходят.
- Эффект говорит экрану, что сделать: `NavigateBack`, `NavigateToX`, `ShowMessage`, `LaunchCamera`.
- Это два плоских интерфейса без общих предков и групп `Update`/`Action`. Внутри только данные, без лямбд.
- Переход без условий экран отправляет сам: `onSideEffect(XSideEffect.NavigateBack)`. После работы отправляет ViewModel: `postSideEffect(…)`.
- Навигация идёт через эффект: его получает `XRoute` и вызывает `onNavigateX`. `Navigator` известен только модулю приложения, в `XScreen` и `XContent` колбэков навигации нет.
- Диалог, загрузка и результат операции хранятся в состоянии. Диалог, который не касается ViewModel, держит `rememberSaveable` в `XContent`.
- Если событий нет: пустой `XEvent` и `override fun onEvent(event: XEvent) = Unit`.

## Список с подгрузкой

```kotlin
// XUiState
val streets: Flow<PagingData<StreetListUi>> = flowOf(PagingData.empty())

// XViewModel, шаг onCreate
private suspend fun loadStreets() = subIntent {
    val streets = streetRepository.observePaged().cachedIn(viewModelScope)
    reduce { state.copy(streets = streets) }
}

// XContent
val streets = uiState.streets.collectAsLazyPagingItems()
AppLazyVerticalGrid(contentPadding = scaffoldPadding) {
    pagingItems(
        items = streets,
        key = { it.id },
    ) { index, item -> StreetItem(…) }
}
```

- Порядок строк задаёт репозиторий.
- Ход и результат операции: поле `ResultFlow<T> = ResultFlow.Initial` (`core:architecture`), показывает `AppDialogStateScaffold`.

## Форма

Общий код лежит в пакете `form` модуля `base:feature`.

```kotlin
internal data class StreetFormUiState(
    override val model: StreetUi = StreetUi(),
    override val fields: StreetFormFields = StreetFormFields(model),
    override val errors: List<ValidationError> = emptyList(),
) : FormUiState<StreetUi, StreetFormUiState> {
    override fun withModel(model: StreetUi) = copy(model = model)
    override fun withErrors(errors: List<ValidationError>) = copy(errors = errors)

    val nameError: String? get() = errors.errorAt(StreetUi::name)
}

internal class StreetFormFields(model: StreetUi) : FormTextFields<StreetUi>(model) {
    val name = text(StreetUi::name) { copy(name = it) }
}

data class StreetUi(
    val name: String = "",
    val latitude: Double? = null,
    val photos: List<String> = emptyList(),
) : HasValidator<StreetUi> {
    override val validator
        get() = Validation {
            StreetUi::name { notBlank() hint "Необходимо указать название" }
            StreetUi::latitude required {
                hint = "Координаты не определены"
                latitudeRange()
            }
        }
}
```

- Ввод и выборы меняют модель через `reduceModel`, сохранение идёт через `validateModel`: в блоке модель с текущим текстом. В остальных местах берём `state.toModel()`. Проверка по кнопке, текст сохраняем без `trim`.
- Внутри `reduceModel { }` имя без точки берётся из модели: `copy(userId = userId)` ничего не изменит. Одноимённое поле ViewModel прочитать в переменную до блока.
- Двойное касание отбрасывается само: второе «Сохранить» в `validateModel`, касания на переходе в `toEntries()`. `isSaving` и блокировка кнопок не нужны.
- Одна кнопка «Сохранить» работает с одной моделью, две модели объединяет общая: `Parent::child { run(child.validator) }`. Разные кнопки: разные ViewModel.
- Nullable field: `val note = text({ it.note.orEmpty() }) { copy(note = it.ifEmpty { null }) }`.
- Зависимый справочник: `map { it.model.categoryId }.distinctUntilChanged().flatMapLatest { directory.getItems(categoryId = it) }`. При смене родителя очистить зависимые поля через `reduceModel`, список обновить через `reduce`.
- Проверка по справочнику: переопределить `validator` в `XUiState`, использовать её данные в `Validation { if (…) { … } }`.
- Готовые правила (`base:model`): `greaterThan`, `latitudeRange`, `longitudeRange`, `finiteDecimal`, `positiveNumber`, `requiredPositiveDecimal`.
- Тексты ошибок и флаги вроде `isNew`: геттеры в `XUiState`.

## UI

- Компоненты `App*` (`core:design`). Обёртка нужна каждому компоненту Compose: те же слоты и параметры, готовый вариант отдельной перегрузкой. Недостающую добавить, неиспользуемую не удалять.
- Отступы `PlatformPaddings`: `element` 4, `default` 8, `section` 16, `content` 24, `large` 32, `screen` 48. Остальное: `PlatformIconSize`, `PlatformImageSize`, `PlatformItemWidth`, `PlatformBorders`, `PlatformAlpha`, `PlatformAspectRatio`.
- Текст: `MaterialTheme.typography`. Цвет: `MaterialTheme.colorScheme`. Чисел `dp`, `sp` и своих цветов в экранах нет.
- Поле ввода: текст из `fields`, ошибка из геттера, остальное из `model`. Два поля в строке: `AppRow(verticalAlignment = Alignment.Top)`.
- Дата в модели: момент `Instant`, день `LocalDate`. Текст в `XContent` делают `toDateText()` и `toDateTimeText()`.
- Каркас собираем в `XScreen` из мелких компонентов. Общих экранов с шапкой и кнопками не делаем.
- Над клавиатурой содержимое поднимает `AppScaffold`, `imePadding` не нужен.

| Нужно | Уже есть |
|---|---|
| камера | `rememberCameraLauncher` (`core:activity`) |
| разрешения | `rememberPermissions` (`core:permission`) |
| сейчас, пояс | `DateUtils` (`core:date`) |
| выбор даты | `AppDatePickerDialog` |
| snackbar | `rememberAppSnackbarState`, `AppSnackbarHost` |
| изменить список в состоянии | `addItem`, `editItem`, `deleteItem`, `toggle` (`base:feature`) |

## Форматирование

```kotlin
AppCard(
    onClick = onClick,
    modifier = Modifier.fillMaxWidth(),
) {
    AppOutlinedTextField(
        state = uiState.fields.name,
        modifier = Modifier
            .fillMaxWidth()
            .padding(PlatformPaddings.default),
        supportingText = validationSupportingText(uiState.nameError),
        isError = uiState.nameError != null,
    )
}
```

- Строка до 100 знаков. Лямбда в скобках одной строкой, если помещается.
- Аргументы, параметры и вызовы в цепочке `Modifier`: один пишем в строку, от двух каждый с новой строки, в конце запятая. Аргументы без имён, как в `maxOf(a, b)`, остаются в строке.
- Порядок аргументов как в объявлении функции.
- `content` пишем после скобок: `AppRow { … }`, а не `AppRow(content = { … })`. `onClick` и слоты вроде `topBar` передаём в скобках по имени.
- Параметры компонента: обязательные, `modifier: Modifier = Modifier`, необязательные, `content`.
- Тип параметра лямбды не пишем: `{ scaffoldPadding -> }`. `it` только в короткой лямбде без вложенных.
- `1f`, а не `1F`.
- Остальное по Kotlin Coding Conventions и Android Kotlin Style Guide.

## Чем заменить старое

| Старое | Новое |
|---|---|
| `OrbitViewModel` | `SimpleMviViewModel` |
| `init { }`, `launchIn(viewModelScope)` | шаги `onCreate` с `subIntent` |
| `handleAction`, `handleUpdate`, `handleNavigation` | `onEvent` |
| `IEvent.Action`, `IEvent.Update`, `IEvent.SideEffect` | `XEvent` и `XSideEffect` |
| `reduceAsync`, `reduceBlocking` | `intent { reduce { } }` |
| `UpdateField { copy(…) }` для текста | поле в `FormTextFields` |
| `UpdateField { copy(…) }` для выбора и переключателей | событие с данными, например `CategorySelected(id)`, и `reduceModel` |
| `validation(…) { }` | `validateModel { model -> }` |
| `cachedInVm { reduce { … } }` | `cachedIn(viewModelScope)` до `reduce` |
| `AppOutlinedTextFieldValidation` | `AppOutlinedTextField` и `validationSupportingText` |
| toast во ViewModel | эффект `ShowMessage` |

## Отклонено

Не предлагать, пока владелец не вернётся к теме.

- Arrow вместо Konform. Проверка и сброс ошибки при вводе.
- Отдельный интерфейс для команд, которые UI отправляет сам (`FromUi`).
- Навигация из UI мимо ViewModel (`XNavigation`), удаление публичного `onSideEffect`, глобальный диспетчер навигации, навигатор через `CompositionLocal`.
- Дополнительные слои формы: `FormState`, `FormErrors`, `applyModel`, внутреннее и внешнее состояние, перечисление полей с общим построителем UI.
- `validate() ?: return@intent` и `exclusiveIntent`: неудобно читать. `locationLock`: рано усложнять.
- Базовые классы и обёртки: `BaseRoute`, `MviScreen`, `OrbitFormViewModel`, `FormTextField` (урезает `AppOutlinedTextField`), `open fun validation`, `updateStateAsync`, `updateStateBlocking`, общий запуск камеры для всех экранов.
- Путь к файлу вместо индекса в событиях с фото: индексы совпадают.

## Особенности библиотек

Orbit:
- `onCreate` запускается при первой подписке или первом `intent`, а не в конструкторе.
- Код в `intent` выполняется на фоновом потоке. `TextFieldState` можно менять только на главном, `reduceModel` делает это сам.
- `state` читаем внутри `reduce`, а не до него, иначе пропадут изменения соседних `intent`. Там только вычисляем: блок может выполниться дважды.
- Общего обработчика ошибок нет: исключение в `intent` роняет приложение.

Konform:
- `errorAt(Model::field)` сравнивает саму ссылку: ошибку со строковым путём или из другой модели не найдёт.
- Вложенное поле: `errorAt(Parent::child, Child::field)`. Поле в списке: `errorAt(Parent::items, index, Item::field)`.

## Перед сдачей

1. В изменённых модулях не осталось старого. Искать: `IEvent|OrbitViewModel|reduceAsync|reduceBlocking|blockingIntent|cachedInVm|UpdateField|AppOutlinedTextFieldValidation|launchIn|\.dp|content = \{|\dF\b|: PaddingValues ->|\(\w+ = .*, \w+ =`.
2. Собираются модуль и приложение, в которое он входит.
3. Все события, переходы, сообщения и тексты ошибок старого экрана на месте. Каждое отличие названо владельцу.
4. HANDOFF проекта поправлен.
