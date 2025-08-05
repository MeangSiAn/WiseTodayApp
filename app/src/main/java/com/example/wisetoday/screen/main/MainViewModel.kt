package com.example.wisetoday.screen.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.wisetoday.BaseViewModel
import com.example.wisetoday.data.model.AdviceResponse
import com.example.wisetoday.repository.AdviceRepository
import kotlinx.coroutines.launch

class MainViewModel : BaseViewModel() {
    private val repository = AdviceRepository()


    private val _advice = MutableLiveData<AdviceResponse>()
    val advice: LiveData<AdviceResponse> get() = _advice

    fun getTodayAdvice() {
        viewModelScope.launch {
            repository.getAdvice().run {
                _advice.postValue(this)
            }
        }
    }
}