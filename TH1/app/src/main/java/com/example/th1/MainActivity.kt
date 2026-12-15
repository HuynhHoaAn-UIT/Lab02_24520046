package com.example.th1

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ArrayAdapter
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
        title = "ListviewActivity - $STUDENT_ID"

        val names = listOf("Tèo", "Tý", "Bin", "Bo")

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val tvSelection = TextView(this).apply {
            text = "$STUDENT_ID | Chọn một tên trong danh sách"
            setBackgroundColor(Color.rgb(0, 128, 0))
            setTextColor(Color.WHITE)
            textSize = 16f
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }

        val lvPerson = ListView(this)

        root.addView(
            tvSelection,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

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

        lvPerson.setOnItemClickListener { _, _, position, _ ->
            tvSelection.text =
                "$STUDENT_ID | position : $position ; value = ${names[position]}"
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}