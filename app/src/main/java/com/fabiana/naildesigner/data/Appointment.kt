package com.fabiana.naildesigner.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class Appointment(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val clientName: String,
    val dateTime: String,
    val service: String,
    val notes: String?
)
