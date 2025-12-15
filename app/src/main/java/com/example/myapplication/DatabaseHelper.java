package com.example.myapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    // Database Info
    private static final String DATABASE_NAME = "notes.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Membuat tabel notes
        db.execSQL(NoteContract.NoteEntry.SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Jika perlu upgrade database
        db.execSQL(NoteContract.NoteEntry.SQL_DROP_TABLE);
        onCreate(db);
    }

    // CRUD Methods
    public long insertNote(String title, String content) {
        SQLiteDatabase db = this.getWritableDatabase();
        android.content.ContentValues values = new android.content.ContentValues();
        values.put(NoteContract.NoteEntry.COLUMN_TITLE, title);
        values.put(NoteContract.NoteEntry.COLUMN_CONTENT, content);

        long id = db.insert(NoteContract.NoteEntry.TABLE_NAME, null, values);
        db.close();
        return id;
    }

    public java.util.List<Note> getAllNotes() {
        java.util.List<Note> notes = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String[] projection = {
                NoteContract.NoteEntry.COLUMN_ID,
                NoteContract.NoteEntry.COLUMN_TITLE,
                NoteContract.NoteEntry.COLUMN_CONTENT,
                NoteContract.NoteEntry.COLUMN_TIMESTAMP
        };

        android.database.Cursor cursor = db.query(
                NoteContract.NoteEntry.TABLE_NAME,
                projection,
                null,
                null,
                null,
                null,
                NoteContract.NoteEntry.COLUMN_TIMESTAMP + " DESC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Note note = new Note();
                note.setId(cursor.getInt(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_ID)));
                note.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_TITLE)));
                note.setContent(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_CONTENT)));
                note.setTimestamp(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_TIMESTAMP)));
                notes.add(note);
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return notes;
    }

    public int updateNote(int id, String title, String content) {
        SQLiteDatabase db = this.getWritableDatabase();
        android.content.ContentValues values = new android.content.ContentValues();
        values.put(NoteContract.NoteEntry.COLUMN_TITLE, title);
        values.put(NoteContract.NoteEntry.COLUMN_CONTENT, content);

        String selection = NoteContract.NoteEntry.COLUMN_ID + " = ?";
        String[] selectionArgs = { String.valueOf(id) };

        int count = db.update(NoteContract.NoteEntry.TABLE_NAME, values, selection, selectionArgs);
        db.close();
        return count;
    }

    public int deleteNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selection = NoteContract.NoteEntry.COLUMN_ID + " = ?";
        String[] selectionArgs = { String.valueOf(id) };

        int deletedRows = db.delete(NoteContract.NoteEntry.TABLE_NAME, selection, selectionArgs);
        db.close();
        return deletedRows;
    }

    public Note getNoteById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {
                NoteContract.NoteEntry.COLUMN_ID,
                NoteContract.NoteEntry.COLUMN_TITLE,
                NoteContract.NoteEntry.COLUMN_CONTENT,
                NoteContract.NoteEntry.COLUMN_TIMESTAMP
        };

        String selection = NoteContract.NoteEntry.COLUMN_ID + " = ?";
        String[] selectionArgs = { String.valueOf(id) };

        android.database.Cursor cursor = db.query(
                NoteContract.NoteEntry.TABLE_NAME,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        Note note = null;
        if (cursor != null && cursor.moveToFirst()) {
            note = new Note();
            note.setId(cursor.getInt(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_ID)));
            note.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_TITLE)));
            note.setContent(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_CONTENT)));
            note.setTimestamp(cursor.getString(cursor.getColumnIndexOrThrow(NoteContract.NoteEntry.COLUMN_TIMESTAMP)));
            cursor.close();
        }
        db.close();
        return note;
    }
}