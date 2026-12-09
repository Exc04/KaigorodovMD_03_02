package com.example.kaigorodovmd_03_02

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.math.BigDecimal

class ConverterFragment : Fragment(R.layout.fragment_converter) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val numberEdit = view.findViewById<EditText>(R.id.numberEdit)
        val resultEdit = view.findViewById<EditText>(R.id.resultEdit)
        val fromSpinner = view.findViewById<Spinner>(R.id.fromSpinner)
        val toSpinner = view.findViewById<Spinner>(R.id.toSpinner)
        val calculateButton = view.findViewById<MaterialButton>(R.id.calculateButton)

        val units = resources.getStringArray(R.array.units)
        val adapter = ArrayAdapter(requireContext(), R.layout.item_spinner, units)
        adapter.setDropDownViewResource(R.layout.item_spinner)
        fromSpinner.adapter = adapter
        toSpinner.adapter = adapter
        toSpinner.setSelection(1)

        calculateButton.setOnClickListener {
            val input = numberEdit.text.toString().trim().replace(',', '.')
            val value = input.toDoubleOrNull()

            if (value == null) {
                MaterialAlertDialogBuilder(requireContext())
                    .setMessage(R.string.error_enter_number)
                    .setPositiveButton(R.string.ok, null)
                    .show()
                return@setOnClickListener
            }

            val fromIndex = fromSpinner.selectedItemPosition
            val toIndex = toSpinner.selectedItemPosition
            val result = value * FACTORS[fromIndex] / FACTORS[toIndex]

            val inputLine = "${formatNumber(value)} ${units[fromIndex]}"
            val resultLine = "${formatNumber(result)} ${units[toIndex]}"


            resultEdit.setText("$inputLine = $resultLine")


            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fragment_container,
                    ResultFragment.newInstance(inputLine, resultLine)
                )
                .addToBackStack(null)
                .commit()
        }
    }

    private fun formatNumber(value: Double): String {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }

    companion object {
        private val FACTORS = doubleArrayOf(
            1.0,
            1024.0,
            1024.0 * 1024.0,
            1024.0 * 1024.0 * 1024.0
        )
    }
}
