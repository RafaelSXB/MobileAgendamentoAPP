package com.fabiana.naildesigner.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments ORDER BY id DESC")
    fun getAll(): Flow<List<Appointment>>

    @Insert
    suspend fun insert(appointment: Appointment): Long

    @Delete
    suspend fun delete(appointment: Appointment)

    @Query("SELECT * FROM appointments WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): Appointment?
}
