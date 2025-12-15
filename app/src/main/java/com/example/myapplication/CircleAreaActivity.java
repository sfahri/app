package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CircleAreaActivity extends AppCompatActivity {

    EditText inputRadius;
    Button btnCalculate;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_circle_area);

        // Inisialisasi komponen
        inputRadius = findViewById(R.id.inputRadius);
        btnCalculate = findViewById(R.id.btnCalculate);
        textResult = findViewById(R.id.textResult);

        // Handler tombol hitung
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hitungLuasLingkaran();
            }
        });
    }

    private void hitungLuasLingkaran() {
        String radiusStr = inputRadius.getText().toString().trim();

        if (radiusStr.isEmpty()) {
            inputRadius.setError("Masukkan nilai jari-jari!");
            inputRadius.requestFocus();
            return;
        }

        try {
            double r = Double.parseDouble(radiusStr);

            if (r <= 0) {
                inputRadius.setError("Jari-jari harus lebih dari 0!");
                return;
            }

            // Rumus luas lingkaran: π * r²
            double luas = Math.PI * r * r;

            // Format hasil dengan 2 desimal
            String hasil = String.format("Luas Lingkaran = %.2f", luas);
            textResult.setText(hasil);

        } catch (NumberFormatException e) {
            inputRadius.setError("Masukkan angka yang valid!");
        }
    }
}