package kz.rymbek.platform.common.base.feature.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.OrbitContainer
import org.orbitmvi.orbit.OrbitContainerHost
import org.orbitmvi.orbit.SettingsBuilder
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
) : ViewModel(),
    OrbitContainerHost<INTERNAL_STATE, EXTERNAL_STATE, SIDE_EFFECT> {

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

    abstract fun onEvent(event: EVENT)

    protected open suspend fun Syntax<
        INTERNAL_STATE,
        SIDE_EFFECT,
    >.onCreate() = Unit

    protected inline fun updateState(
        crossinline transform: INTERNAL_STATE.() -> INTERNAL_STATE,
    ) = intent {
        reduce { state.transform() }
    }

    protected suspend fun launchAll(vararg blocks: suspend () -> Unit) = coroutineScope {
        blocks.forEach { block -> launch { block() } }
    }

    /**
     * Утилита для Paging + cachedIn(viewModelScope).
     *  - Проксировать поток в scope ViewModel для корректного кеширования.
     */
    protected inline fun <T : Any, R> Flow<PagingData<T>>.cachedInVm(
        action: (Flow<PagingData<T>>) -> R,
    ): R = action(this.cachedIn(viewModelScope))

    protected inline fun <T : Any, M : Any, R> Flow<PagingData<T>>.cachedInVm(
        noinline mapper: (T) -> M,
        action: (Flow<PagingData<M>>) -> R,
    ): R = action(
        this.map { it.map(mapper) }
            .cachedIn(viewModelScope)
    )

    fun <T : Any, R : Any> Flow<PagingData<T>>.mapPaging(
        transform: (T) -> R
    ): Flow<PagingData<R>> = map { it.map(transform) }
}

/** Экран, где состояние для UI совпадает с внутренним. */
abstract class SimpleMviViewModel<S : Any, E : Any, F : Any>(
    initialState: S,
    buildSettings: SettingsBuilder.() -> Unit = {},
) : MviViewModel<S, S, E, F>(
    initialState = initialState,
    transformState = { it },
    buildSettings = buildSettings,
)
