package com.example.hw_borozinets_13_10.ui.main

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.example.hw_borozinets_13_10.MainActivity

import com.example.hw_borozinets_13_10.databinding.FragmentMainBinding
import kotlinx.coroutines.launch

class MainFragment : Fragment() {

    companion object {
        fun newInstance() = MainFragment()
    }
    private var _binding: FragmentMainBinding ? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels()
// Комментарий для меня.
// Эта строка заменяет следующие ниже 7 строк. Это привязка фрагмента к ViewModel

//    private lateinit var viewModel: MainViewModel
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        viewModel = ViewModelProvider(this).get(MainViewModel::class.java)
//    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        //val binding = FragmentMainBinding.inflate(inflater, container, false)
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        binding.poisk.addTextChangedListener(object : TextWatcher {
//            override fun afterTextChanged(s: Editable?) {
//
//            }
//
//            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
//
//            }
//
//            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int)  {
//                if (viewModel.chekLeng(s?.length?:0) {  }
//            }
//
//        })


//        val textvvoda =MutableLiveData<String>()
//        textvvoda.value = binding.poisk.text.toString()
//
//        textvvoda.observe(viewLifecycleOwner){
//            if (viewModel.chekLeng(it.length)){
//                binding.button.isEnabled = true
//                binding.result.text = "5555"
//            }
//        }
        binding.button.setOnClickListener {
            if (binding.poisk.length()< 4) {
                Toast.makeText(requireContext(), "слишком мало символовв", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "начался поиск", Toast.LENGTH_SHORT).show()
                viewModel.onButtonClick()
            }
        }

        viewLifecycleOwner.lifecycleScope
            .launch {
                viewModel.state.collect { state ->
                    when (state) {
                        State.Loading -> {
                            binding.progresscircle.isVisible = true
                            binding.button.text = "Идёт поиск"
                        }
                        State.Success -> {
                            binding.progresscircle.isVisible = false
                            val t = binding.poisk.text.toString()
                            if (binding.poisk.length()>0)
                                binding.result.text = "По запросу: < $t > ничего не найдено"
                            binding.button.text = "Начать поиск"
                        }
                    }

                }

        }


    }



}