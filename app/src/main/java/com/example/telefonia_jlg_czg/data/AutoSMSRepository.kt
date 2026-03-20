package com.example.telefonia_jlg_czg.data
import android.content.Context

class AutoSMSRepository(private val context: Context) {

    private val prefs =
        context.getSharedPreferences("auto_sms", Context.MODE_PRIVATE) // Obtiene las preferencias compartidas

    fun saveData(number: String, message: String) {  // Guarda el número y el mensaje en las preferencias

        prefs.edit()  // Edita las preferencias
            .putString("numero", number) // Guarda el número en las preferencias
            .putString("mensaje", message) // Guarda el mensaje en las preferencias
            .apply() // Aplica los cambios

    }

    fun getNumber(): String { // Obtiene el número guardado en las preferencias
        return prefs.getString("numero", "") ?: ""
    }

    fun getMessage(): String { // Obtiene el mensaje guardado en las preferencias
        return prefs.getString("mensaje", "") ?: ""
    }
}