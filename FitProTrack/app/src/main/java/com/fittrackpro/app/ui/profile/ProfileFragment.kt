package com.fittrackpro.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.fittrackpro.app.R
import com.fittrackpro.app.databinding.FragmentProfileBinding
import com.google.android.material.button.MaterialButton

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()
    private lateinit var cupButtons: List<MaterialButton>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cupButtons = listOf(
            binding.cup1Button,
            binding.cup2Button,
            binding.cup3Button,
            binding.cup4Button,
            binding.cup5Button,
            binding.cup6Button,
            binding.cup7Button,
            binding.cup8Button
        )

        bindProfileValues()
        cupButtons.forEachIndexed { index, button ->
            button.setOnClickListener { viewModel.setWaterCups(index + 1) }
            button.setOnLongClickListener {
                viewModel.setWaterCups(0)
                true
            }
        }

        binding.saveProfileButton.setOnClickListener {
            viewModel.saveProfile(
                name = binding.nameInput.text?.toString().orEmpty(),
                age = binding.ageInput.text?.toString().orEmpty(),
                height = binding.heightInput.text?.toString().orEmpty(),
                weight = binding.weightInput.text?.toString().orEmpty(),
                calorieGoal = binding.calorieGoalInput.text?.toString().orEmpty()
            )
            Toast.makeText(requireContext(), R.string.profile_saved, Toast.LENGTH_SHORT).show()
        }

        viewModel.waterCups.observe(viewLifecycleOwner) { cups ->
            updateWaterButtons(cups)
        }
    }

    private fun bindProfileValues() {
        binding.nameInput.setText(viewModel.userName.value)
        binding.ageInput.setText(viewModel.age.value)
        binding.heightInput.setText(viewModel.height.value)
        binding.weightInput.setText(viewModel.weight.value)
        binding.calorieGoalInput.setText(viewModel.calorieGoal.value)
    }

    private fun updateWaterButtons(cups: Int) {
        cupButtons.forEachIndexed { index, button ->
            button.isChecked = index < cups
        }
        binding.waterProgressText.text = getString(R.string.water_progress, cups)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
