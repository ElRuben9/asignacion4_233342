package com.example.asignacion4_mc_gutierrezruben

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val weight: EditText = findViewById(R.id.weight) as EditText
        val height: EditText = findViewById(R.id.height) as EditText
        val botonCalcular: Button = findViewById(R.id.button) as Button

        var imc: TextView = findViewById(R.id.imc) as TextView
        var range: TextView = findViewById(R.id.range) as TextView

        botonCalcular.setOnClickListener {
            val peso = weight.text.toString().toDouble()
            val altura = height.text.toString().toDouble()


            if (peso != null && altura != null && altura > 0) {
                val imcVal = peso / (altura * altura)
                val resultado = calcularIMC(peso, altura)
                imc.text = resultado
                range.text =  String.format("%.2f", imcVal)
            } else {
                imc.text = ""
                range.text = "Ingrese valores correctos."
            }
        }



        }
    fun calcularIMC(weight: Double, height: Double): String {
        var resultado: Double = weight / (height * height)
        return when {
            resultado < 18.5 -> "Bajo Peso"
            resultado in 18.5..24.9 -> "Normal"
            resultado in 25.0..29.9 -> "Sobrepeso"
            resultado in 30.0..34.9 -> "Obesidad grado 1"
            resultado in 35.0..39.9 -> "Obesidad grado 2"
            else -> "Obesidad grado 3"
        }
        }

    }

