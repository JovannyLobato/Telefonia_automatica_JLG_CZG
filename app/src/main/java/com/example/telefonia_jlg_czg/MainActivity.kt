package com.example.telefonia_jlg_czg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.telefonia_jlg_czg.UI.AutoSMSScreen
import com.example.telefonia_jlg_czg.data.AutoSMSRepository
import com.example.telefonia_jlg_czg.viewmodel.AutoSMSViewModel
import android.Manifest
import androidx.core.app.ActivityCompat
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.READ_PHONE_STATE,
                Manifest.permission.SEND_SMS
            ),
            1
        )

        val repository = AutoSMSRepository(this)
        val viewModel = AutoSMSViewModel(repository)

        viewModel.loadData()

        setContent {
            AutoSMSScreen(viewModel)
        }
    }
}



@Composable
fun AutoSMSUI() {

    var phoneNumber by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Número a responder")

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Mensaje automático")

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {

            println("Número guardado: $phoneNumber")
            println("Mensaje guardado: $message")

        }) {
            Text("Guardar")
        }
    }
}