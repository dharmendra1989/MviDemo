package com.mvidemo.android.event

sealed class CounterEvent {
    data object Increment : CounterEvent()
    data object Decrement : CounterEvent()
}