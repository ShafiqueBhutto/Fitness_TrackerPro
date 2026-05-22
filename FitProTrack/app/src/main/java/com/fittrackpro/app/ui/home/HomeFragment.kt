package com.fittrackpro.app.ui.home

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.fittrackpro.app.R
import com.fittrackpro.app.databinding.FragmentHomeBinding
import com.fittrackpro.app.ui.profile.ProfileViewModel
import java.util.Locale

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.quoteText.text = getString(R.string.motivational_quote)
        binding.quickAddFab.setOnClickListener {
            findNavController().navigate(R.id.workoutFragment)
        }

        viewModel.todayWorkouts.observe(viewLifecycleOwner) { workouts ->
            val calories = workouts.sumOf { (it.sets * it.reps * it.weightKg * 0.1).toInt() }
            binding.workoutsDoneText.text = workouts.size.toString()
            binding.caloriesText.text = calories.toString()
        }
    }

    override fun onResume() {
        super.onResume()
        val preferences = requireContext().getSharedPreferences(ProfileViewModel.PREFS_NAME, Context.MODE_PRIVATE)
        binding.waterText.text = String.format(
            Locale.getDefault(),
            "%d/8",
            preferences.getInt(ProfileViewModel.KEY_WATER_CUPS, 0)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
