package com.example.calculator_07

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //ประกาศตัวแปร
    private lateinit var display: TextView //แสดงผลตัวเลข แสดงผลลัพธ์
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperation = true


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        display = findViewById(R.id.txtDisplay)

        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9
        )
        for (id in numberButton) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnAsterisk).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnPms).setOnClickListener { toggleSign() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { backSpace() }
    }

    //กดปุ่มเลขขขขข
    private fun numberClicked(value: String) {
        if (isNewOperation) { //ถ้าเป็นการเริ่มต้นใหม่ ให้ทำการล้างหน้าจอก่อน
            display.text = ""
            isNewOperation = false
        }
        current += value //เพิ่มค่าตัวเลขที่ต่อท้าย
        display.text = current //ให้แสดงค่าบนหน้าจอ
    }

    //เมื่อกดเครื่องหมาย
    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) {//ต้องมีตัวเลขก่อน  ถึงจะเลือกเครื่องหมายได้
            firstNumber = current.toDouble()
            operator = op
            current = "" //เคลือหน้าจอเพื่อรอรับตัวเลขถัดไป
        }
    }

    //กดปุ่ม =
    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            display.text = if (result.isNaN()) "Can not devided by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }

    // ลบข้อมูล
    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true

    }

    // เพิ่มจุดทศนิยม
    private fun addDot() {
        if (!current.contains(other = ".")) {
            if (current.isEmpty()) current = "0"
            current += "."
            display.text = current
        }
    }

    private fun toggleSign() {
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }
    private fun backSpace() {
        if (isNewOperation) return

        if (current.isNotEmpty()) {
            current = current.dropLast(n = 1) //ตัดตัวสุดท้าย


            if (current == "-" || current.isEmpty()) {
                current = ""
                display.text = "0"
            } else {
                display.text = current
            }
        }
    }
}




