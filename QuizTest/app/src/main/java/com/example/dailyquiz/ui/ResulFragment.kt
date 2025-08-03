package com.example.dailyquiz.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.ResultFragmentBinding

class ResulFragment : Fragment() {
    private var _binding: ResultFragmentBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ResultFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val args = arguments
        val myInt = args?.getInt("key_mark")
        binding.loading.setOnClickListener{
            findNavController().navigate(R.id.action_resulFragment_to_filterFragment)
        }

        when (myInt) {
            0 -> {
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Бывает и так!"
                binding.text.text = "0/5 — не отчаивайтесь.\nНачните заново и удивите себя!"
            }

            1 -> {
                binding.star1.setImageResource(R.drawable.property_1_active)
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Сложный вопрос?"
                binding.text.text =
                    "1/5 — иногда просто не ваш день.\nСледующая попытка будет лучше!"
            }
            2 -> {
                binding.star1.setImageResource(R.drawable.property_1_active)
                binding.star2.setImageResource(R.drawable.property_1_active)
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Есть над чем поработать"
                binding.text.text =
                    "2/5 — не расстраивайтесь,\nпопробуйте ещё раз!"
            }
            3 -> {
                binding.star1.setImageResource(R.drawable.property_1_active)
                binding.star2.setImageResource(R.drawable.property_1_active)
                binding.star3.setImageResource(R.drawable.property_1_active)
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Хороший результат!"
                binding.text.text =
                    "3/5 — вы на верном пути.\nПродолжайте тренироваться!"
            }
            4 -> {
                binding.star1.setImageResource(R.drawable.property_1_active)
                binding.star2.setImageResource(R.drawable.property_1_active)
                binding.star3.setImageResource(R.drawable.property_1_active)
                binding.star4.setImageResource(R.drawable.property_1_active)
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Почти идеально!"
                binding.text.text =
                    "4/5 — очень близко к совершенству.\nЕщё один шаг!"
            }
            5 -> {
                binding.star1.setImageResource(R.drawable.property_1_active)
                binding.star2.setImageResource(R.drawable.property_1_active)
                binding.star3.setImageResource(R.drawable.property_1_active)
                binding.star4.setImageResource(R.drawable.property_1_active)
                binding.star5.setImageResource(R.drawable.property_1_active)
                binding.count.text = "$myInt из 5"
                binding.boldText.text ="Идеально!"
                binding.text.text =
                    "5/5 — вы ответили на всё правильно.\nЭто блестящий результат!"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}