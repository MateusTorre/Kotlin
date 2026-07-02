package com.example.meuappandroid

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtResultado = findViewById<TextView>(R.id.textView)
        val editEntrada = findViewById<EditText>(R.id.editText)
        val btnDisparar = findViewById<Button>(R.id.button)

        btnDisparar.setOnClickListener {

            val filme = editEntrada.text.toString().trim()

            if (filme.isEmpty()) {

                Toast.makeText(
                    this,
                    "Digite o nome de um filme!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                txtResultado.text =
                    "Ótima escolha! $filme é um excelente filme!"

                Toast.makeText(
                    this,
                    "Filme registrado com sucesso!",
                    Toast.LENGTH_SHORT
                ).show()

                editEntrada.text.clear()
            }
        }
    }
}