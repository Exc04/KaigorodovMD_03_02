package com.example.kaigorodovmd_03_02

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.button.MaterialButton

class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val inputText = view.findViewById<TextView>(R.id.inputText)
        val resultText = view.findViewById<TextView>(R.id.resultText)
        val registrationButton = view.findViewById<MaterialButton>(R.id.registrationButton)

        inputText.text = arguments?.getString(ARG_INPUT)
        resultText.text = arguments?.getString(ARG_RESULT)

        registrationButton.setOnClickListener {
            val fragmentManager = parentFragmentManager
            fragmentManager.popBackStackImmediate(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
            fragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoginFragment())
                .commit()
        }
    }

    companion object {
        private const val ARG_INPUT = "input"
        private const val ARG_RESULT = "result"

        fun newInstance(input: String, result: String): ResultFragment {
            val fragment = ResultFragment()
            fragment.arguments = Bundle().apply {
                putString(ARG_INPUT, input)
                putString(ARG_RESULT, result)
            }
            return fragment
        }
    }
}
