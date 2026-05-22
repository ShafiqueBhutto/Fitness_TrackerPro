package com.fittrackpro.app.ui.progress

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.fittrackpro.app.data.BodyWeightEntry
import com.fittrackpro.app.data.FitTrackDatabase
import com.fittrackpro.app.data.FitTrackRepository
import com.fittrackpro.app.data.WorkoutEntry
import com.fittrackpro.app.util.DateUtils
import kotlinx.coroutines.launch

class ProgressViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FitTrackRepository
    val recentBodyWeights: LiveData<List<BodyWeightEntry>>
    val weeklyWorkouts: LiveData<List<WorkoutEntry>>

    init {
        val dao = FitTrackDatabase.getDatabase(application).fitTrackDao()
        repository = FitTrackRepository(dao)
        recentBodyWeights = repository.getBodyWeightsSince(DateUtils.daysAgo(30))
        weeklyWorkouts = repository.getWorkoutsBetweenDates(DateUtils.startOfWeek(), DateUtils.today())
    }

    fun logBodyWeight(weightKg: Double) {
        viewModelScope.launch {
            repository.insertBodyWeight(
                BodyWeightEntry(
                    weightKg = weightKg,
                    date = DateUtils.today()
                )
            )
        }
    }
}
