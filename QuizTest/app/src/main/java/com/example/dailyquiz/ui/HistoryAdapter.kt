package com.example.dailyquiz.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.domain.model.QuestionResult

class HistoryAdapter : RecyclerView.Adapter<HistoryViewHolder>() {

    private var items: MutableList<QuestionResult> = mutableListOf()
    private var selectedPosition: Int = RecyclerView.NO_POSITION

    var onItemClickListener: HistoryViewHolder.OnItemClickListener? = null
    var onDeleteItemListener: ((QuestionResult) -> Unit)? = null

    fun updateItems(newItems: List<QuestionResult>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.history_item, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val showDelete = (position == selectedPosition)
        holder.bind(items[position], showDelete, onItemClickListener)

        holder.itemHistoryClick = {
            val previousSelected = selectedPosition
            selectedPosition = if (selectedPosition == position) RecyclerView.NO_POSITION else position
            notifyItemChanged(previousSelected)
            notifyItemChanged(selectedPosition)
        }

        holder.onDeleteClick = { pos ->
            if (pos in items.indices) {
                val itemToDelete = items[pos]
                onDeleteItemListener?.invoke(itemToDelete)
                items.removeAt(pos)
                notifyItemRemoved(pos)

                if (selectedPosition == pos) {
                    selectedPosition = RecyclerView.NO_POSITION
                } else if (selectedPosition > pos) {
                    selectedPosition--
                }
            }
        }

    }

    override fun getItemCount(): Int = items.size
}
