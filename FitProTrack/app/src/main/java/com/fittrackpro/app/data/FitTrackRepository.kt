package com.fittrackpro.app.data

import androidx.lifecycle.LiveData

class FitTrackRepository(private val dao: FitTrackDao) {
    fun getAllWorkouts(): LiveData<List<WorkoutEntry>> = dao.getAllWorkouts()

    fun getWorkoutsByDate(date: String): LiveData<List<WorkoutEntry>> = dao.getWorkoutsByDate(date)

    fun getWorkoutsBetweenDates(startDate: String, endDate: String): LiveData<List<WorkoutEntry>> {
        return dao.getWorkoutsBetweenDates(startDate, endDate)
    }

    suspend fun insertWorkout(workoutEntry: WorkoutEntry) = dao.insertWorkout(workoutEntry)

    suspend fun deleteWorkout(workoutEntry: WorkoutEntry) = dao.deleteWorkout(workoutEntry)

    fun getAllBodyWeights(): LiveData<List<BodyWeightEntry>> = dao.getAllBodyWeights()

    fun getBodyWeightsByDate(date: String): LiveData<List<BodyWeightEntry>> = dao.getBodyWeightsByDate(date)

    fun getBodyWeightsSince(startDate: String): LiveData<List<BodyWeightEntry>> = dao.getBodyWeightsSince(startDate)

    suspend fun insertBodyWeight(bodyWeightEntry: BodyWeightEntry) = dao.insertBodyWeight(bodyWeightEntry)

    suspend fun deleteBodyWeight(bodyWeightEntry: BodyWeightEntry) = dao.deleteBodyWeight(bodyWeightEntry)
}
