package com.fittrackpro.app.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FitTrackDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(workoutEntry: WorkoutEntry)

    @Delete
    suspend fun deleteWorkout(workoutEntry: WorkoutEntry)

    @Query("SELECT * FROM workout_entries ORDER BY date DESC, id DESC")
    fun getAllWorkouts(): LiveData<List<WorkoutEntry>>

    @Query("SELECT * FROM workout_entries WHERE date = :date ORDER BY id DESC")
    fun getWorkoutsByDate(date: String): LiveData<List<WorkoutEntry>>

    @Query("SELECT * FROM workout_entries WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getWorkoutsBetweenDates(startDate: String, endDate: String): LiveData<List<WorkoutEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBodyWeight(bodyWeightEntry: BodyWeightEntry)

    @Delete
    suspend fun deleteBodyWeight(bodyWeightEntry: BodyWeightEntry)

    @Query("SELECT * FROM body_weight_entries ORDER BY date DESC, id DESC")
    fun getAllBodyWeights(): LiveData<List<BodyWeightEntry>>

    @Query("SELECT * FROM body_weight_entries WHERE date = :date ORDER BY id DESC")
    fun getBodyWeightsByDate(date: String): LiveData<List<BodyWeightEntry>>

    @Query("SELECT * FROM body_weight_entries WHERE date >= :startDate ORDER BY date ASC, id ASC")
    fun getBodyWeightsSince(startDate: String): LiveData<List<BodyWeightEntry>>
}
