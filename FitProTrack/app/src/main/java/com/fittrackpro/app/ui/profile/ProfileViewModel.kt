package com.fittrackpro.app.ui.profile

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    val userName = MutableLiveData(preferences.getString(KEY_NAME, "") ?: "")
    val age = MutableLiveData(preferences.getString(KEY_AGE, "") ?: "")
    val height = MutableLiveData(preferences.getString(KEY_HEIGHT, "") ?: "")
    val weight = MutableLiveData(preferences.getString(KEY_WEIGHT, "") ?: "")
    val calorieGoal = MutableLiveData(preferences.getString(KEY_CALORIE_GOAL, "") ?: "")
    val waterCups = MutableLiveData(preferences.getInt(KEY_WATER_CUPS, 0))

    fun saveProfile(name: String, age: String, height: String, weight: String, calorieGoal: String) {
        preferences.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_AGE, age)
            .putString(KEY_HEIGHT, height)
            .putString(KEY_WEIGHT, weight)
            .putString(KEY_CALORIE_GOAL, calorieGoal)
            .apply()

        userName.value = name
        this.age.value = age
        this.height.value = height
        this.weight.value = weight
        this.calorieGoal.value = calorieGoal
    }

    fun setWaterCups(cups: Int) {
        val clampedCups = cups.coerceIn(0, 8)
        preferences.edit().putInt(KEY_WATER_CUPS, clampedCups).apply()
        waterCups.value = clampedCups
    }

    companion object {
        const val PREFS_NAME = "fittrack_profile"
        const val KEY_WATER_CUPS = "water_cups"

        private const val KEY_NAME = "name"
        private const val KEY_AGE = "age"
        private const val KEY_HEIGHT = "height"
        private const val KEY_WEIGHT = "weight"
        private const val KEY_CALORIE_GOAL = "calorie_goal"
    }
}
