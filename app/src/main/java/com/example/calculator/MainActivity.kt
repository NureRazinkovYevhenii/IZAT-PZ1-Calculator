package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val PREFS_NAME = "CalculatorPrefs"
    private val KEY_HISTORY = "calc_history"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val savedHistory = prefs.getString(KEY_HISTORY, "History is empty")
        findViewById<TextView>(R.id.tvHistory).text = savedHistory

        val inputA = findViewById<EditText>(R.id.inputA)
        val inputB = findViewById<EditText>(R.id.inputB)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val result = findViewById<TextView>(R.id.tvResult)

        val logger = AndroidLogger()
        val calculator = Calculator(logger)

        btnAdd.setOnClickListener {
            val a = inputA.text.toString().toInt()
            val b = inputB.text.toString().toInt()

            val res = calculator.add(a, b)
            result.text = res.toString()
            saveToHistory("$a + $b = $res")
        }

        btnSub.setOnClickListener {
            val a = inputA.text.toString().toInt()
            val b = inputB.text.toString().toInt()

            val res = calculator.subtract(a, b)
            result.text = res.toString()
            saveToHistory("$a - $b = $res")
        }

        btnMul.setOnClickListener {
            val a = inputA.text.toString().toInt()
            val b = inputB.text.toString().toInt()

            val res = calculator.multiply(a, b)
            result.text = res.toString()
            saveToHistory("$a * $b = $res")
        }

        btnDiv.setOnClickListener {
            val a = inputA.text.toString().toInt()
            val b = inputB.text.toString().toInt()

            try {
                val res = calculator.divide(a, b)
                result.text = res.toString()
                saveToHistory("$a / $b = $res")
            } catch (e: Exception) {
                result.text = "Error"
                saveToHistory("$a / $b = Error")
            }
        }
    }

    private fun saveToHistory(operation: String) {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val oldHistory = prefs.getString(KEY_HISTORY, "") ?: ""

        val newHistory = if (oldHistory.isEmpty()) operation else "$operation\n$oldHistory"

        prefs.edit().putString(KEY_HISTORY, newHistory).apply()
        findViewById<TextView>(R.id.tvHistory).text = newHistory
    }
}