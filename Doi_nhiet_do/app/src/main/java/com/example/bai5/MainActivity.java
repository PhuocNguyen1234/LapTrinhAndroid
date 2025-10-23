package com.example.bai5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    //Khai báo các biến giao diện
    EditText edtF, edtC;
    Button btnCF, btnFC, btnClear;
    DecimalFormat dcf = new DecimalFormat();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Ánh xạ ID
        edtF = findViewById(R.id.edtF);
        edtC = findViewById(R.id.edtC);
        btnCF = findViewById(R.id.btnCF);
        btnFC = findViewById(R.id.btnFC);
        btnClear = findViewById(R.id.btnClear);
        //Xử lý click
        btnCF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int C = Integer.parseInt(edtC.getText().toString());
                double F = (C * 1.8) + 32;
                edtF.setText(dcf.format(F) + "");
            }
        });
        btnFC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int F = Integer.parseInt(edtF.getText().toString());
                double C = (F-32)/1.8;
                edtC.setText(dcf.format(C) + "");
            }
        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtF.setText("");
                edtC.setText("");
            }
        });

    }
}