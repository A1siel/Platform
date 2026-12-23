package kz.rymbek.platform.common.base.feature.form

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd

/**
 * Текстовые поля формы. Создаём их из модели, поэтому её текст виден в полях сразу.
 * Каждое поле связано со своим свойством модели:
 *
 * ```
 * class StreetFormFields(model: ActStreetUi) : FormTextFields<ActStreetUi>(model) {
 *     val name = text(ActStreetUi::name) { copy(name = it) }
 * }
 * ```
 */
open class FormTextFields<M : Any>(private val initialModel: M) {

    private val bindings = mutableListOf<TextFieldBinding<M>>()

    /**
     * @param value откуда взять текст для поля.
     * @param update как записать введённый текст в модель. Текст записываем как есть, без trim и замен.
     */
    protected fun text(
        value: (M) -> String,
        update: M.(String) -> M,
    ): TextFieldState {
        val state = TextFieldState(initialText = value(initialModel))
        bindings += TextFieldBinding(state = state, value = value, update = update)
        return state
    }

    /** Модель вместе с введённым текстом. */
    internal fun applyTo(model: M): M =
        bindings.fold(model) { current, binding -> binding.applyTo(current) }

    /** Показывает в полях текст из модели. */
    internal fun fill(model: M) = bindings.forEach { binding -> binding.fill(model) }
}

private class TextFieldBinding<M : Any>(
    private val state: TextFieldState,
    private val value: (M) -> String,
    private val update: M.(String) -> M,
) {
    fun applyTo(model: M): M = model.update(state.text.toString())

    fun fill(model: M) {
        val text = value(model)
        // Совпадающий текст не трогаем, иначе курсор прыгнет в конец.
        if (!state.text.contentEquals(text)) {
            state.setTextAndPlaceCursorAtEnd(text)
        }
    }
}
