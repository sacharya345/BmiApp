package com.example.bmiapp

import android.annotation.SuppressLint
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BmiViewModel : ViewModel() {

    private val _heightText = MutableStateFlow("")
    val heightText: StateFlow<String> = _heightText

    private val _weightText = MutableStateFlow("")
    val weightText: StateFlow<String> = _weightText

    @SuppressLint("DefaultLocale")
    fun getBmiResult(): String {
        val height = _heightText.value.toDoubleOrNull()
        val weight = _weightText.value.toDoubleOrNull()

        return if (height != null && weight != null && height > 0) {
            val bmi = weight / (height * height)
            String.format("%.2f", bmi)
        } else {
            "0.00"
        }
    }

    fun updateHeight(newText: String) {
        _heightText.value = newText
    }

    fun updateWeight(newText: String) {
        _weightText.value = newText
    }

    fun clearAll() {
        _heightText.value = ""
        _weightText.value = ""
    }
}