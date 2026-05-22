package com.fittrackpro.app.ui.workout

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.fittrackpro.app.data.WorkoutEntry
import com.fittrackpro.app.databinding.ItemWorkoutBinding
import java.util.Locale

class WorkoutAdapter(
    private val onLongPress: (WorkoutEntry) -> Unit
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    private val items = mutableListOf<WorkoutEntry>()

    fun submitList(workouts: List<WorkoutEntry>) {
        items.clear()
        items.addAll(workouts)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkoutViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class WorkoutViewHolder(
        private val binding: ItemWorkoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(workoutEntry: WorkoutEntry) {
            binding.exerciseNameText.text = workoutEntry.exerciseName
            binding.setsRepsText.text = "${workoutEntry.sets} sets x ${workoutEntry.reps} reps"
            binding.weightText.text = String.format(Locale.getDefault(), "%.1f kg", workoutEntry.weightKg)
            binding.root.setOnLongClickListener {
                onLongPress(workoutEntry)
                true
            }
        }
    }
}
