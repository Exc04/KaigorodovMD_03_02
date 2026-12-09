package com.example.kaigorodovmd_03_02

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val loginEdit = view.findViewById<EditText>(R.id.loginEdit)
        val passwordEdit = view.findViewById<EditText>(R.id.passwordEdit)
        val startButton = view.findViewById<MaterialButton>(R.id.startButton)

        startButton.setOnClickListener {
            val login = loginEdit.text.toString().trim()
            val password = passwordEdit.text.toString()

            if (login.isEmpty() || password.isEmpty()) {
                showDialog(getString(R.string.error_empty_credentials))
                return@setOnClickListener
            }

            val prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val savedLogin = prefs.getString(KEY_LOGIN, null)
            val savedPassword = prefs.getString(KEY_PASSWORD, null)

            if (savedLogin == null) {

                if (login == DEFAULT_LOGIN && password == DEFAULT_PASSWORD) {
                    prefs.edit()
                        .putString(KEY_LOGIN, login)
                        .putString(KEY_PASSWORD, password)
                        .apply()
                    openConverter()
                } else {
                    showDialog(getString(R.string.error_wrong_credentials))
                }
            } else {
                // Повторный вход: сверяем с сохранёнными данными.
                if (login == savedLogin && password == savedPassword) {
                    openConverter()
                } else {
                    showDialog(getString(R.string.error_wrong_credentials))
                }
            }
        }
    }

    private fun showDialog(message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setMessage(message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    private fun openConverter() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ConverterFragment())
            .addToBackStack(null)
            .commit()
    }

    companion object {
        private const val PREFS_NAME = "auth_prefs"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"
        private const val DEFAULT_LOGIN = "ects"
        private const val DEFAULT_PASSWORD = "ects2026"
    }
}
