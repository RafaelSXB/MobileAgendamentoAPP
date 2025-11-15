package com.fabiana.naildesigner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fabiana.naildesigner.AppointmentViewModel
import com.fabiana.naildesigner.data.Appointment
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(vm: AppointmentViewModel, id: Long, onBack: ()->Unit) {
    val scope = rememberCoroutineScope()
    var appointment by remember { mutableStateOf<Appointment?>(null) }

    LaunchedEffect(id) {
        appointment = vm.findById(id)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Detalhes") }) }) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            appointment?.let { a ->
                Column(Modifier.padding(16.dp)) {
                    Text("Cliente: ${a.clientName}", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Serviço: ${a.service}")
                    Spacer(Modifier.height(8.dp))
                    Text("Data/Hora: ${a.dateTime}")
                    Spacer(Modifier.height(8.dp))
                    Text("Observações: ${a.notes ?: "-"}")
                    Spacer(Modifier.height(16.dp))
                    Row {
                        Button(onClick = {
                            scope.launch { vm.deleteAppointment(a); onBack() }
                        }) { Text("Remover") }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(onClick = onBack) { Text("Voltar") }
                    }
                }
            } ?: Box(Modifier.fillMaxSize().padding(16.dp)) { Text("Carregando...") }
        }
    }
}
