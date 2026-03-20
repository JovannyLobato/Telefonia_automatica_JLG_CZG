package com.example.telefonia_jlg_czg

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager

class CallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {  // Método que se ejecuta cuando se recibe un intent de llamada entrante
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) // Obtiene el estado de la llamada entrante
        if (state == TelephonyManager.EXTRA_STATE_RINGING) { // Si la llamada está entrante

            val incomingNumber =
                intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER) // Obtiene el número de teléfono de la llamada entrante
            println("Llamada entrante de: $incomingNumber") // Imprime el número de teléfono de la llamada entrante en la consola

        }
    }
}