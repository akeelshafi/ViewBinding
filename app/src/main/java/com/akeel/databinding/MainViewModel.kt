package com.akeel.databinding

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _quoteLiveData = MutableLiveData("What you gave is what you get")
    val quoteLiveData: LiveData<String> = _quoteLiveData

    fun updateQuote() {
        _quoteLiveData.value = "You will see it when you believe it"
    }
}