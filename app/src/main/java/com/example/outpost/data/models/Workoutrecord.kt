package com.example.outpost.data.models

data class WorkoutRecord(
    val workoutName: String,
    val workoutType: String,
    val durationMinutes: Long,
    val reps: Int,
    val dateCompleted: Long = System.currentTimeMillis()
)