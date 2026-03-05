package com.example.telefonia_jlg_czg.viewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.telefonia_jlg_czg.data.AutoSMSRepository

class AutoSMSViewModel(
    private val repository: AutoSMSRepository
) : ViewModel() {

    var phoneNumber = mutableStateOf("")
        private set

    var message = mutableStateOf("")
        private set

    fun loadData() {
        phoneNumber.value = repository.getNumber()
        message.value = repository.getMessage()
    }

    fun updatePhoneNumber(value: String) {
        phoneNumber.value = value
    }

    fun updateMessage(value: String) {
        message.value = value
    }

    fun saveData() {
        repository.saveData(
            phoneNumber.value,
            message.value
        )
    }
}