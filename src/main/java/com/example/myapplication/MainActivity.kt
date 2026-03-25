package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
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

        val display = findViewById<TextView>(R.id.display)
        val buttonsContainer = findViewById<LinearLayout>(R.id.buttonsContainer)

        var firstNumber = ""
        var secondNumber = ""
        var operator = ""
        var isSecondNumber = false

        for (i in 0 until buttonsContainer.childCount) {
            val row = buttonsContainer.getChildAt(i) as LinearLayout

            for (j in 0 until row.childCount) {
                val button = row.getChildAt(j) as Button

                button.setOnClickListener {
                    val text = button.text.toString()

                    when (text) {

                        "C" -> {
                            firstNumber = ""
                            secondNumber = ""
                            operator = ""
                            isSecondNumber = false
                            display.text = "0"
                        }

                        "+", "-", "*", "/" -> {
                            operator = text
                            isSecondNumber = true
                        }

                        "=" -> {
                            if (firstNumber.isNotEmpty() && secondNumber.isNotEmpty()) {
                                val result = calculate(firstNumber, secondNumber, operator)
                                display.text = result

                                // allow chaining
                                firstNumber = result
                                secondNumber = ""
                                isSecondNumber = false
                            }
                        }

                        else -> {
                            if (!isSecondNumber) {
                                firstNumber += text
                                display.text = firstNumber
                            } else {
                                secondNumber += text
                                display.text = secondNumber
                            }
                        }
                    }
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // ✅ Calculator logic
    private fun calculate(num1: String, num2: String, op: String): String {
        val n1 = num1.toDouble()
        val n2 = num2.toDouble()

        val result = when (op) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> n1 / n2
            else -> 0.0
        }

        // ✅ Remove .0 if whole number
        return if (result % 1 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }
    }
}