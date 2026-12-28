package kz.rymbek.platform.common.base.navigation

import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.runtime.withFrameMillis
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator

/**
 * Create a navigation state that persists config changes and process death.
 *
 * @param startKey - the starting top level key.
 * @param topLevelKeys - the top level keys, each of which gets its own sub stack.
 * @param deepLinkKey - optional deep link key to use as the initial destination of the [startKey]
 * sub stack.
 */
@Composable
fun rememberNavigationState(
    startKey: NavKey,
    topLevelKeys: Set<NavKey>,
    deepLinkKey: NavKey? = null,
): NavigationState {
    val topLevelStack = rememberNavBackStack(startKey)
    val subStacks = topLevelKeys.associateWith { key ->
        val firstKey = if (key == startKey && deepLinkKey != null) deepLinkKey else key
        rememberNavBackStack(firstKey)
    }

    return remember(startKey, topLevelKeys) {
        NavigationState(
            startKey = startKey,
            topLevelStack = topLevelStack,
            subStacks = subStacks,
        )
    }
}

/**
 * State holder for navigation state.
 *
 * @param startKey - the starting navigation key. The user will exit the app through this key.
 * @param topLevelStack - the top level back stack. It holds only top level keys.
 * @param subStacks - the back stacks for each top level key
 */
class NavigationState(
    val startKey: NavKey,
    val topLevelStack: NavBackStack<NavKey>,
    val subStacks: Map<NavKey, NavBackStack<NavKey>>,
) {
    val currentTopLevelKey: NavKey by derivedStateOf { topLevelStack.last() }

    val topLevelKeys
        get() = subStacks.keys

    @get:VisibleForTesting
    val currentSubStack: NavBackStack<NavKey>
        get() = subStacks[currentTopLevelKey]
            ?: error("Sub stack for $currentTopLevelKey does not exist")

    @get:VisibleForTesting
    val currentKey: NavKey by derivedStateOf { currentSubStack.last() }

    val isAtTopLevel: Boolean by derivedStateOf { currentSubStack.size == 1 }
}

/**
 * Convert NavigationState into NavEntries.
 */
@Composable
fun NavigationState.toEntries(
    entryProvider: (NavKey) -> NavEntry<NavKey>,
): SnapshotStateList<NavEntry<NavKey>> {
    val decoratedEntries = subStacks.mapValues { (_, stack) ->
        val decorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
            rememberViewModelStoreNavEntryDecorator<NavKey>(),
            rememberTouchGuardNavEntryDecorator<NavKey>(),
        )
        rememberDecoratedNavEntries(
            backStack = stack,
            entryDecorators = decorators,
            entryProvider = entryProvider,
        )
    }

    return topLevelStack
        .flatMap { decoratedEntries[it] ?: emptyList() }
        .toMutableStateList()
}

/**
 * Не отдаёт экрану лишние касания:
 * - пока он закрывается: при переходе он ещё лежит сверху и ловит нажатия;
 * - сразу после открытия: второе касание предназначалось кнопке прошлого экрана.
 */
@Composable
private fun <T : Any> rememberTouchGuardNavEntryDecorator(): NavEntryDecorator<T> = remember {
    NavEntryDecorator { entry ->
        val lifecycle = LocalLifecycleOwner.current.lifecycle
        var shownAt by remember { mutableLongStateOf(Long.MAX_VALUE) }

        // Отсчёт от первого кадра: на медленном планшете экран появляется не сразу.
        LaunchedEffect(Unit) { shownAt = withFrameMillis { it } }

        Box(
            modifier = Modifier.pointerInput(lifecycle) {
                awaitPointerEventScope {
                    while (true) {
                        val touches = awaitPointerEvent(PointerEventPass.Initial).changes
                        val isClosing = !lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)
                        val isJustOpened = touches.any {
                            it.uptimeMillis - shownAt < viewConfiguration.doubleTapTimeoutMillis
                        }
                        if (isClosing || isJustOpened) {
                            touches.forEach { it.consume() }
                        }
                    }
                }
            },
            propagateMinConstraints = true,
        ) {
            entry.Content()
        }
    }
}
