package com.company.islami.home.tabs.radio

import android.util.Log
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.company.islami.datasource.ApiManager
import com.company.islami.datasource.RadiosItem
import kotlinx.coroutines.Dispatchers

class RadioViewModel:ViewModel() {

     val radioLiveData = MutableLiveData<List<RadiosItem?>?>()
    val loadingLiveData  =MutableLiveData<Boolean>(false)
    val errorLiveData  =MutableLiveData<String>()

    init {
        getRadiosList()
    }
    private fun getRadiosList() {
        viewModelScope.launch(Dispatchers.IO) {
            loadingLiveData.postValue(true)
            kotlin.runCatching {
                ApiManager.getWebServices().getRadios()
            }.onSuccess { data ->
                radioLiveData.postValue(data.radios)
            }.onFailure { exception ->
                errorLiveData.postValue(exception.localizedMessage)
                Log.e("error", exception.localizedMessage ?: "Unknown error")
            }.also {
                loadingLiveData.postValue(false)
            }
        }
    }
}