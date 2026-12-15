package com.example.th1

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    companion object {
        private const val STUDENT_ID = "24520046"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "TH2 - $STUDENT_ID"

        val names = arrayListOf("teo", "ty", "bin")

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }

        val inputRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val inputLabel = TextView(this).apply {
            text = "Nhap ten:"
            textSize = 16f
            setPadding(dp(8), dp(12), dp(8), dp(12))
        }

        val inputName = EditText(this).apply {
            hint = "Nhap ten"
            isSingleLine = true
        }

        inputRow.addView(
            inputLabel,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        inputRow.addView(
            inputName,
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        )

        val btnSubmit = Button(this).apply {
            text = "NHAP"
        }

        val tvSelection = TextView(this).apply {
            text = "$STUDENT_ID | Chon mot ten trong danh sach"
            textSize = 16f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 128))
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }

        val lvPerson = ListView(this)

        root.addView(inputRow)
        root.addView(
            btnSubmit,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        root.addView(tvSelection)
        root.addView(
            lvPerson,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            names
        )
        lvPerson.adapter = adapter

        btnSubmit.setOnClickListener {
            val name = inputName.text.toString().trim()

            if (name.isEmpty()) {
                inputName.error = "Vui long nhap ten"
            } else {
                names.add(name)
                adapter.notifyDataSetChanged()
                inputName.text.clear()
            }
        }

        lvPerson.setOnItemClickListener { _, _, position, _ ->
            tvSelection.text =
                "$STUDENT_ID | position : $position ; value = ${names[position]}"
        }

        lvPerson.setOnItemLongClickListener { _, _, position, _ ->
            val deletedName = names.removeAt(position)
            adapter.notifyDataSetChanged()
            tvSelection.text = "$STUDENT_ID | Da xoa: $deletedName"
            true
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}