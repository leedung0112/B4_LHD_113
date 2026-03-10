package com.example.bai4dangnhap

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai4)

        // Ánh xạ (bind) các view từ layout activity_bai4.xml vào code Kotlin
        val edtUsername113 = findViewById<EditText>(R.id.edtUsername113)
        val edtPassword113 = findViewById<EditText>(R.id.edtPassword113)
        val btnLogin113 = findViewById<Button>(R.id.btnLogin113)

        // Thiết lập sự kiện lắng nghe click cho nút Login
        btnLogin113.setOnClickListener {
            // Lấy dữ liệu người dùng nhập vào từ EditText
            val username113 = edtUsername113.text.toString()
            val password113 = edtPassword113.text.toString()

            // Kiểm tra thông tin đăng nhập theo yêu cầu
            if (username113 == "admin" && password113 == "123") {
                // Nếu đúng: admin/123 -> Đăng nhập thành công
                Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show()
            } else {
                // Ngược lại: Sai tài khoản hoặc mật khẩu
                Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}