package com.example.outpost.screen.profile

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageButton
import android.widget.ListView
import android.widget.TextView
import com.example.outpost.R
import com.example.outpost.data.models.repository.WorkoutRepo
import com.example.outpost.screen.login.LoginActivity
import java.text.SimpleDateFormat
import java.util.*

class ProfileActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val tvTotalWorkouts = findViewById<TextView>(R.id.tvTotalWorkouts)
        val tvTotalMinutes = findViewById<TextView>(R.id.tvTotalMinutes)
        val tvTotalReps = findViewById<TextView>(R.id.tvTotalReps)
        val tvStreak = findViewById<TextView>(R.id.tvStreak)
        val listHistory = findViewById<ListView>(R.id.listWorkoutHistory)
        val btnLogout = findViewById<Button>(R.id.btnLogoutProfile)

        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        val username = intent.getStringExtra("Username") ?: "Unknown"
        tvUsername.text = username

        // Stats
        tvTotalWorkouts.text =
            "Workouts done: ${WorkoutRepo.getTotalWorkouts()}"

        tvTotalMinutes.text =
            "Total minutes: ${WorkoutRepo.getTotalMinutes()} min"

        tvTotalReps.text =
            "Total reps: ${WorkoutRepo.getTotalReps()}"

        tvStreak.text =
            "🔥 Streak: ${WorkoutRepo.getCurrentStreak()} day(s)"

        // History
        val records = WorkoutRepo.getRecords().reversed()

        val dateFormat =
            SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        val historyItems = records.map { record ->

            val date =
                dateFormat.format(Date(record.dateCompleted))

            val repsText =
                if(record.reps > 0)
                    " • ${record.reps} reps"
                else
                    ""

            "${record.workoutName} • ${record.durationMinutes} min$repsText\n$date"
        }

        val historyAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            historyItems
        )

        listHistory.adapter = historyAdapter

        // Logout
        btnLogout.setOnClickListener {
            startActivity(
                Intent(this, LoginActivity::class.java)
            )
            finish()
        }
    }
}