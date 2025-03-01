package enp.oneroot.marketplace.core.presentation.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Observes a [Flow] of events and triggers a callback for each emitted event.
 *
 * This composable is designed to handle one-time events emitted from a [Flow]. It leverages
 * [LaunchedEffect] and [Lifecycle.repeatOnLifecycle] to ensure that the collection of events
 * only happens when the associated lifecycle owner is in the [Lifecycle.State.STARTED] state or above.
 *
 * **Key Features:**
 * - **Lifecycle Awareness:** Automatically starts and stops collecting events based on the
 *   lifecycle state of the current composable.
 * - **Main-Safe:** Uses `withContext(Dispatchers.Main.immediate)` to ensure the `onEvent` callback
 *   is always invoked on the main thread, preventing UI update issues.
 * - **Event Handling:**  Each event emitted by the [Flow] is passed to the `onEvent` callback.
 * - **Recomposition Keys:**  Uses `key1` and `key2` as keys for the [LaunchedEffect], allowing
 *   restarts when these values change.
 *
 * **When to Use:**
 * - Handling errors that are to be displayed as a toast.
 *
 * **Note:**
 * - The [Flow] should emit events that represent actions or states, not continuous data streams.
 * - Make sure to handle events in your `onEvent` lambda efficiently, as it runs on the main thread.
 *
 * @param events The [Flow] of events to observe.
 * @param key1 An optional key to trigger recomposition when it changes.
 * @param key2 An optional key to trigger recomposition when it changes.
 * @param onEvent The callback function invoked for each emitted event.
 */
@Composable
fun <T> ObserveAsEvents(
	events: Flow<T>,
	key1: Any? = null,
	key2: Any? = null,
	onEvent: (T) -> Unit,
){
	val lifecycleOwner = LocalLifecycleOwner.current
	LaunchedEffect(lifecycleOwner.lifecycle, key1, key2) {
		lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
			withContext(Dispatchers.Main.immediate) {
				events.collect(onEvent)
			}
		}
	}
}