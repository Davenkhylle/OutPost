package com.example.outpost.data.models.repository

import com.example.outpost.data.models.WorkoutRecord
import java.util.Calendar

object WorkoutRepo {

    private val records = mutableListOf<WorkoutRecord>()

    fun addRecord(record: WorkoutRecord) {
        records.add(record)
    }

    fun getRecords(): List<WorkoutRecord> = records.toList()

    fun getTotalMinutes(): Long = records.sumOf { it.durationMinutes }

    fun getTotalReps(): Int = records.sumOf { it.reps }

    fun getTotalWorkouts(): Int = records.size

    fun getCurrentStreak(): Int {
        if (records.isEmpty()) return 0

        val activeDays = records
            .map { daysSinceEpoch(it.dateCompleted) }
            .toSortedSet()
            .toList()
            .reversed()

        val todayDay = daysSinceEpoch(System.currentTimeMillis())
        if (activeDays.first() < todayDay - 1) return 0  // gap — streak broken

        var streak = 1
        for (i in 0 until activeDays.size - 1) {
            if (activeDays[i] - activeDays[i + 1] == 1) streak++
            else break
        }
        return streak
    }

    private fun daysSinceEpoch(millis: Long): Int {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        return (millis / (1000 * 60 * 60 * 24)).toInt()
    }
}