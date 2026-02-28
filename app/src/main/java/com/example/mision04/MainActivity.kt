package com.example.mision04

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: PasswordViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewModel = ViewModelProvider(this).get(PasswordViewModel::class.java)

        val etPassword = findViewById<EditText>(R.id.etPassword)
        val tvFortaleza = findViewById<TextView>(R.id.tvFortaleza)

        etPassword.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.evaluarPassword(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        viewModel.fortaleza.observe(this) { nivel ->
            tvFortaleza.text = "Nivel de seguridad: $nivel"

        }
    }
}