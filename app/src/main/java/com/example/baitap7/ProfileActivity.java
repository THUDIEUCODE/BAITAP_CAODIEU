package com.example.baitap7;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName;
    private TextView tvDisplayUsername;
    private TextView tvDisplayEmail;
    private ImageView btnSetting;
    private TextView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 0. Khởi tạo các View
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvDisplayUsername = findViewById(R.id.tv_display_username);
        tvDisplayEmail = findViewById(R.id.tv_display_email);
        btnSetting = findViewById(R.id.btn_setting);
        btnBack = findViewById(R.id.btn_back);

        // 1. Nhận dữ liệu Username
        String defaultName = getString(R.string.default_profile_name);
        String username = defaultName;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString(LoginActivity.EXTRA_USERNAME, defaultName);
        }

        // 2. Hiển thị thông tin account login

        // 🌟 ĐÃ SỬA: Chỉ hiển thị tên đăng nhập, bỏ logic kiểm tra admin/Cao Dieu
        tvProfileName.setText(username);

        // Hiển thị "User Name: [username]"
        tvDisplayUsername.setText(getString(R.string.display_username_format, username));

        // Hiển thị Email động: Email: [username]@example.com
        String dynamicEmail = getString(R.string.display_email, username);
        tvDisplayEmail.setText(dynamicEmail);


        // 3. Xử lý sự kiện click cho nút Setting (Logout) và nút Back
        View.OnClickListener backToLoginListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, R.string.toast_back_to_login, Toast.LENGTH_SHORT).show();
                finish();
            }
        };

        btnSetting.setOnClickListener(backToLoginListener);
        btnBack.setOnClickListener(backToLoginListener);
    }
}