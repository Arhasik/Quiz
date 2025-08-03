package com.example.dailyquiz.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.FilterFragmentBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class FilterFragment: Fragment() {

    private var _binding: FilterFragmentBinding? = null
    private val binding get() = _binding!!
    private var categoryText: String = ""
    private var complexityText: String = ""
    private val viewModel by viewModel<FilterViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FilterFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = arrayOf("Категория","Английский язык", "Немецкий язык")
        val complexity = arrayOf("Сложность","Высокая","Средняя", "Низкая")
        val adapter = SpinnerAdapterCategory(requireContext(), android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.category.adapter = adapter
        val adapterComplexity = SpinnerAdapterCategory(requireContext(), android.R.layout.simple_spinner_item, complexity)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.complexity.adapter = adapterComplexity
        fun updateButtonState() {
            val isCategoryValid = categoryText.isNotEmpty() && categoryText != "Категория"
            val isComplexityValid = complexityText.isNotEmpty() && complexityText != "Сложность"
            binding.bNext.isEnabled = isCategoryValid && isComplexityValid
        }

        binding.category.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                if (position != 0) {
                    categoryText = parent.getItemAtPosition(position).toString()
                    updateButtonState()
                } else {
                    categoryText = "Категория"
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                categoryText = "Категория"
            }
        }

        binding.complexity.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                if (position != 0) {
                    complexityText = parent.getItemAtPosition(position).toString()
                    updateButtonState()
                } else {
                    complexityText = "Сложность"
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                complexityText = "Сложность"
            }
        }
        binding.bNext.setOnClickListener {
           viewModel.saveFilter(categoryText,complexityText)
            findNavController().navigate(R.id.action_filterFragment_to_startFragment)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
