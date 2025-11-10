package com.example.numberlist

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var inputNumber: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var listView: ListView
    private lateinit var tvMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputNumber = findViewById(R.id.inputNumber)
        radioGroup = findViewById(R.id.radioGroup)
        listView = findViewById(R.id.listView)
        tvMessage = findViewById(R.id.tvMessage)

        val adapter = ArrayAdapter<Int>(this, android.R.layout.simple_list_item_1, mutableListOf())
        listView.adapter = adapter

        fun updateList() {
            val n = inputNumber.text.toString().toIntOrNull() ?: 0
            val selectedId = radioGroup.checkedRadioButtonId
            val numbers = (1 until n).filter { checkNumber(it, selectedId) }

            adapter.clear()
            if (numbers.isEmpty()) {
                listView.visibility = ListView.GONE
                tvMessage.visibility = TextView.VISIBLE
            } else {
                listView.visibility = ListView.VISIBLE
                tvMessage.visibility = TextView.GONE
                adapter.addAll(numbers)
            }
        }

        // cập nhật khi nhập số
        inputNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = updateList()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // cập nhật khi chọn loại số
        radioGroup.setOnCheckedChangeListener { _, _ -> updateList() }
    }

    private fun checkNumber(num: Int, selectedId: Int): Boolean = when (selectedId) {
        R.id.rEven   -> num % 2 == 0
        R.id.rOdd    -> num % 2 != 0
        R.id.rPrime  -> isPrime(num)
        R.id.rSquare -> isSquare(num)
        R.id.rDiv3   -> num % 3 == 0
        R.id.rDiv5   -> num % 5 == 0
        else -> false
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    private fun isSquare(n: Int): Boolean {
        val r = Math.sqrt(n.toDouble()).toInt()
        return r * r == n
    }
}
