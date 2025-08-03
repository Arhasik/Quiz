package com.example.dailyquiz.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.domain.model.DetailQuestionResult

class DetailHistoryAdapter: RecyclerView.Adapter<DetailHistoryViewHolder>() {

    private var items: MutableList<DetailQuestionResult> = mutableListOf()

    fun updateItems(newItems: List<DetailQuestionResult>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DetailHistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.detail_history_item, parent, false)
        return DetailHistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DetailHistoryViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
