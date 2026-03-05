package com.example.telefonia_jlg_czg.receiver
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import android.telephony.TelephonyManager
import android.util.Log

private var smsSent = false

class CallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        Log.d("CALL_RECEIVER", "Receiver activado")
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)

        if (state == TelephonyManager.EXTRA_STATE_RINGING && !smsSent) {

            val incomingNumber =
                intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

            val prefs =
                context.getSharedPreferences("auto_sms", Context.MODE_PRIVATE)

            val savedNumber = prefs.getString("numero", "")
            val message = prefs.getString("mensaje", "")
            Log.d("CALL_RECEIVER", "$incomingNumber")
            Log.d("CALL_RECEIVER", "$savedNumber")
            /*if (incomingNumber == savedNumber) {
            }

             */
                val smsManager = SmsManager.getDefault()

                smsManager.sendTextMessage(
                    savedNumber,
                    null,
                    message,
                    null,
                    null
                )

            smsSent = true
        }
        if (state == TelephonyManager.EXTRA_STATE_IDLE) {
            smsSent = false
        }
    }
}