package com.example.telefonia_jlg_czg.viewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.telefonia_jlg_czg.data.AutoSMSRepository

class AutoSMSViewModel(
    private val repository: AutoSMSRepository
) : ViewModel() {

    var phoneNumber = mutableStateOf("") // Estado para el número de teléfono
        private set

    var message = mutableStateOf("") // Estado para el mensaje
        private set

    fun loadData() { // Carga los datos del repositorio
        phoneNumber.value = repository.getNumber() // Actualiza el número de teléfono
        message.value = repository.getMessage() // Actualiza el mensaje
    }

    fun updatePhoneNumber(value: String) { // Actualiza el número de teléfono
        phoneNumber.value = value // Actualiza el estado del número de teléfono
    }

    fun updateMessage(value: String) { // Actualiza el mensaje
        message.value = value // Actualiza el estado del mensaje
    }

    fun saveData() { // Guarda los datos en el repositorio con los valores actuales
        repository.saveData( // Guarda los datos en el repositorio con los valores actuales del número de teléfono y el mensaje
            phoneNumber.value,
            message.value
        )
    }
}