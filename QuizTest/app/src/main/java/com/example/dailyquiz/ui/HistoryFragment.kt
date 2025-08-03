package com.example.dailyquiz.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.HistoryFragmentBinding
import com.example.dailyquiz.domain.model.QuestionResult
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import org.koin.androidx.viewmodel.ext.android.viewModel

class HistoryFragment: Fragment() {

    private var _binding: HistoryFragmentBinding? = null
    private val binding get() = _binding!!
    private var adapter = HistoryAdapter()
    private val viewModel by viewModel<HistoryViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HistoryFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val history = viewModel.getModel()
        adapter = HistoryAdapter()
        binding.rvHistory.adapter = adapter
        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())
        Log.e("history","$history")
        if (history.isEmpty()){
            binding.linearLayout.isVisible = true
        } else {
            binding.linearLayout.isVisible = false
            adapter.updateItems(history)
        }
        adapter.onDeleteItemListener = { item ->
            viewModel.deleteItem(item)
        }
            adapter.onItemClickListener = HistoryViewHolder.OnItemClickListener { item ->
                val bundle = Bundle().apply {
                    putString("key_name", item.name)
                }
                findNavController().navigate(R.id.action_historyFragment_to_detailHistoryFragment, bundle)
        }
        binding.bStart.setOnClickListener {
            findNavController().navigate(R.id.action_historyFragment_to_filterFragment)
        }

    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
