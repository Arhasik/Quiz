package com.example.dailyquiz.ui

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet.Layout
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.domain.model.QuestionResult

class HistoryViewHolder(itemView: View) :
    RecyclerView.ViewHolder(itemView) {

    private val tvName: TextView = itemView.findViewById(R.id.quiz_name)
    private val tvTime: TextView = itemView.findViewById(R.id.time)
    private val tvDate: TextView = itemView.findViewById(R.id.date)
    private val delete: View = itemView.findViewById(R.id.delete)
    private val itemHistory: View = itemView.findViewById(R.id.itemHistory)
    private val star1: ImageView = itemView.findViewById(R.id.star_1)
    private val star2: ImageView = itemView.findViewById(R.id.star_2)
    private val star3: ImageView = itemView.findViewById(R.id.star_3)
    private val star4: ImageView = itemView.findViewById(R.id.star_4)
    private val star5: ImageView = itemView.findViewById(R.id.star_5)

    var itemHistoryClick: (() -> Unit)? = null
    var onDeleteClick: ((position: Int) -> Unit)? = null

    fun bind(
        item: QuestionResult,
        showDelete: Boolean,
        onItemClickListener: OnItemClickListener?
    ) {
        tvName.text = item.name
        tvTime.text = item.time
        tvDate.text = item.date

        val starActive = R.drawable.star_icon__1_

        delete.visibility = if (showDelete) View.VISIBLE else View.GONE

        delete.setOnClickListener {
            val position = bindingAdapterPosition
            if (position != RecyclerView.NO_POSITION) {
                onDeleteClick?.invoke(position)
            }
        }

        itemHistory.setOnLongClickListener {
            itemHistoryClick?.invoke()
            true
        }

        when (item.countCorrectAnswer) {
            1 -> star1.setImageResource(starActive)
            2 -> {
                star1.setImageResource(starActive)
                star2.setImageResource(starActive)
            }
            3 -> {
                star1.setImageResource(starActive)
                star2.setImageResource(starActive)
                star3.setImageResource(starActive)
            }
            4 -> {
                star1.setImageResource(starActive)
                star2.setImageResource(starActive)
                star3.setImageResource(starActive)
                star4.setImageResource(starActive)
            }
            5 -> {
                star1.setImageResource(starActive)
                star2.setImageResource(starActive)
                star3.setImageResource(starActive)
                star4.setImageResource(starActive)
                star5.setImageResource(starActive)
            }
        }

        itemView.setOnClickListener {
            onItemClickListener?.onItemClick(item)
        }
    }

    fun interface OnItemClickListener {
        fun onItemClick(item: QuestionResult)
    }
}