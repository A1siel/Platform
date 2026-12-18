package kz.rymbek.platform.common.base.feature.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.konform.validation.ValidationError
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kz.rymbek.platform.common.base.model.interfaces.HasValidator
import org.orbitmvi.orbit.OrbitContainer
import org.orbitmvi.orbit.OrbitContainerHost
import org.orbitmvi.orbit.SettingsBuilder
import org.orbitmvi.orbit.blockingIntent
import org.orbitmvi.orbit.orbitContainer
import org.orbitmvi.orbit.syntax.Syntax

abstract class MviViewModel<
        INTERNAL_STATE : Any,
        EXTERNAL_STATE : Any,
        EVENT : Any,
        SIDE_EFFECT : Any,
        >(
    initialState: INTERNAL_STATE,
    transformState: (INTERNAL_STATE) -> EXTERNAL_STATE,
    buildSettings: SettingsBuilder.() -> Unit = {},
) : ViewModel(), OrbitContainerHost<INTERNAL_STATE, EXTERNAL_STATE, SIDE_EFFECT> {

    final override val container: OrbitContainer<
            INTERNAL_STATE,
            EXTERNAL_STATE,
            SIDE_EFFECT,
            > = viewModelScope.orbitContainer(
        initialState = initialState,
        transformState = transformState,
        buildSettings = buildSettings,
        onCreate = {
            onCreate()
        },
    )

    /**
     * Единая точка входа.
     */
    abstract fun onEvent(event: EVENT)

    fun onSideEffect(sideEffect: SIDE_EFFECT) {
        intent {
            postSideEffect(sideEffect)
        }
    }

    protected open suspend fun Syntax<INTERNAL_STATE, SIDE_EFFECT>.onCreate() = Unit

    /**
     * Обновление состояния из внешнего контекста.
     *
     * Не использовать внутри существующего intent.
     */
    protected fun updateStateAsync(
        transform: INTERNAL_STATE.() -> INTERNAL_STATE,
    ): Job = intent {
        reduce {
            state.transform()
        }
    }

    /**
     * Обновление состояния из внешнего контекста.
     *
     * Не использовать внутри существующего intent.
     */
    protected fun updateStateBlocking(
        transform: INTERNAL_STATE.() -> INTERNAL_STATE,
    ): Unit = blockingIntent {
        reduce {
            state.transform()
        }
    }

    /**
     * Параллельный запуск независимых задач.
     *
     * Все задачи являются частью одного структурированного
     * жизненного цикла родительской корутины.
     */
    protected suspend fun launchAll(
        vararg tasks: suspend () -> Unit,
    ) = coroutineScope {
        tasks.forEach { task ->
            launch {
                task()
            }
        }
    }

    /* Валидация */
    protected open fun validation(
        onValid: suspend Syntax<INTERNAL_STATE, SIDE_EFFECT>.() -> Unit,
    ) = Unit

    protected suspend fun <T : HasValidator<T>> Syntax<INTERNAL_STATE, SIDE_EFFECT>.validation(
        model: T,
        copyErrors: INTERNAL_STATE.(List<ValidationError>) -> INTERNAL_STATE,
        onValid: suspend Syntax<INTERNAL_STATE, SIDE_EFFECT>.() -> Unit,
    ) {
        val result = model.validator(model)
        if (result.errors.isNotEmpty()) {
            reduce { state.copyErrors(result.errors) }
        } else {
            onValid()
        }
    }
}

abstract class SimpleMviViewModel<
        STATE : Any,
        EVENT : Any,
        SIDE_EFFECT : Any,
        >(
    initialState: STATE,
    buildSettings: SettingsBuilder.() -> Unit = {},
) : MviViewModel<STATE, STATE, EVENT, SIDE_EFFECT>(
    initialState = initialState,
    transformState = { it },
    buildSettings = buildSettings,
)
