package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditNoteActivity extends AppCompatActivity {

    private EditText etTitle, etContent;
    private Button btnSave, btnCancel;
    private DatabaseHelper dbHelper;
    private int noteId = -1; // -1 berarti menambah catatan baru

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_note);

        // Inisialisasi view
        etTitle = findViewById(R.id.et_note_title);
        etContent = findViewById(R.id.et_note_content);
        btnSave = findViewById(R.id.btn_save);
        btnCancel = findViewById(R.id.btn_cancel);

        // Inisialisasi database helper
        dbHelper = new DatabaseHelper(this);

        // Cek apakah edit atau add
        if (getIntent().hasExtra("NOTE_ID")) {
            noteId = getIntent().getIntExtra("NOTE_ID", -1);
            loadNoteData();
        }

        // Tombol Save
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveNote();
            }
        });

        // Tombol Cancel
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void loadNoteData() {
        if (noteId != -1) {
            Note note = dbHelper.getNoteById(noteId);
            if (note != null) {
                etTitle.setText(note.getTitle());
                etContent.setText(note.getContent());
            }
        }
    }

    private void saveNote() {
        String title = etTitle.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        // Validasi
        if (title.isEmpty()) {
            etTitle.setError("Judul tidak boleh kosong");
            etTitle.requestFocus();
            return;
        }

        if (noteId == -1) {
            // Tambah catatan baru
            long id = dbHelper.insertNote(title, content);
            if (id != -1) {
                Toast.makeText(this, "Catatan berhasil disimpan", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan catatan", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Edit catatan
            int rowsAffected = dbHelper.updateNote(noteId, title, content);
            if (rowsAffected > 0) {
                Toast.makeText(this, "Catatan berhasil diupdate", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Gagal mengupdate catatan", Toast.LENGTH_SHORT).show();
            }
        }
    }
}