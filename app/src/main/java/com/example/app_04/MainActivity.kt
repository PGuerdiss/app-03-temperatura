package com.example.app_04

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtCelsius = findViewById<EditText>(R.id.txtCelsius)
        val txt_Resultado = findViewById<TextView>(R.id.txt_Resultado)
        val btn_Converter = findViewById<Button>(R.id.btn_Converter)
        val btn_Limpar = findViewById<Button>(R.id.btn_Limpar)
        val btn_Inverter = findViewById<Button>(R.id.btn_Inverter)

        // Converter Celsius → Fahrenheit
        btn_Converter.setOnClickListener {
            if (txtCelsius.text.isEmpty()) {
                txtCelsius.error = "Digite a temperatura em Celsius"
            } else {
                val celsius = txtCelsius.text.toString().toDouble()
                val resultado = (9 * celsius + 160) / 5
                txt_Resultado.text = "$celsius °C equivale a %.2f °F".format(resultado)
                txtCelsius.text.clear()
            }
        }

        // Converter Fahrenheit → Celsius
        btn_Inverter.setOnClickListener {
            if (txtCelsius.text.isEmpty()) {
                txtCelsius.error = "Digite a temperatura em Fahrenheit"
            } else {
                val fahrenheit = txtCelsius.text.toString().toDouble()
                val resultado = (fahrenheit - 32) * 5 / 9
                txt_Resultado.text = "$fahrenheit °F equivale a %.2f °C".format(resultado)
                txtCelsius.text.clear()
            }
        }

        // Botão Limpar
        btn_Limpar.setOnClickListener {
            txtCelsius.text.clear()
            txt_Resultado.text = ""
        }
    }
}
