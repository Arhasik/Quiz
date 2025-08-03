package com.example.dailyquiz.ui

import android.view.View
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.domain.model.DetailQuestionResult

class DetailHistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val count: TextView = itemView.findViewById(R.id.count)
    private val image: ImageView = itemView.findViewById(R.id.image)
    private val question: TextView = itemView.findViewById(R.id.question)
    private val option1: RadioButton = itemView.findViewById(R.id.option1)
    private val option2: RadioButton = itemView.findViewById(R.id.option2)
    private val option3: RadioButton = itemView.findViewById(R.id.option3)
    private val option4: RadioButton = itemView.findViewById(R.id.option4)

    private val iconRight = R.drawable.property_1_right
    private val iconWrong = R.drawable.property_1_wrong
    private val iconEmpty = R.drawable.property_1_default
    private val borderRight = R.drawable.border_right
    private val borderWrong = R.drawable.border_wrong


    fun bind(item: DetailQuestionResult) {
        count.text = "Вопрос ${item.questionNumber} из 5"
        question.text = item.question
        val answers = item.answer

        val radioButtons = listOf(option1, option2, option3, option4)

        for (i in radioButtons.indices) {
            radioButtons[i].text = answers.getOrNull(i) ?: ""
            radioButtons[i].isChecked = false
            radioButtons[i].background = null
            radioButtons[i].setCompoundDrawablesWithIntrinsicBounds(iconEmpty, 0, 0, 0)
        }

        var topRightIconRes = iconEmpty

        for (i in radioButtons.indices) {
            val answerText = answers.getOrNull(i) ?: continue

            val isCorrect = answerText == item.correctAnswer
            val isSelected = answerText == item.answerUser

            if (isSelected) {
                radioButtons[i].isChecked = true
                val backgroundDrawable = if (isCorrect) borderRight else borderWrong
                radioButtons[i].background = ContextCompat.getDrawable(itemView.context, backgroundDrawable)
                val iconDrawable = ContextCompat.getDrawable(itemView.context, if (isCorrect) iconRight else iconWrong)
                radioButtons[i].setCompoundDrawablesWithIntrinsicBounds(iconDrawable, null, null, null)

                topRightIconRes = if (isCorrect) iconRight else iconWrong
            }
            else if (isCorrect) {
                val iconDrawable = ContextCompat.getDrawable(itemView.context, iconRight)
                radioButtons[i].setCompoundDrawablesWithIntrinsicBounds(iconDrawable, null, null, null)
            }
        }
        image.setImageResource(topRightIconRes)
    }
}
