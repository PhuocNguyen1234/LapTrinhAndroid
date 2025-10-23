package com.example.bai7;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class SpinnerActivity extends AppCompatActivity {

    private Spinner spnCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.spinner);

        //Ánh xạ Spinner
        spnCategory = findViewById(R.id.spnCategory);

        //Tạo danh sách dữ liệu
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Android");
        list.add("PHP");
        list.add("C#");
        list.add("ASP.NET");

        // Tạo Adapter để liên kết dữ liệu và View
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_selected_item,
                list
        );

        //Định dạng hiển thị khi xổ danh sách ra
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);

        //Gắn Adapter vào Spinner
        spnCategory.setAdapter(adapter);

        //Bắt sự kiện khi người dùng chọn item
        spnCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String item = spnCategory.getSelectedItem().toString();
                Toast.makeText(SpinnerActivity.this, item, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Không chọn gì cả
            }
        });
    }
}