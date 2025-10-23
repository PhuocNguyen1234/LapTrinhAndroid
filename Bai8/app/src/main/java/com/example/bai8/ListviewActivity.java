package com.example.bai8;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class ListviewActivity extends AppCompatActivity {
    private ListView lvMaSinhVien;

    private String[] danhSachSinhVien = {
            "Nguyễn Hữu Phước - 161250533502",
            "Ngô Thảo Vân - 161250533405",
            "Nguyễn Thảo Quyên - 151250533308",
            "Lê Trường Thọ - 161250533207",
            "Nguyễn Quốc Định - 151250533113",
            "Ngô Nhật Trường - 131250532378",
            "Trần Văn Hậu - 161250533204",
            "Phạm Ngọc Minh - 171250533501",
            "Trần Thị Mai - 161250533210",
            "Nguyễn Đức Anh - 151250533322",
            "Võ Minh Quân - 171250533409",
            "Nguyễn Tấn Dũng - 161250533512",
            "Huỳnh Thanh Bình - 151250533220",
            "Trần Quốc Huy - 161250533333",
            "Phạm Thị Thu Trang - 151250533129",
            "Lê Hoàng Nam - 171250533518",
            "Nguyễn Văn Tâm - 161250533410",
            "Trần Ngọc Anh - 171250533311",
            "Ngô Phước Hậu - 161250533207",
            "Phan Văn Toàn - 151250533209",
            "Nguyễn Thị Hồng - 161250533404",
            "Đỗ Minh Tiến - 171250533230",
            "Lưu Văn Khang - 161250533421",
            "Trần Bảo Long - 151250533101",
            "Nguyễn Hải Yến - 161250533405",
            "Lê Văn Kiệt - 151250533140",
            "Phan Ngọc Quý - 171250533509",
            "Trương Minh Đức - 161250533207",
            "Nguyễn Thị Thảo - 171250533301",
            "Đặng Thành Tâm - 161250533401",
            "Võ Thị Kim Anh - 151250533204",
            "Nguyễn Nhật Nam - 161250533308",
            "Trần Minh Phương - 171250533507",
            "Phạm Văn Khải - 151250533150",
            "Nguyễn Quang Huy - 171250533214",
            "Trần Thị Lan - 161250533102",
            "Lê Nhật Linh - 171250533509",
            "Đinh Thị Bích - 151250533312",
            "Nguyễn Đức Hiếu - 161250533407",
            "Phạm Quốc Bảo - 171250533319"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listview);

        // Ánh xạ ListView
        lvMaSinhVien = findViewById(R.id.lvMaSinhVien);

        // Tạo adapter để hiển thị danh sách
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.list_item_ma_sinh_vien,  // layout hiển thị từng dòng
                R.id.tvMaSinhVien,                // ID TextView trong layout dòng
                danhSachSinhVien                  // Dữ liệu nguồn
        );

        // Gắn adapter vào ListView
        lvMaSinhVien.setAdapter(adapter);
    }
}
