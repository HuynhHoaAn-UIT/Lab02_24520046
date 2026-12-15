package com.example.th1

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.ComponentActivity

open class Employee(
    val id: String,
    val name: String
) {
    open fun tinhLuong(): Double = 0.0

    override fun toString(): String = "$id - $name"
}

class EmployeeFulltime(id: String, name: String) : Employee(id, name) {
    override fun tinhLuong(): Double = 500.0

    override fun toString(): String =
        "${super.toString()} --> FullTime=${tinhLuong()}"
}

class EmployeeParttime(id: String, name: String) : Employee(id, name) {
    override fun tinhLuong(): Double = 200.0

    override fun toString(): String =
        "${super.toString()} --> PartTime=${tinhLuong()}"
}

class MainActivity : ComponentActivity() {

    companion object {
        private const val STUDENT_ID = "24520046"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "TH3 - $STUDENT_ID"

        val employees = arrayListOf<Employee>()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }

        val header = TextView(this).apply {
            text = "$STUDENT_ID | Employee management"
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 0))
            setPadding(dp(10), dp(12), dp(10), dp(12))
        }
        root.addView(
            header,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val etId = EditText(this).apply {
            hint = "Employee ID"
            isSingleLine = true
        }

        val etName = EditText(this).apply {
            hint = "Employee name"
            isSingleLine = true
        }

        fun addInputRow(labelText: String, input: EditText) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            val label = TextView(this).apply {
                text = labelText
                textSize = 16f
                setPadding(dp(6), dp(12), dp(6), dp(12))
            }

            row.addView(
                label,
                LinearLayout.LayoutParams(dp(105), ViewGroup.LayoutParams.WRAP_CONTENT)
            )
            row.addView(
                input,
                LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            )
            root.addView(row)
        }

        addInputRow("ID:", etId)
        addInputRow("Name:", etName)

        val radioGroup = RadioGroup(this).apply {
            orientation = RadioGroup.HORIZONTAL
        }

        val rbFulltime = RadioButton(this).apply {
            id = View.generateViewId()
            text = "FullTime"
            isChecked = true
        }

        val rbParttime = RadioButton(this).apply {
            id = View.generateViewId()
            text = "PartTime"
        }

        radioGroup.addView(rbFulltime)
        radioGroup.addView(rbParttime)
        root.addView(radioGroup)

        val btnAdd = Button(this).apply {
            text = "Add employee"
        }
        root.addView(
            btnAdd,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val tvStatus = TextView(this).apply {
            text = "Select an employee to see details"
            textSize = 15f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 0))
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        root.addView(
            tvStatus,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val lvEmployees = ListView(this)
        root.addView(
            lvEmployees,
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
            employees
        )
        lvEmployees.adapter = adapter

        btnAdd.setOnClickListener {
            val id = etId.text.toString().trim()
            val name = etName.text.toString().trim()

            if (id.isEmpty()) {
                etId.error = "Enter employee ID"
                return@setOnClickListener
            }

            if (name.isEmpty()) {
                etName.error = "Enter employee name"
                return@setOnClickListener
            }

            val employee: Employee =
                if (radioGroup.checkedRadioButtonId == rbFulltime.id) {
                    EmployeeFulltime(id, name)
                } else {
                    EmployeeParttime(id, name)
                }

            employees.add(employee)
            adapter.notifyDataSetChanged()

            etId.text.clear()
            etName.text.clear()
            tvStatus.text = "$STUDENT_ID | Added: ${employee}"
        }

        lvEmployees.setOnItemClickListener { _, _, position, _ ->
            val employee = employees[position]
            tvStatus.text =
                "$STUDENT_ID | position: $position | ${employee} | salary=${employee.tinhLuong()}"
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}