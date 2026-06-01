package com.example.outpost.screen.dashboard

import android.app.Activity
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.example.outpost.R
import com.example.outpost.data.models.WorkoutRecord
import com.example.outpost.data.models.repository.WorkoutRepo

class WorkoutDetailActivity : Activity() {

    private var timer: CountDownTimer? = null
    private var isRunning = false
    private var timeLeftMillis: Long = 0
    private var totalDurationMillis: Long = 0
    private var repCount = 0
    private var defaultReps = 0

    private lateinit var tvWorkoutName: TextView
    private lateinit var tvWorkoutType: TextView
    private lateinit var tvTimer: TextView
    private lateinit var tvRepCount: TextView
    private lateinit var btnStartPause: Button
    private lateinit var btnAddRep: Button
    private lateinit var btnReset: Button
    private lateinit var btnFinish: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout_detail)

        // ── Read extras ────────────────────────────────────────────────────
        val name        = intent.getStringExtra("name")        ?: "Workout"
        val type        = intent.getStringExtra("type")        ?: "General"
        val durationStr = intent.getStringExtra("duration")    ?: "0 mins"
        defaultReps     = intent.getIntExtra("defaultReps", 0)
        repCount        = defaultReps

        // Parse duration string like "45 mins" → milliseconds
        val minutes = durationStr.filter { it.isDigit() }.toLongOrNull() ?: 0L
        totalDurationMillis = minutes * 60 * 1000
        timeLeftMillis      = totalDurationMillis

        // ── Bind views ─────────────────────────────────────────────────────
        tvWorkoutName = findViewById(R.id.tvDetailName)
        tvWorkoutType = findViewById(R.id.tvDetailType)
        tvTimer       = findViewById(R.id.tvTimer)
        tvRepCount    = findViewById(R.id.tvRepCount)
        btnStartPause = findViewById(R.id.btnStartPause)
        btnAddRep     = findViewById(R.id.btnAddRep)
        btnReset      = findViewById(R.id.btnReset)
        btnFinish     = findViewById(R.id.btnFinish)

        tvWorkoutName.text = name
        tvWorkoutType.text = type
        updateTimerDisplay()

        // Show/hide rep controls
        if (defaultReps > 0) {
            tvRepCount.text = "Reps: $repCount"
            tvRepCount.visibility = android.view.View.VISIBLE
            btnAddRep.visibility  = android.view.View.VISIBLE
        } else {
            tvRepCount.visibility = android.view.View.GONE
            btnAddRep.visibility  = android.view.View.GONE
        }

        // ── Button listeners ───────────────────────────────────────────────
        btnStartPause.setOnClickListener {
            if (isRunning) pauseTimer() else startTimer()
        }

        btnAddRep.setOnClickListener {
            repCount++
            tvRepCount.text = "Reps: $repCount"
        }

        btnReset.setOnClickListener {
            resetTimer()
        }

        btnFinish.setOnClickListener {
            finishWorkout(name, type, minutes)
        }
    }

    // ── Timer logic ────────────────────────────────────────────────────────

    private fun startTimer() {
        if (timeLeftMillis == 0L) return

        timer = object : CountDownTimer(timeLeftMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftMillis = millisUntilFinished
                updateTimerDisplay()
            }

            override fun onFinish() {
                timeLeftMillis = 0
                isRunning = false
                btnStartPause.text = "Start"
                updateTimerDisplay()
                Toast.makeText(
                    this@WorkoutDetailActivity,
                    "Time's up! Great work 💪",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }.start()

        isRunning = true
        btnStartPause.text = "Pause"
    }

    private fun pauseTimer() {
        timer?.cancel()
        isRunning = false
        btnStartPause.text = "Resume"
    }

    private fun resetTimer() {
        timer?.cancel()
        isRunning = false
        timeLeftMillis = totalDurationMillis
        repCount = defaultReps
        btnStartPause.text = "Start"
        updateTimerDisplay()
        if (defaultReps > 0) tvRepCount.text = "Reps: $repCount"
    }

    private fun updateTimerDisplay() {
        val minutes = (timeLeftMillis / 1000) / 60
        val seconds = (timeLeftMillis / 1000) % 60
        tvTimer.text = String.format("%02d:%02d", minutes, seconds)
    }

    // ── Save record & go back ──────────────────────────────────────────────

    private fun finishWorkout(name: String, type: String, durationMinutes: Long) {
        timer?.cancel()

        val elapsed = ((totalDurationMillis - timeLeftMillis) / 1000 / 60)
            .coerceAtLeast(1)   // count at least 1 min so the record is meaningful

        WorkoutRepo.addRecord(
            WorkoutRecord(
                workoutName     = name,
                workoutType     = type,
                durationMinutes = elapsed,
                reps            = if (defaultReps > 0) repCount else 0
            )
        )

        Toast.makeText(this, "Workout saved! 🎉", Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}