package com.example.outpost.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.example.outpost.R
import com.example.outpost.data.models.WorkoutModel

class WorkoutAdapter(
    private val context: Context,
    private val workoutList: ArrayList<WorkoutModel>
) : BaseAdapter() {

    override fun getCount() = workoutList.size
    override fun getItem(position: Int) = workoutList[position]
    override fun getItemId(position: Int) = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_workout, parent, false)

        val workout = workoutList[position]

        val tvName     = view.findViewById<TextView>(R.id.tvWorkoutName)
        val tvType     = view.findViewById<TextView>(R.id.tvWorkoutType)
        //val tvDuration = view.findViewById<TextView>(R.id.tvWorkoutDuration)

        tvName.text     = workout.name
        tvType.text     = workout.type
        //tvDuration.text = workout.duration   // show duration in the list card

        return view
    }
}