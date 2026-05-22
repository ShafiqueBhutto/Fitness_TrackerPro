package com.fittrackpro.app.ui.workout

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.fittrackpro.app.data.FitTrackDatabase
import com.fittrackpro.app.data.FitTrackRepository
import com.fittrackpro.app.data.WorkoutEntry
import com.fittrackpro.app.util.DateUtils
import kotlinx.coroutines.launch

class WorkoutViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FitTrackRepository
    val todayWorkouts: LiveData<List<WorkoutEntry>>

    init {
        val dao = FitTrackDatabase.getDatabase(application).fitTrackDao()
        repository = FitTrackRepository(dao)
        todayWorkouts = repository.getWorkoutsByDate(DateUtils.today())
    }

    fun addWorkout(exerciseName: String, sets: Int, reps: Int, weightKg: Double) {
        viewModelScope.launch {
            repository.insertWorkout(
                WorkoutEntry(
                    exerciseName = exerciseName,
                    sets = sets,
                    reps = reps,
                    weightKg = weightKg,
                    date = DateUtils.today()
                )
            )
        }
    }

    fun deleteWorkout(workoutEntry: WorkoutEntry) {
        viewModelScope.launch {
            repository.deleteWorkout(workoutEntry)
        }
    }
}
