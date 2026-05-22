package com.fittrackpro.app.ui.progress

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.fittrackpro.app.R
import com.fittrackpro.app.data.BodyWeightEntry
import com.fittrackpro.app.databinding.FragmentProgressBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ProgressFragment : Fragment() {
    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProgressViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupChart()

        binding.logWeightButton.setOnClickListener { showLogWeightDialog() }

        viewModel.recentBodyWeights.observe(viewLifecycleOwner) { weights ->
            renderWeightChart(weights)
        }

        viewModel.weeklyWorkouts.observe(viewLifecycleOwner) { workouts ->
            binding.weeklyWorkoutsText.text = workouts.size.toString()
        }
    }

    private fun setupChart() {
        binding.weightChart.description.isEnabled = false
        binding.weightChart.legend.textColor = Color.WHITE
        binding.weightChart.axisRight.isEnabled = false
        binding.weightChart.axisLeft.textColor = Color.WHITE
        binding.weightChart.xAxis.apply {
            position = XAxis.XAxisPosition.BOTTOM
            textColor = Color.WHITE
            setDrawGridLines(false)
        }
    }

    private fun renderWeightChart(weights: List<BodyWeightEntry>) {
        val entries = weights.mapIndexed { index, bodyWeightEntry ->
            Entry(index.toFloat(), bodyWeightEntry.weightKg.toFloat())
        }

        val dataSet = LineDataSet(entries, getString(R.string.body_weight_kg)).apply {
            color = ContextCompat.getColor(requireContext(), R.color.primary_green)
            setCircleColor(ContextCompat.getColor(requireContext(), R.color.primary_green))
            valueTextColor = Color.WHITE
            lineWidth = 3f
            circleRadius = 5f
            mode = LineDataSet.Mode.CUBIC_BEZIER
        }

        binding.weightChart.data = LineData(dataSet)
        binding.weightChart.invalidate()
        binding.emptyChartText.visibility = if (entries.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun showLogWeightDialog() {
        val input = EditText(requireContext()).apply {
            hint = getString(R.string.weight_kg)
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.log_today_weight)
            .setView(input)
            .setPositiveButton(R.string.save) { _, _ ->
                val weight = input.text?.toString()?.toDoubleOrNull()
                if (weight == null || weight <= 0.0) {
                    Toast.makeText(requireContext(), R.string.valid_weight_required, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                viewModel.logBodyWeight(weight)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
