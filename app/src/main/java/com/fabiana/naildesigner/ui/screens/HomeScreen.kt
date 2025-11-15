package com.fabiana.naildesigner.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.fabiana.naildesigner.AppointmentViewModel
import com.fabiana.naildesigner.data.Appointment
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HomeScreen(vm: AppointmentViewModel, onAdd: () -> Unit, onDetails: (Long) -> Unit) {
    val items = vm.appointments.collectAsState().value

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Agendamento")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Header()
            if (items.isEmpty()) {
                Box(
                    Modifier.fillMaxSize().padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Nenhum agendamento. Clique no ‘+’ para adicionar.")
                }
            } else {
                LazyColumn(modifier = Modifier.padding(horizontal = 8.dp)) {
                    items(items) { ap ->
                        AppointmentRow(ap, onClick = { onDetails(ap.id) })
                    }
                }
            }
        }
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Brush,
            contentDescription = "Logo",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = "Fabiana NailDesigner",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun AppointmentRow(a: Appointment, onClick: () -> Unit) {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val appointmentDate = try { sdf.parse(a.dateTime) } catch (e: Exception) { null }

    val now = Calendar.getInstance().time
    val tomorrow = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }.time

    val cardColors = when {
        appointmentDate == null -> CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
        appointmentDate.before(now) -> CardDefaults.outlinedCardColors(
            containerColor = Color(0xFFC8E6C9),
            contentColor = Color(0xFF2E7D32)
        )
        appointmentDate.before(tomorrow) -> CardDefaults.outlinedCardColors(
            containerColor = Color(0xFFFFF9C4),
            contentColor = Color(0xFF6D4C41)
        )
        else -> CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
        colors = cardColors
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(a.clientName, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(4.dp))
            Text(a.service, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            Text(a.dateTime, style = MaterialTheme.typography.bodySmall)
        }
    }
}
