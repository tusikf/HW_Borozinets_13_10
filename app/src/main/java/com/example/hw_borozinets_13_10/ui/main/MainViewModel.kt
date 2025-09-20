package com.example.hw_borozinets_13_10.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _state = MutableStateFlow<State>(State.Success)
    val state = _state.asStateFlow()

    fun onButtonClick() {
        viewModelScope.launch {
            _state.value = State.Loading
            delay(10000)
            _state.value = State.Success
        }

        }

    }

