package com.hanyajasa.ceritanabidanrasul.viewmodel

import androidx.lifecycle.ViewModel
import com.hanyajasa.ceritanabidanrasul.data.Prophet

class ProphetViewModel : ViewModel() {
    private var _selectedProphet: Prophet? = null
    val selectedProphet: Prophet?
        get() = _selectedProphet

    fun selectProphet(prophet: Prophet) {
        _selectedProphet = prophet
    }

    override fun onCleared() {
        super.onCleared()
        _selectedProphet = null
    }
}
