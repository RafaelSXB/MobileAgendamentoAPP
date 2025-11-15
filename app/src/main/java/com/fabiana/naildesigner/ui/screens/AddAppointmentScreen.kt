package com.fabiana.naildesigner.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.fabiana.naildesigner.AppointmentViewModel
import java.text.SimpleDateFormat
import java.util.*

class TimeVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val trimmed = if (text.text.length >= 4) text.text.substring(0..3) else text.text
        var out = ""
        for (i in trimmed.indices) {
            out += trimmed[i]
            if (i == 1) out += ":"
        }

        val offsetTranslator = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                if (offset <= 1) return offset
                if (offset <= 4) return offset + 1
                return 5
            }

            override fun transformedToOriginal(offset: Int): Int {
                if (offset <= 2) return offset
                if (offset <= 5) return offset - 1
                return 4
            }
        }

        return TransformedText(AnnotatedString(out), offsetTranslator)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAppointmentScreen(vm: AppointmentViewModel, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf<Long?>(null) }
    var time by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    val showDatePicker = remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Novo Agendamento") }) }
    ) { paddingValues ->
        Column(Modifier.padding(paddingValues).padding(16.dp)) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nome do Cliente") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
            )
            Spacer(Modifier.height(8.dp))

            val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            OutlinedTextField(
                value = selectedDate?.let { dateFormatter.format(Date(it)) } ?: "",
                onValueChange = { },
                readOnly = true,
                label = { Text("Data") },
                modifier = Modifier.fillMaxWidth().clickable { showDatePicker.value = true },
                leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) }
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = time,
                onValueChange = {
                    if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                        time = it
                    }
                },
                label = { Text("Hora (HHmm)") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                visualTransformation = TimeVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = service,
                onValueChange = { service = it },
                label = { Text("Serviço") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Brush, contentDescription = null) }
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Observações (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) }
            )
            Spacer(Modifier.height(16.dp))

            Row {
                Button(onClick = {
                    val dateStr = selectedDate?.let { dateFormatter.format(Date(it)) } ?: ""
                    val formattedTime = if(time.length == 4) "${time.substring(0,2)}:${time.substring(2,4)}" else ""

                    if (name.isNotBlank() && dateStr.isNotBlank() && formattedTime.isNotBlank() && service.isNotBlank()) {
                        val dateTime = "$dateStr $formattedTime"
                        vm.addAppointment(name, dateTime, service, if (notes.isBlank()) null else notes)
                        onBack()
                    }
                }) {
                    Text("Salvar")
                }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = onBack) { Text("Cancelar") }
            }
        }
    }

    if (showDatePicker.value) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = System.currentTimeMillis())
        DatePickerDialog(
            onDismissRequest = { showDatePicker.value = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedDate = datePickerState.selectedDateMillis
                    showDatePicker.value = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker.value = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
