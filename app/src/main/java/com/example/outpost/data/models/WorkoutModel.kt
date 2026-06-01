package com.example.outpost.data.models

data class WorkoutModel(
    val name: String,
    val type: String,
    val duration: String,           // e.g. "45 mins"
    val defaultReps: Int = 0        // 0 means rep-less (timed only); >0 shows rep counter
)