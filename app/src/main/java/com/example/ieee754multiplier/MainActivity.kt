package com.example.ieee754multiplier

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var btnCalculate: Button
    private lateinit var tvInput1IEEE: TextView
    private lateinit var tvInput2IEEE: TextView
    private lateinit var tvMultiplicationResult: TextView
    private lateinit var tvFinalIEEE: TextView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListener()
    }

    private fun initializeViews() {
        etNumber1 = findViewById(R.id.etNumber1)
        etNumber2 = findViewById(R.id.etNumber2)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvInput1IEEE = findViewById(R.id.tvInput1IEEE)
        tvInput2IEEE = findViewById(R.id.tvInput2IEEE)
        tvMultiplicationResult = findViewById(R.id.tvMultiplicationResult)
        tvFinalIEEE = findViewById(R.id.tvFinalIEEE)
        tvError = findViewById(R.id.tvError)
    }

    private fun setupClickListener() {
        btnCalculate.setOnClickListener {
            performCalculation()
        }
    }

    private fun performCalculation() {
        try {
            tvError.visibility = TextView.GONE

            // Get input values
            val input1 = etNumber1.text.toString().trim()
            val input2 = etNumber2.text.toString().trim()

            if (input1.isEmpty() || input2.isEmpty()) {
                showError("Please enter both numbers")
                return
            }

            // Parse inputs to floats
            val num1 = input1.toFloat()
            val num2 = input2.toFloat()

            // Perform IEEE 754 multiplication
            val result = IEEE754Converter.multiplyIEEE754(num1, num2)

            // Get IEEE 754 representations
            val ieee1 = IEEE754Converter.floatToIEEE754(num1)
            val ieee2 = IEEE754Converter.floatToIEEE754(num2)
            val resultIEEE = IEEE754Converter.floatToIEEE754(result)

            // Display results
            displayResults(num1, num2, result, ieee1, ieee2, resultIEEE)

        } catch (e: NumberFormatException) {
            showError("Invalid number format. Please enter valid decimal numbers.")
        } catch (e: Exception) {
            showError("An error occurred: ${e.message}")
        }
    }

    private fun displayResults(
        num1: Float,
        num2: Float,
        result: Float,
        ieee1: IEEE754Result,
        ieee2: IEEE754Result,
        resultIEEE: IEEE754Result
    ) {
        // Show results card
        findViewById<androidx.cardview.widget.CardView>(R.id.resultsCard).visibility = android.view.View.VISIBLE

        // Display input IEEE 754 representations in the exact format you want
        tvInput1IEEE.text =
            "Input 1: $num1\n" +
                    "IEEE format: ${ieee1.binary.substring(0, 1)} ${ieee1.binary.substring(1, 9)} ${ieee1.binary.substring(9)}\n" +
                    "Hex: 0x${ieee1.hex}"

        tvInput2IEEE.text =
            "Input 2: $num2\n" +
                    "IEEE format: ${ieee2.binary.substring(0, 1)} ${ieee2.binary.substring(1, 9)} ${ieee2.binary.substring(9)}\n" +
                    "Hex: 0x${ieee2.hex}"

        // Display multiplication result
        tvMultiplicationResult.text = "Multiplication Result: $num1 × $num2 = $result"

        // Display final IEEE 754 result
        val formattedBinary = "${resultIEEE.binary.substring(0, 1)} ${resultIEEE.binary.substring(1, 9)} ${resultIEEE.binary.substring(9)}"
        tvFinalIEEE.text =
            "Result IEEE format: $formattedBinary\n" +
                    "Hex: 0x${resultIEEE.hex}\n\n" +
                    "Components:\n" +
                    "• Sign: ${resultIEEE.sign} (${if (resultIEEE.sign == 0) "Positive" else "Negative"})\n" +
                    "• Exponent: ${resultIEEE.exponent} (Actual: ${resultIEEE.exponent - 127})\n" +
                    "• Mantissa: ${resultIEEE.binary.substring(9)}"

        // Hide error card if visible
        findViewById<androidx.cardview.widget.CardView>(R.id.errorCard).visibility = android.view.View.GONE

        Toast.makeText(this, "✓ Conversion successful!", Toast.LENGTH_SHORT).show()
    }

    private fun showError(message: String) {
        val errorCard = findViewById<androidx.cardview.widget.CardView>(R.id.errorCard)
        val resultsCard = findViewById<androidx.cardview.widget.CardView>(R.id.resultsCard)

        tvError.text = message
        errorCard.visibility = android.view.View.VISIBLE
        resultsCard.visibility = android.view.View.GONE

        // Clear previous results
        tvInput1IEEE.text = ""
        tvInput2IEEE.text = ""
        tvMultiplicationResult.text = ""
        tvFinalIEEE.text = ""
    }
}