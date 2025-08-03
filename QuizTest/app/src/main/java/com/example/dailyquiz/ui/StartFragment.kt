package com.example.dailyquiz.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.StartFragmentBinding
import com.example.dailyquiz.util.QuestionState
import org.koin.androidx.viewmodel.ext.android.viewModel

class StartFragment: Fragment() {
    private var _binding: StartFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel by viewModel<QuestionViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = StartFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupObservers()
        binding.bStart.setOnClickListener {
            viewModel.getQuestion()
        }
        binding.bHistory.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_historyFragment)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun setupObservers() {
        viewModel.getState().observe(viewLifecycleOwner) { state ->
            when (state) {
                is QuestionState.Empty -> {
                }

                is QuestionState.Error -> {

                }

                is QuestionState.Content -> {
                    Log.e("question","${state.data}")
                    val bundle = Bundle().apply {
                        putParcelableArrayList("key_list", ArrayList(state.data))
                    }
                    findNavController().navigate(R.id.action_startFragment_to_differentQuestionFragment, bundle)
                }
            }
        }
    }
}
