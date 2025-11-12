package com.example.ksiazkaadresowa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;

public class MainActivity extends AppCompatActivity {

    EditText etName, etPhone;
    Button btnAdd, btnShow;
    TextView tvList;
    ContactsDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnAdd = findViewById(R.id.btnAdd);
        btnShow = findViewById(R.id.btnShow);
        tvList = findViewById(R.id.tvList);
        dbHelper = new ContactsDatabaseHelper(this);

        btnAdd.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(ContactsDatabaseHelper.COLUMN_NAME, etName.getText().toString());
            values.put(ContactsDatabaseHelper.COLUMN_PHONE, etPhone.getText().toString());
            db.insert(ContactsDatabaseHelper.TABLE_CONTACTS, null, values);
            db.close();
            Toast.makeText(this, "Dodano kontakt!", Toast.LENGTH_SHORT).show();
        });

        btnShow.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.query(ContactsDatabaseHelper.TABLE_CONTACTS, null, null, null, null, null, null);
            StringBuilder sb = new StringBuilder();
            while (cursor.moveToNext()) {
                sb.append(cursor.getInt(0)).append(". ")
                        .append(cursor.getString(1)).append(" - ")
                        .append(cursor.getString(2)).append("\n");
            }
            tvList.setText(sb.toString());
            cursor.close();
            db.close();
        });
    }
}
