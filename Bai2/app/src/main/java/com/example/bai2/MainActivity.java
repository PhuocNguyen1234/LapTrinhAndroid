package com.example.bai2;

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

    private EditText edtNum1, edtNum2;
    private TextView txtResult;
    private Button btnSum, btnSub, btnMul, btnDiv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        edtNum1 = findViewById(R.id.edtnum1);
        edtNum2 = findViewById(R.id.edtnum2);
        txtResult = findViewById(R.id.txtresult);
        btnSum = findViewById(R.id.btnsum);
        btnSub = findViewById(R.id.btnsub);
        btnMul = findViewById(R.id.btnmul);
        btnDiv = findViewById(R.id.btndiv);

        // Gắn sự kiện cho các nút
        btnSum.setOnClickListener(v -> calculate("+"));
        btnSub.setOnClickListener(v -> calculate("-"));
        btnMul.setOnClickListener(v -> calculate("*"));
        btnDiv.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String op) {
        try {
            double num1 = Double.parseDouble(edtNum1.getText().toString());
            double num2 = Double.parseDouble(edtNum2.getText().toString());
            double result = 0;

            switch (op) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        txtResult.setText("❌ Không thể chia cho 0!");
                        return;
                    }
                    break;
            }
            txtResult.setText("✅ Kết quả: " + result);
        } catch (NumberFormatException e) {
            txtResult.setText("⚠️ Vui lòng nhập đủ hai số!");
        }
    }
}