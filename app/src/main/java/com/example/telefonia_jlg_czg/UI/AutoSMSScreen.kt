package com.example.telefonia_jlg_czg.UI
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.telefonia_jlg_czg.viewmodel.AutoSMSViewModel

@Composable
fun AutoSMSScreen(viewModel: AutoSMSViewModel) {

    val phoneNumber by viewModel.phoneNumber
    val message by viewModel.message
    Spacer(modifier = Modifier.height(16.dp))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Número a responder")

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { viewModel.updatePhoneNumber(it) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Mensaje automático")

        OutlinedTextField(
            value = message,
            onValueChange = { viewModel.updateMessage(it) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { viewModel.saveData() }
        ) {
            Text("Guardar configuración")
        }

    }
}