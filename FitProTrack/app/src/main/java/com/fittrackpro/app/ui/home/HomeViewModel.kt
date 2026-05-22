package com.fittrackpro.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.fittrackpro.app.data.FitTrackDatabase
import com.fittrackpro.app.data.FitTrackRepository
import com.fittrackpro.app.data.WorkoutEntry
import com.fittrackpro.app.util.DateUtils

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FitTrackRepository
    val todayWorkouts: LiveData<List<WorkoutEntry>>

    init {
        val dao = FitTrackDatabase.getDatabase(application).fitTrackDao()
        repository = FitTrackRepository(dao)
        todayWorkouts = repository.getWorkoutsByDate(DateUtils.today())
    }
}
