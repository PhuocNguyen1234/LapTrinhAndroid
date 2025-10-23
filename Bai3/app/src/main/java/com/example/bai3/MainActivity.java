package com.example.bai3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtNumber;
    private Button btnCheck;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        edtNumber = findViewById(R.id.edtNumber);
        btnCheck = findViewById(R.id.btnCheck);
        txtResult = findViewById(R.id.txtResult);

        // Xử lý sự kiện khi nhấn nút
        btnCheck.setOnClickListener(v -> {
            try {
                int num = Integer.parseInt(edtNumber.getText().toString());
                if (isPrime(num)) {
                    txtResult.setText("✅ " + num + " là số nguyên tố.");
                } else {
                    txtResult.setText("❌ " + num + " không phải số nguyên tố.");
                }
            } catch (NumberFormatException e) {
                txtResult.setText("⚠️ Vui lòng nhập số hợp lệ!");
            }
        });
    }

    // Hàm kiểm tra số nguyên tố
    private boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}