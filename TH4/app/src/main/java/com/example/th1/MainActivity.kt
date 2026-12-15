package com.example.th1

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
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
        title = "TH4 - $STUDENT_ID"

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
        root.addView(header)

        val etId = EditText(this).apply {
            hint = "Employee ID"
            isSingleLine = true
        }

        val etFullName = EditText(this).apply {
            hint = "Full name"
            isSingleLine = true
        }

        root.addView(etId)
        root.addView(etFullName)

        val cbManager = CheckBox(this).apply {
            text = "Is a Manager"
        }
        root.addView(cbManager)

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
            text = "Enter employee information"
            textSize = 15f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 0))
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        root.addView(tvStatus)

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

        val adapter = EmployeeAdapter(this, employees)
        lvEmployees.adapter = adapter

        btnAdd.setOnClickListener {
            val id = etId.text.toString().trim()
            val fullName = etFullName.text.toString().trim()

            if (id.isEmpty()) {
                etId.error = "Enter employee ID"
                return@setOnClickListener
            }

            if (fullName.isEmpty()) {
                etFullName.error = "Enter full name"
                return@setOnClickListener
            }

            val employee = Employee(
                id = id,
                fullName = fullName,
                isManager = cbManager.isChecked
            )

            employees.add(employee)
            adapter.notifyDataSetChanged()

            etId.text.clear()
            etFullName.text.clear()
            cbManager.isChecked = false
            tvStatus.text = "$STUDENT_ID | Added: $fullName"
        }

        lvEmployees.setOnItemClickListener { _, _, position, _ ->
            val employee = employees[position]
            tvStatus.text =
                "$STUDENT_ID | ${employee.id} - ${employee.fullName}"
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}