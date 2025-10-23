package com.example.baitap9;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lvContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvContact = findViewById(R.id.lvContact);

        ArrayList<Contact> arrContact = new ArrayList<>();
            arrContact.add(new Contact("Nguyễn Hữu Phước", "23115053122132", Color.RED));
        arrContact.add(new Contact("Võ Quốc Trung", "23115253122132", Color.GREEN));
        arrContact.add(new Contact("Nguyễn Lê Trung", "151250533308", Color.GRAY));
        arrContact.add(new Contact("Võ Nguyên", "114568973207", Color.YELLOW));
        arrContact.add(new Contact("Phạm Nguyễn Huy Hoàng", "12345633113", Color.BLUE));
        arrContact.add(new Contact("Đỗ Thiên Hương", "1456780532378", Color.CYAN));

        CustomAdapter adapter = new CustomAdapter(this, R.layout.row_listview, arrContact);
        lvContact.setAdapter(adapter);
    }
}