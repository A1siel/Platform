package kz.rymbek.platform.common.base.feature.form

import io.konform.validation.Validation
import io.konform.validation.ValidationError
import kz.rymbek.platform.common.base.feature.architecture.ErrorState
import kz.rymbek.platform.common.base.model.interfaces.HasValidator

/**
 * Состояние экрана с формой.
 *
 * Модель меняем через [reduceModel], проверяем и сохраняем через [validateModel].
 */
interface FormUiState<M : HasValidator<M>, S : Any> : ErrorState, HasValidator<M> {

    /** Текст здесь может отставать от ввода. Модель вместе с введённым текстом возвращает [toModel]. */
    val model: M

    /** Переопределяем, если на форме есть текстовые поля. */
    val fields: FormTextFields<M>
        get() = FormTextFields(model)

    /** Правила модели. Переопределяем, если правилам нужны данные экрана. */
    override val validator: Validation<M>
        get() = model.validator

    fun withModel(model: M): S

    fun withErrors(errors: List<ValidationError>): S

    fun toModel(): M = fields.applyTo(model)
}
