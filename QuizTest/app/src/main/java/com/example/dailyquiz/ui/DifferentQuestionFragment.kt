package com.example.dailyquiz.ui

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.DifferentQuestionBinding
import com.example.dailyquiz.domain.model.Question
import org.koin.androidx.viewmodel.ext.android.viewModel

class DifferentQuestionFragment : Fragment() {
    private var _binding: DifferentQuestionBinding? = null
    private val binding get() = _binding!!

    private var currentIndex = 0
    private var questions: ArrayList<Question>? = null
    private var selectedOptionIndex: Int? = null
    private val options = mutableListOf<String>()
    private var correctAnswerPosition = -1
    private var mark = 0
    private val answers = mutableListOf<String>()
    private val viewModel by viewModel<DifferentQuestionViewModel>()
    private var countDownTimer: CountDownTimer? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DifferentQuestionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startTimer()
        viewModel.initQuizName()
        questions = arguments?.getParcelableArrayList<Question>("key_list")
        questions?.let {
            if (it.isNotEmpty()) {
                showQuestion(it[currentIndex])
            }
        }

        binding.back.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showQuestion(questions!![currentIndex])
                selectedOptionIndex = null
                binding.bNext.isEnabled = false
                updateBackButtonVisibility()
            } else {
                findNavController().navigateUp()
            }
        }

        binding.bNext.setOnClickListener {
            questions?.let { questionList ->
                if (selectedOptionIndex != null) {
                    val question = questionList[currentIndex]
                    val selectedAnswer = options[selectedOptionIndex!!]
                    answers.add(selectedAnswer)
                    Log.d("answer", answers.toString())

                    if (selectedAnswer == question.correctAnswer) {
                        mark++
                        Log.d("mark", mark.toString())
                    }
                    viewModel.saveDetailQuiz(
                        options,
                        question.question,
                        question.correctAnswer,
                        currentIndex + 1
                    )
                    viewModel.saveSelectAnswer(selectedAnswer)
                    viewModel.saveDetailSp()


                    if (currentIndex < questionList.size - 1) {
                        currentIndex++
                        showQuestion(questionList[currentIndex])
                        selectedOptionIndex = null
                        binding.bNext.isEnabled = false
                        updateBackButtonVisibility()
                    } else {
                        val bundle = Bundle().apply {
                            putInt("key_mark", mark)
                        }
                        viewModel.setQuestionResult(mark)
                        viewModel.saveAllDetailsToSp()
                        findNavController().navigate(
                            R.id.action_differentQuestionFragment_to_resulFragment,
                            bundle
                        )
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Пожалуйста, выберите ответ",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                }
            }
        }
        updateBackButtonVisibility()

    }
    private fun showFailBlock() {
        binding.overlay.visibility = View.VISIBLE
        binding.fail.visibility = View.VISIBLE
    }

    private fun hideFailBlock() {
        binding.overlay.visibility = View.GONE
        binding.fail.visibility = View.GONE
    }

    private fun showQuestion(question: Question) {
        options.clear()

        options.add(question.correctAnswer)
        options.addAll(question.incorrectAnswers)
        options.shuffle()
        correctAnswerPosition = options.indexOf(question.correctAnswer)

        binding.questionNumber.text = "Вопрос ${currentIndex + 1} из ${questions?.size ?: 5}"
        binding.questionText.text = question.question
        binding.option1.text = options[0]
        binding.option2.text = options[1]
        binding.option3.text = options[2]
        binding.option4.text = options[3]
        viewModel.saveDetailQuiz(options, question.question, question.correctAnswer, currentIndex)
        selectedOptionIndex = null
        binding.bNext.isEnabled = false
        clearOptionsAppearance()
        enableOptions()

        binding.option1.setOnClickListener { onOptionClicked(0) }
        binding.option2.setOnClickListener { onOptionClicked(1) }
        binding.option3.setOnClickListener { onOptionClicked(2) }
        binding.option4.setOnClickListener { onOptionClicked(3) }
    }

    private fun onOptionClicked(selectedIndex: Int) {
        if (selectedOptionIndex != null) return

        selectedOptionIndex = selectedIndex
        val question = questions!![currentIndex]
        viewModel.saveSelectAnswer(options[selectedIndex])
        val isCorrect = options[selectedIndex] == question.correctAnswer

        binding.bNext.isEnabled = true
        updateOptionsFeedback(selectedIndex, isCorrect)
        disableOptions()
    }

    private fun updateOptionsFeedback(selectedIndex: Int, isCorrect: Boolean) {
        clearOptionsAppearance()

        val rightBorder = ContextCompat.getDrawable(requireContext(), R.drawable.border_right)
        val wrongBorder = ContextCompat.getDrawable(requireContext(), R.drawable.border_wrong)

        val optionViews = listOf(binding.option1, binding.option2, binding.option3, binding.option4)
        val selectedOptionView = optionViews[selectedIndex]
        selectedOptionView.isChecked = true
        selectedOptionView.background = if (isCorrect) rightBorder else wrongBorder

        val iconDrawable = ContextCompat.getDrawable(
            requireContext(),
            if (isCorrect) R.drawable.property_1_right else R.drawable.property_1_wrong
        )

        selectedOptionView.setCompoundDrawablesWithIntrinsicBounds(iconDrawable, null, null, null)
    }


    private fun clearOptionsAppearance() {
        val defaultBackground =
            ContextCompat.getDrawable(requireContext(), R.drawable.shape_radio)
        val defaultDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.property_1_default)

        val optionViews = listOf(binding.option1, binding.option2, binding.option3, binding.option4)
        optionViews.forEach {
            it.isChecked = false
            it.isSelected = false
            it.background = defaultBackground
            it.setCompoundDrawablesWithIntrinsicBounds(defaultDrawable, null, null, null)
        }
    }

    private fun disableOptions() {
        binding.option1.isEnabled = false
        binding.option2.isEnabled = false
        binding.option3.isEnabled = false
        binding.option4.isEnabled = false
    }

    private fun enableOptions() {
        binding.option1.isEnabled = true
        binding.option2.isEnabled = true
        binding.option3.isEnabled = true
        binding.option4.isEnabled = true
    }

    private fun updateBackButtonVisibility() {
        binding.back.isVisible = currentIndex != 0
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()
        _binding = null
    }
    private fun startTimer() {
        val totalMillis = 5 * 60 * 1000L
        val maxProgress = 300

        countDownTimer?.cancel()

        countDownTimer = object : CountDownTimer(totalMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val millisPassed = totalMillis - millisUntilFinished
                val secondsPassed = (millisPassed / 1000).toInt()

                val minutes = secondsPassed / 60
                val seconds = secondsPassed % 60

                val timeFormatted = String.format("%02d:%02d", minutes, seconds)

                binding.textViewCurrentTime.text = timeFormatted
                binding.progressBarTimer.progress = secondsPassed
            }

            override fun onFinish() {
                binding.textViewCurrentTime.text = "05:00"
                binding.progressBarTimer.progress = maxProgress

                disableOptions()
                binding.bNext.isEnabled = false
                binding.bFail.setOnClickListener{
                    findNavController().navigate(R.id.action_differentQuestionFragment_to_filterFragment)
                }

                showFailBlock()
            }
        }.start()
    }
}

