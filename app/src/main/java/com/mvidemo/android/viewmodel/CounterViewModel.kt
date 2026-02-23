package com.mvidemo.android.viewmodel

import androidx.lifecycle.ViewModel
import com.mvidemo.android.event.CounterEvent
import com.mvidemo.android.state.CounterState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {

    var state = MutableStateFlow(CounterState())
        private set

    fun event(event: CounterEvent) {
        when (event) {
            CounterEvent.Decrement -> {
                if (state.value.count == 0)
                    return
                state.update {
                    it.copy(count = it.count - 1)
                }
            }

            CounterEvent.Increment -> {
                state.update {
                    it.copy(count = it.count + 1)
                }
            }
        }
    }
}