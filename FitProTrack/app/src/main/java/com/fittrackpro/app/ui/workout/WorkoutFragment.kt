package com.fittrackpro.app.ui.workout

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.fittrackpro.app.R
import com.fittrackpro.app.databinding.DialogAddExerciseBinding
import com.fittrackpro.app.databinding.FragmentWorkoutBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.util.Locale

class WorkoutFragment : Fragment() {
    private var _binding: FragmentWorkoutBinding? = null
    private val binding get() = _binding!!
    private val viewModel: WorkoutViewModel by viewModels()
    private lateinit var workoutAdapter: WorkoutAdapter
    private var restTimer: CountDownTimer? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        createNotificationChannel()

        workoutAdapter = WorkoutAdapter { workout ->
            viewModel.deleteWorkout(workout)
            Toast.makeText(requireContext(), R.string.exercise_deleted, Toast.LENGTH_SHORT).show()
        }

        binding.workoutRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = workoutAdapter
        }

        binding.addExerciseFab.setOnClickListener { showAddExerciseDialog() }
        binding.restTimerButton.setOnClickListener { startRestTimer() }

        viewModel.todayWorkouts.observe(viewLifecycleOwner) { workouts ->
            workoutAdapter.submitList(workouts)
            binding.emptyWorkoutText.visibility = if (workouts.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun showAddExerciseDialog() {
        val dialogBinding = DialogAddExerciseBinding.inflate(layoutInflater)
        dialogBinding.setsPicker.minValue = 1
        dialogBinding.setsPicker.maxValue = 10
        dialogBinding.setsPicker.value = 3
        dialogBinding.repsPicker.minValue = 1
        dialogBinding.repsPicker.maxValue = 30
        dialogBinding.repsPicker.value = 10

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.add_exercise)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.save) { _, _ ->
                val name = dialogBinding.exerciseNameInput.text?.toString()?.trim().orEmpty()
                val weight = dialogBinding.weightInput.text?.toString()?.toDoubleOrNull() ?: 0.0
                if (name.isBlank()) {
                    Toast.makeText(requireContext(), R.string.exercise_name_required, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                viewModel.addWorkout(
                    exerciseName = name,
                    sets = dialogBinding.setsPicker.value,
                    reps = dialogBinding.repsPicker.value,
                    weightKg = weight
                )
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun startRestTimer() {
        restTimer?.cancel()
        restTimer = object : CountDownTimer(60_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1_000).toInt()
                binding.restTimerButton.text = String.format(Locale.getDefault(), "Rest: %02ds", seconds)
            }

            override fun onFinish() {
                binding.restTimerButton.setText(R.string.start_rest_timer)
                showRestCompleteNotification()
            }
        }.start()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                REST_CHANNEL_ID,
                getString(R.string.rest_timer_channel),
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val notificationManager = requireContext().getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun showRestCompleteNotification() {
        val notification = NotificationCompat.Builder(requireContext(), REST_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_dumbbell)
            .setContentTitle(getString(R.string.rest_complete_title))
            .setContentText(getString(R.string.rest_complete_message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(requireContext()).notify(REST_NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            Toast.makeText(requireContext(), R.string.rest_complete_message, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        restTimer?.cancel()
        restTimer = null
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val REST_CHANNEL_ID = "rest_timer"
        private const val REST_NOTIFICATION_ID = 1001
    }
}
