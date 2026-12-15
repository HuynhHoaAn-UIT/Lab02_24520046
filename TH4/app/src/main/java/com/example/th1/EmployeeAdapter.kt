package com.example.th1

import android.app.Activity
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class EmployeeAdapter(
    private val activity: Activity,
    private val employees: MutableList<Employee>
) : ArrayAdapter<Employee>(activity, 0, employees) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {
        val row = convertView ?: LayoutInflater.from(activity)
            .inflate(R.layout.item_employee, parent, false)

        val employee = employees[position]
        val tvFullName = row.findViewById<TextView>(R.id.item_employee_tv_fullname)
        val tvPosition = row.findViewById<TextView>(R.id.item_employee_tv_position)
        val ivManager = row.findViewById<ImageView>(R.id.item_employee_iv_manager)
        val llParent = row.findViewById<LinearLayout>(R.id.item_employee_ll_parent)

        tvFullName.text = "${employee.id} - ${employee.fullName}"

        if (employee.isManager) {
            ivManager.visibility = View.VISIBLE
            tvPosition.visibility = View.GONE
        } else {
            ivManager.visibility = View.GONE
            tvPosition.visibility = View.VISIBLE
            tvPosition.text = "Staff"
        }

        llParent.setBackgroundColor(
            if (position % 2 == 0) Color.WHITE else Color.rgb(220, 240, 248)
        )

        return row
    }
}