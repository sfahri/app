package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tvEmptyNotes;
    private FloatingActionButton fabAddNote;
    private DatabaseHelper dbHelper;
    private NoteAdapter adapter;
    private List<Note> notes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi view
        recyclerView = findViewById(R.id.recycler_view_notes);
        tvEmptyNotes = findViewById(R.id.tv_empty_notes);
        fabAddNote = findViewById(R.id.fab_add_note);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi database helper
        dbHelper = new DatabaseHelper(this);

        // Load data dari database
        loadNotes();

        // Setup adapter
        adapter = new NoteAdapter(notes, new NoteAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Note note) {
                // Tampilkan detail catatan
                showNoteDetail(note);
            }

            @Override
            public void onEditClick(Note note) {
                // Edit catatan
                editNote(note);
            }

            @Override
            public void onDeleteClick(Note note) {
                // Hapus catatan
                deleteNote(note);
            }
        });
        recyclerView.setAdapter(adapter);

        // Tombol tambah catatan
        fabAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddEditNoteActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    private void loadNotes() {
        notes = dbHelper.getAllNotes();
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (notes.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            tvEmptyNotes.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            tvEmptyNotes.setVisibility(View.GONE);
        }
    }

    private void showNoteDetail(Note note) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle(note.getTitle())
                .setMessage(note.getContent() + "\n\nDibuat: " + note.getTimestamp())
                .setPositiveButton("OK", null)
                .show();
    }

    private void editNote(Note note) {
        Intent intent = new Intent(MainActivity.this, AddEditNoteActivity.class);
        intent.putExtra("NOTE_ID", note.getId());
        startActivityForResult(intent, 2);
    }

    private void deleteNote(final Note note) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Hapus Catatan")
                .setMessage("Apakah Anda yakin ingin menghapus catatan \"" + note.getTitle() + "\"?")
                .setPositiveButton("Hapus", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        int deletedRows = dbHelper.deleteNote(note.getId());
                        if (deletedRows > 0) {
                            loadNotes();
                            adapter.updateNotes(notes);
                            updateEmptyView();
                            android.widget.Toast.makeText(MainActivity.this, "Catatan berhasil dihapus", android.widget.Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            // Refresh data
            loadNotes();
            adapter.updateNotes(notes);
            updateEmptyView();
        }
    }
}