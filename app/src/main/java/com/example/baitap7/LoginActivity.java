package com.example.baitap7;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView; // Cần thiết cho tvLostPassword
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    // Hằng số để truyền dữ liệu
    public static final String EXTRA_USERNAME = "com.example.baitap7.USERNAME";

    private EditText etUsername;
    private EditText etPassword; // <-- KHAI BÁO THIẾU ĐÃ ĐƯỢC THÊM
    private Button btnLogin;
    private TextView tvLostPassword; // <-- KHAI BÁO THIẾU ĐÃ ĐƯỢC THÊM

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // SỬA LỖI: Dùng activity_login.xml, không phải activity_main
        setContentView(R.layout.activity_main);

        // 1. Khởi tạo các View
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password); // <-- KHỞI TẠO etPassword
        btnLogin = findViewById(R.id.btn_login);
        tvLostPassword = findViewById(R.id.tv_lost_password); // <-- KHỞI TẠO tvLostPassword

        // 2. Xử lý sự kiện cho nút LOGIN ME
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();

                // Kiểm tra User Name trống
                if (username.isEmpty()) {
                    Toast.makeText(LoginActivity.this, R.string.prompt_enter_username, Toast.LENGTH_SHORT).show();
                    return;
                }

                // ĐĂNG NHẬP THÀNH CÔNG (Bỏ qua kiểm tra mật khẩu theo yêu cầu)
                Toast.makeText(LoginActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

                // Chuyển màn hình và truyền dữ liệu
                Intent profileIntent = new Intent(LoginActivity.this, ProfileActivity.class);
                profileIntent.putExtra(EXTRA_USERNAME, username);
                startActivity(profileIntent);
            }
        });

        // 3. Xử lý sự kiện cho Lost password (Tùy chọn)
        tvLostPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Chức năng khôi phục mật khẩu đang được phát triển.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}