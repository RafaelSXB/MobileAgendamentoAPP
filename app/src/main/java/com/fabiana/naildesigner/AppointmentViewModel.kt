package com.fabiana.naildesigner

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.fabiana.naildesigner.data.AppDatabase
import com.fabiana.naildesigner.data.Appointment
import com.fabiana.naildesigner.repository.AppointmentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppointmentViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val repo = AppointmentRepository(db.appointmentDao())

    val appointments: StateFlow<List<Appointment>> = repo.all()
        .map { it }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addAppointment(clientName: String, dateTime: String, service: String, notes: String?) {
        viewModelScope.launch {
            repo.add(Appointment(clientName = clientName, dateTime = dateTime, service = service, notes = notes))
        }
    }

    fun deleteAppointment(appointment: Appointment) {
        viewModelScope.launch {
            repo.delete(appointment)
        }
    }

    suspend fun findById(id: Long) = repo.find(id)
}
