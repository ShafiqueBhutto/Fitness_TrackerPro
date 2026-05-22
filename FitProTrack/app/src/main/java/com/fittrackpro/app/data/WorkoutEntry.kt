package com.fittrackpro.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_entries")
data class WorkoutEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val exerciseName: String,
    val sets: Int,
    val reps: Int,
    val weightKg: Double,
    val date: String
)
