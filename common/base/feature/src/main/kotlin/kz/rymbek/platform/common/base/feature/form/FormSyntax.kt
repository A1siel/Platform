package kz.rymbek.platform.common.base.feature.form

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kz.rymbek.platform.common.base.feature.viewmodel.MviViewModel
import kz.rymbek.platform.common.base.model.interfaces.HasValidator
import org.orbitmvi.orbit.syntax.Syntax
import kotlin.time.Duration.Companion.milliseconds

/** Сколько после записи не принимаем повтор: второе касание приходит через 0,2–0,4 секунды. */
private val SUBMISSION_COOLDOWN = 500.milliseconds

/**
 * Меняет модель формы и сразу показывает изменения в текстовых полях:
 *
 * ```
 * reduceModel { copy(latitude = location.latitude) }
 * ```
 *
 * [transform] получает модель вместе с введённым текстом, поэтому ввод не теряется.
 */
suspend fun <M : HasValidator<M>, S : FormUiState<M, S>, SE : Any> Syntax<S, SE>.reduceModel(
    transform: M.() -> M,
) = withContext(Dispatchers.Main.immediate) {
    // Текст полей читаем и меняем на главном потоке: там же, где его вводит пользователь.
    reduce { state.withModel(state.toModel().transform()) }
    state.fields.fill(state.model)
}

/**
 * Проверяет форму и обновляет ошибки на экране. [onValid] вызывается, только если ошибок нет,
 * и получает ту самую модель, которая прошла проверку:
 *
 * ```
 * validateModel { street -> streetRepository.save(actId = actId, street = street) }
 * ```
 *
 * Двойное касание кнопки сохраняет один раз: пока идёт первый вызов, остальные ничего не делают.
 * Сохранение удалось, если [onValid] вернулся без исключения. После ошибки проверки
 * или исключения повторить можно сразу.
 */
context(viewModel: MviViewModel<*, *, *, *>)
suspend fun <M : HasValidator<M>, S : FormUiState<M, S>, SE : Any> Syntax<S, SE>.validateModel(
    onValid: suspend (M) -> Unit,
) {
    if (!viewModel.submissionMutex.tryLock()) return

    try {
        val form = state.withModel(state.toModel())
        val result = form.validator(form.model)

        reduce { state.withErrors(result.errors) }

        if (result.isValid) {
            onValid(form.model)
            // «Скопировать» оставляет форму открытой: второе касание придёт уже после записи.
            delay(SUBMISSION_COOLDOWN)
        }
    } finally {
        viewModel.submissionMutex.unlock()
    }
}
