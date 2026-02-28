package com.example.mision04

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PasswordViewModel : ViewModel() {
    private val _fortaleza = MutableLiveData<String>()
    val fortaleza: LiveData<String> = _fortaleza

    fun evaluarPassword(password: String) {
        val longitud = password.length
        when {
            longitud == 0 -> _fortaleza.value = ""
            longitud < 5 -> _fortaleza.value = "Corta"
            longitud in 5..10 -> _fortaleza.value = "Media"
            else -> _fortaleza.value = "Fuerte"
        }
    }
}