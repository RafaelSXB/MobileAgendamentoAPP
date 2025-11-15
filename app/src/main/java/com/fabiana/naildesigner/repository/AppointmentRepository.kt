package com.fabiana.naildesigner.repository

import com.fabiana.naildesigner.data.Appointment
import com.fabiana.naildesigner.data.AppointmentDao
import kotlinx.coroutines.flow.Flow

class AppointmentRepository(private val dao: AppointmentDao) {
    fun all(): Flow<List<Appointment>> = dao.getAll()
    suspend fun add(a: Appointment) = dao.insert(a)
    suspend fun delete(a: Appointment) = dao.delete(a)
    suspend fun find(id: Long) = dao.findById(id)
}
