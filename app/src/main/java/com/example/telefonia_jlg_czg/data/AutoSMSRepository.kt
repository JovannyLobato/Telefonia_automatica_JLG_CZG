package com.example.telefonia_jlg_czg.data
import android.content.Context

class AutoSMSRepository(private val context: Context) {

    private val prefs =
        context.getSharedPreferences("auto_sms", Context.MODE_PRIVATE)

    fun saveData(number: String, message: String) {

        prefs.edit()
            .putString("numero", number)
            .putString("mensaje", message)
            .apply()

    }

    fun getNumber(): String {
        return prefs.getString("numero", "") ?: ""
    }

    fun getMessage(): String {
        return prefs.getString("mensaje", "") ?: ""
    }
}