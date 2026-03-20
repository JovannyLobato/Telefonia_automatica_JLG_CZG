package com.example.telefonia_jlg_czg.receiver
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import android.telephony.TelephonyManager
import android.util.Log

private var smsSent = false

class CallReceiver : BroadcastReceiver() {
    // Aquí puedes implementar la lógica para recibir llamadas entrantes y enviar mensajes
    override fun onReceive(context: Context, intent: Intent) {
        Log.d("CALL_RECEIVER", "Receiver activado") // El mensaje se mostrará en el Logcat
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)// Extrae el estado de la llamada
        if (state == TelephonyManager.EXTRA_STATE_RINGING && !smsSent) { // Si la llamada está entrante y no se ha enviado el mensaje
            val incomingNumber =
                intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER) // Obtiene el número de teléfono de la llamada entrante

            val prefs =
                context.getSharedPreferences("auto_sms", Context.MODE_PRIVATE) // Obtiene las preferencias compartidas

            val savedNumber = prefs.getString("numero", "") // Obtiene el número de teléfono guardado en las preferencias
            val message = prefs.getString("mensaje", "") // Obtiene el mensaje guardado en las preferencias
            Log.d("CALL_RECEIVER", "$incomingNumber") // El mensaje se mostrará en el Logcat
            Log.d("CALL_RECEIVER", "$savedNumber") // El mensaje se mostrará en el Logcat
            /*if (incomingNumber == savedNumber) {
            }

             */
                val smsManager = SmsManager.getDefault() // Obtiene el gestor de mensajes SMS por defecto

                smsManager.sendTextMessage( // Envia el mensaje SMS al número de teléfono guardado
                    savedNumber, // El número de teléfono guardado
                    null,  // El puerto SIM por defecto
                    message, // el mensaje a enviar
                    null, //
                    null
                )

            smsSent = true // Marca el mensaje como enviado
        }
        if (state == TelephonyManager.EXTRA_STATE_IDLE) { // Si la llamada termina
            smsSent = false // Resetea el estado del mensaje como no enviado
        }
    }
}