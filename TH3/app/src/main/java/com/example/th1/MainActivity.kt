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

// Lớp cha của nhân viên
open class Employee(
    val id: String,
    val name: String
) {
    // Đặt lương mặc định bằng 0
    open fun tinhLuong(): Double = 0.0

    // Ghép mã và tên nhân viên
    override fun toString(): String = "$id - $name"
}

// Nhân viên chính thức
class EmployeeFulltime(id: String, name: String) : Employee(id, name) {
    // Ấn định lương FullTime bằng 500
    override fun tinhLuong(): Double = 500.0

    // Ghép thông tin và lương FullTime
    override fun toString(): String =
        "${super.toString()} --> FullTime=${tinhLuong()}"
}

// Nhân viên thời vụ
class EmployeeParttime(id: String, name: String) : Employee(id, name) {
    // Ấn định lương PartTime bằng 200
    override fun tinhLuong(): Double = 200.0

    // Ghép thông tin và lương PartTime
    override fun toString(): String =
        "${super.toString()} --> PartTime=${tinhLuong()}"
}

class MainActivity : ComponentActivity() {

    companion object {
        private const val STUDENT_ID = "24520046"
    }

    // Khởi tạo màn hình quản lý
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "TH3 - $STUDENT_ID"

        // Tạo danh sách nhân viên trống
        val employees = arrayListOf<Employee>()

        // Xếp các phần theo chiều dọc
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }

        // Tạo thanh tiêu đề xanh
        val header = TextView(this).apply {
            text = "$STUDENT_ID | Employee management"
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 0))
            setPadding(dp(10), dp(12), dp(10), dp(12))
        }
        // Đặt tiêu đề trên cùng
        root.addView(
            header,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        // Tạo ô nhập mã nhân viên
        val etId = EditText(this).apply {
            hint = "Employee ID"
            isSingleLine = true
        }

        // Tạo ô nhập tên nhân viên
        val etName = EditText(this).apply {
            hint = "Employee name"
            isSingleLine = true
        }

        // Ghép nhãn với ô nhập
        fun addInputRow(labelText: String, input: EditText) {
            // Xếp hai thành phần nằm ngang
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            // Tạo nhãn ID hoặc Name
            val label = TextView(this).apply {
                text = labelText
                textSize = 16f
                setPadding(dp(6), dp(12), dp(6), dp(12))
            }

            // Đặt nhãn bên trái
            row.addView(
                label,
                LinearLayout.LayoutParams(dp(105), ViewGroup.LayoutParams.WRAP_CONTENT)
            )
            // Ô nhập chiếm phần còn lại
            row.addView(
                input,
                LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            )
            // Thêm hàng vào khung chính
            root.addView(row)
        }

        // Tạo hàng nhập mã
        addInputRow("ID:", etId)
        // Tạo hàng nhập tên
        addInputRow("Name:", etName)

        // Chỉ cho chọn một loại
        val radioGroup = RadioGroup(this).apply {
            orientation = RadioGroup.HORIZONTAL
        }

        // Tạo nút chọn FullTime
        val rbFulltime = RadioButton(this).apply {
            // Cấp mã riêng cho nút
            id = View.generateViewId()
            text = "FullTime"
            // Chọn sẵn FullTime
            isChecked = true
        }

        // Tạo nút chọn PartTime
        val rbParttime = RadioButton(this).apply {
            id = View.generateViewId()
            text = "PartTime"
        }

        // Gom hai nút vào nhóm
        radioGroup.addView(rbFulltime)
        radioGroup.addView(rbParttime)
        // Đặt nhóm dưới ô tên
        root.addView(radioGroup)

        // Tạo nút thêm nhân viên
        val btnAdd = Button(this).apply {
            text = "Add employee"
        }
        // Đặt nút dưới nhóm FullTime/PartTime
        root.addView(
            btnAdd,
            // Rộng hết khung, cao vừa chữ
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        // Tạo thanh thông báo xanh
        val tvStatus = TextView(this).apply {
            text = "Select an employee to see details"
            textSize = 15f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(0, 128, 0))
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        // Đặt thông báo dưới nút
        root.addView(
            tvStatus,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        // Tạo khung danh sách nhân viên
        val lvEmployees = ListView(this)
        // Chiếm hết chiều cao còn lại
        root.addView(
            lvEmployees,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        // Hiển thị toàn bộ giao diện
        setContentView(root)

        // Hiển thị từng dòng bằng toString()
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            employees
        )
        // Kết nối adapter với ListView
        lvEmployees.adapter = adapter

        // Xử lý khi bấm Add
        btnAdd.setOnClickListener {
            // Đọc mã, bỏ khoảng trắng thừa
            val id = etId.text.toString().trim()
            // Đọc tên, bỏ khoảng trắng thừa
            val name = etName.text.toString().trim()

            // Báo lỗi nếu thiếu mã
            if (id.isEmpty()) {
                etId.error = "Enter employee ID"
                return@setOnClickListener
            }

            // Báo lỗi nếu thiếu tên
            if (name.isEmpty()) {
                etName.error = "Enter employee name"
                return@setOnClickListener
            }

            // Tạo nhân viên theo lựa chọn
            val employee: Employee =
                if (radioGroup.checkedRadioButtonId == rbFulltime.id) {
                    EmployeeFulltime(id, name)
                } else {
                    EmployeeParttime(id, name)
                }

            // Thêm nhân viên vào danh sách
            employees.add(employee)
            // Báo ListView cập nhật dữ liệu
            adapter.notifyDataSetChanged()

            // Xóa nội dung hai ô nhập
            etId.text.clear()
            etName.text.clear()
            // Hiện nhân viên vừa thêm
            tvStatus.text = "$STUDENT_ID | Added: ${employee}"
        }

        // Xử lý khi chạm một dòng
        lvEmployees.setOnItemClickListener { _, _, position, _ ->
            // Lấy đúng nhân viên được chọn
            val employee = employees[position]
            // Hiện vị trí và lương
            tvStatus.text =
                "$STUDENT_ID | position: $position | ${employee} | salary=${employee.tinhLuong()}"
        }
    }

    // Đổi đơn vị dp sang pixel
    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}