package com.example.hw_borozinets_13_10.ui.main

sealed class State {
    object Loading : State()
    object Success : State()
}