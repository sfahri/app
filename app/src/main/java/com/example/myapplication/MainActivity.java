package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. TOMBOL UNTUK BUKA BROWSER (jika sudah ada)
        Button btnOpenBrowse = findViewById(R.id.btnOpenBrowse);
        if (btnOpenBrowse != null) {
            btnOpenBrowse.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Fitur Browser", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // 2. TOMBOL UNTUK LUAS LINGKARAN (BARU)
        Button btnCircleArea = findViewById(R.id.btnCircleArea);
        btnCircleArea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CircleAreaActivity.class);
                startActivity(intent);
            }
        });
    }

    // ========== MENU OPTIONS ==========
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_second_activity) {
            Intent intent = new Intent(this, SecondActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_show_toast) {
            Toast.makeText(this, "Hello from MainActivity!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_exit) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}