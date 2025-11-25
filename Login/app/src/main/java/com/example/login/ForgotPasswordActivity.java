package com.example.login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etEmail;
    private Button btnSubmit, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_forgot_password);

        // Liên kết giao diện
        etEmail = findViewById(R.id.etEmail);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnBack = findViewById(R.id.btnBack);

        // Nút Submit
        btnSubmit.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show();
            } else {
                // Thêm logic gửi email (thay thế logic bên dưới bằng API thực tế)
                sendPasswordResetEmail(email);
            }
        });

        // Nút Back
        btnBack.setOnClickListener(v -> finish()); // Kết thúc Activity và quay lại màn hình trước
    }

    // Hàm giả lập gửi email reset mật khẩu
    private void sendPasswordResetEmail(String email) {
        // Hiện thông báo (logic thực tế nên dùng API hoặc Firebase)
        Toast.makeText(this, "Password reset link sent to: " + email, Toast.LENGTH_LONG).show();
    }
}
