package com.example.outpost.screen.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import com.example.outpost.R
import com.example.outpost.adapter.WorkoutAdapter
import com.example.outpost.data.models.WorkoutModel
import com.example.outpost.screen.profile.ProfileActivity

class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    private lateinit var listView: ListView
    private lateinit var workoutList: ArrayList<WorkoutModel>
    private lateinit var adapter: WorkoutAdapter

    private lateinit var btnAddWorkout: Button
    private lateinit var etWorkoutName: EditText
    private lateinit var stwelcome: TextView

    private lateinit var presenter: DashboardPresenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dash_board)

        username = intent.getStringExtra("Username")

        val btnMenu   = findViewById<Button>(R.id.btnMenu)
        stwelcome     = findViewById(R.id.stwelcome)
        listView      = findViewById(R.id.listViewWorkouts)
        btnAddWorkout = findViewById(R.id.btnAddWorkout)
        etWorkoutName = findViewById(R.id.etWorkoutName)

        presenter = DashboardPresenter(this)
        presenter.loadUser(username)

        // ── Hamburger / popup menu ───────────────────────────────────────────
        btnMenu.setOnClickListener {
            val popupMenu = PopupMenu(this, btnMenu)
            popupMenu.menu.add("Profile")
            popupMenu.menu.add("Log out")

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.title.toString()) {
                    "Profile" -> {
                        val intent = Intent(this, ProfileActivity::class.java)
                        intent.putExtra("Username", username)
                        startActivity(intent)
                        true
                    }
                    "Log out" -> {
                        finish()
                        true
                    }
                    else -> false
                }
            }
            popupMenu.show()
        }

        // ── Default workout catalogue ───────────────────────────────────────
        workoutList = arrayListOf(
            WorkoutModel("Trail Running", "Outdoor", "45 mins", defaultReps = 0),
            WorkoutModel("Treadmill",     "Indoor",  "30 mins", defaultReps = 0),
            WorkoutModel("Cycling",       "Outdoor", "60 mins", defaultReps = 0),
            WorkoutModel("Yoga",          "Indoor",  "40 mins", defaultReps = 0),
            WorkoutModel("Push-ups",      "Indoor",  "15 mins", defaultReps = 20),
            WorkoutModel("Jump Rope",     "Outdoor", "20 mins", defaultReps = 0),
            WorkoutModel("Sit-ups",       "Indoor",  "10 mins", defaultReps = 30)
        )

        adapter = WorkoutAdapter(this, workoutList)
        listView.adapter = adapter

        // ── Tap → open WorkoutDetailActivity ────────────────────────────────
        listView.setOnItemClickListener { _, _, position, _ ->
            val selected = workoutList[position]
            val intent = Intent(this, WorkoutDetailActivity::class.java)
            intent.putExtra("name",        selected.name)
            intent.putExtra("type",        selected.type)
            intent.putExtra("duration",    selected.duration)
            intent.putExtra("defaultReps", selected.defaultReps)
            intent.putExtra("Username",    username)
            startActivity(intent)
        }

        // ── Long-press → remove ─────────────────────────────────────────────
        listView.setOnItemLongClickListener { _, _, position, _ ->
            workoutList.removeAt(position)
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Workout removed", Toast.LENGTH_SHORT).show()
            true
        }

        // ── Add custom workout ──────────────────────────────────────────────
        btnAddWorkout.setOnClickListener {
            val name = etWorkoutName.text.toString().trim()
            if (name.isNotEmpty()) {
                workoutList.add(WorkoutModel(name, "General", "N/A", defaultReps = 0))
                adapter.notifyDataSetChanged()
                etWorkoutName.text.clear()
            } else {
                Toast.makeText(this, "Please enter a workout name!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun showWelcome(username: String) {
        stwelcome.text = "Hi, $username! 👋"
    }
}