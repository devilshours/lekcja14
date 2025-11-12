package com.example.implementacjausuwania;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class MainActivity extends AppCompatActivity {

    EditText etContent, etId, etNewContent;
    Button btnAdd, btnShow, btnDelete, btnUpdate;
    TextView tvResult;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etContent = findViewById(R.id.etContent);
        etId = findViewById(R.id.etId);
        etNewContent = findViewById(R.id.etNewContent);
        btnAdd = findViewById(R.id.btnAdd);
        btnShow = findViewById(R.id.btnShow);
        btnDelete = findViewById(R.id.btnDelete);
        btnUpdate = findViewById(R.id.btnUpdate);
        tvResult = findViewById(R.id.tvResult);

        dbHelper = new DatabaseHelper(this);

        btnAdd.setOnClickListener(v -> {
            String content = etContent.getText().toString();
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_CONTENT, content);
            db.insert(DatabaseHelper.TABLE_NOTES, null, values);
            db.close();
            Toast.makeText(this, "Dodano notatkę!", Toast.LENGTH_SHORT).show();
        });

        btnShow.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.query(DatabaseHelper.TABLE_NOTES, null, null, null, null, null, null);
            StringBuilder sb = new StringBuilder();

            while (cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID));
                String content = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CONTENT));
                sb.append(id).append(". ").append(content).append("\n");
            }

            cursor.close();
            db.close();
            tvResult.setText(sb.toString());
        });

        btnDelete.setOnClickListener(v -> {
            String idToDelete = etId.getText().toString();
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            db.delete(DatabaseHelper.TABLE_NOTES, DatabaseHelper.COLUMN_ID + " = ?", new String[]{idToDelete});
            db.close();
            Toast.makeText(this, "Usunięto notatkę!", Toast.LENGTH_SHORT).show();
        });

        btnUpdate.setOnClickListener(v -> {
            String idToUpdate = etId.getText().toString();
            String newContent = etNewContent.getText().toString();
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_CONTENT, newContent);
            db.update(DatabaseHelper.TABLE_NOTES, values, DatabaseHelper.COLUMN_ID + " = ?", new String[]{idToUpdate});
            db.close();
            Toast.makeText(this, "Zaktualizowano notatkę!", Toast.LENGTH_SHORT).show();
        });
    }
}
