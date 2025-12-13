package com.example.myapplication; // SESUAIKAN PACKAGE ANDA!

import android.os.Bundle;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ===== UNTUK BAGIAN 2: RELATIVE LAYOUT =====
        // setContentView(R.layout.relative_layout);

        // ===== UNTUK BAGIAN 3: GRID VIEW =====
        setContentView(R.layout.gridview);

        GridView gridView = findViewById(R.id.grid_view);
        ImageAdapter adapter = new ImageAdapter(this);
        gridView.setAdapter(adapter);
    }
}