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

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val editEntrada = findViewById<EditText>(R.id.editEntrada)
        val btnDisparar = findViewById<Button>(R.id.btnDisparar)

        btnDisparar.setOnClickListener {

            val objetivo = editEntrada.text.toString().trim()

            if (objetivo.isEmpty()) {

                Toast.makeText(
                    this,
                    "Digite seu objetivo primeiro!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                txtResultado.text =
                    "Seu objetivo é '$objetivo'. Continue firme, você consegue!"

                Toast.makeText(
                    this,
                    "Meta registrada com sucesso!",
                    Toast.LENGTH_SHORT
                ).show()

                editEntrada.text.clear()
            }
        }
    }
}