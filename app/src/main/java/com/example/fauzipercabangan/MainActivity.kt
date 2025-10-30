package com.example.fauzipercabangan

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtInput = findViewById<EditText>(R.id.edtInput)
        val btnIf = findViewById<Button>(R.id.btnIf)
        val btnWhen = findViewById<Button>(R.id.btnWhen)
        val btnIfElse = findViewById<Button>(R.id.btnIfElse)
        val btnIfElseIf = findViewById<Button>(R.id.btnIfElseIf)
        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnWhenNoSubject = findViewById<Button>(R.id.btnWhenNoSubject)
        val btnWhenExpression = findViewById<Button>(R.id.btnWhenExpression)
        val btnWhenStatement = findViewById<Button>(R.id.btnWhenStatement)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnIf.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null && input > 50) {
                txtResult.text = "IF: Angka lebih besar dari 50"
            }
        }

        btnIfElse.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                if (input >= 75) {
                    txtResult.text = "IF ELSE: Nilai memuaskan"
                } else {
                    txtResult.text = "IF ELSE: Nilai belum memuaskan"
                }
            }
        }

        btnIfElseIf.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                val hasil = if (input >= 90) {
                    "A"
                } else if (input > 80) {
                    "B"
                } else if (input > 75) {
                    "C"
                } else {
                    "D"
                }
                txtResult.text = "IF ELSE IF: Nilai kamu adalah $hasil"
            }
        }

        btnWhen.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                val hari = when (input) {
                    1 -> "Minggu"
                    2 -> "Senin"
                    3 -> "Selasa"
                    4 -> "Rabu"
                    5 -> "Kamis"
                    6 -> "Jumat"
                    7 -> "Sabtu"
                    else -> "Bukan nama hari"
                }
                txtResult.text = "WHEN: Hari yang kamu pilih adalah $hari"
            }
        }

        btnWhenExpression.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                val hasil = when (input) {
                    1 -> "x == 1"
                    2 -> "x == 2"
                    else -> "x is neither 1 nor 2"
                }
                txtResult.text = "WHEN Expression: $hasil"
            }
        }

        btnWhenStatement.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                when (input) {
                    1 -> txtResult.text = "WHEN Statement: x == 1"
                    2 -> txtResult.text = "WHEN Statement: x == 2"
                    else -> txtResult.text = "WHEN Statement: x is neither 1 nor 2"
                }
            }
        }

        btnWhenNoSubject.setOnClickListener {
            val input = edtInput.text.toString().toIntOrNull()
            if (input != null) {
                when {
                    input > 100 -> txtResult.text = "WHEN No subject: Angka lebih besar dari 100"
                    input in 50..100 -> txtResult.text = "WHEN No subject: Angka diantara 50-100"
                    else -> txtResult.text = "WHEN No subject: Angka kurang dari 50"
                }
            }
        }

    }
}


