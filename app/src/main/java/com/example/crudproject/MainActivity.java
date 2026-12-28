package com.example.crudproject;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    UniversityDB udb;
    SQLiteDatabase db;
    EditText edt_Avg, edt_LastName, edt_StdNo;
    Button btn_Insert, btn_Delete, btn_Update, btn_Read, btn_FirstOne, btn_LastOne, btn_Next, btn_Previous;
    Cursor cursor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edt_Avg = findViewById(R.id.edt_Avg);
        edt_LastName = findViewById(R.id.edt_LastName);
        edt_StdNo = findViewById(R.id.edt_StdNo);

        btn_Insert = findViewById(R.id.btn_Insert);
        btn_Read = findViewById(R.id.btn_Read);
        btn_Delete = findViewById(R.id.btn_Delete);
        btn_Update = findViewById(R.id.btn_Update);
        btn_FirstOne = findViewById(R.id.btn_FirstOne);
        btn_LastOne = findViewById(R.id.btn_LastOne);
        btn_Next = findViewById(R.id.btn_Next);
        btn_Previous = findViewById(R.id.btn_Previous);

        udb = new UniversityDB(this);
        db = udb.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM Students", null);

        btn_Insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db = udb.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put("StudentID",edt_StdNo.getText().toString());
                values.put("LastName",edt_LastName.getText().toString());
                values.put("Average",edt_Avg.getText().toString());

                db.insert("Students",null,values);

                cursor.close();

                cursor = db.rawQuery("SELECT * FROM Students", null);

                cursor.moveToLast();
            }
        });

        btn_Delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                db = udb.getWritableDatabase();

                String studentID = edt_StdNo.getText().toString().trim();

                db.delete("Students", "StudentID = ?", new String[]{studentID});

                cursor.close();

                cursor = db.rawQuery("SELECT * FROM Students", null);

                if (cursor.moveToFirst()) {
                    edt_StdNo.setText(cursor.getString(0));
                    edt_LastName.setText(cursor.getString(1));
                    edt_Avg.setText(cursor.getString(2));
                }
                else {
                    edt_StdNo.setText("");
                    edt_LastName.setText("");
                    edt_Avg.setText("");
                }
            }
        });

        btn_Update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                db = udb.getWritableDatabase();

                ContentValues values = new ContentValues();
                values.put("LastName", edt_LastName.getText().toString());
                values.put("Average", edt_Avg.getText().toString());

                String studentID = edt_StdNo.getText().toString().trim();

                db.update("Students", values, "StudentID = ?", new String[]{studentID});

                cursor.close();

                cursor = db.rawQuery("SELECT * FROM Students", null);

                cursor.moveToFirst();
            }
        });

        btn_Read.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (cursor.moveToFirst()) {

                    edt_StdNo.setText(cursor.getString(0));
                    edt_LastName.setText(cursor.getString(1));
                    edt_Avg.setText(cursor.getString(2));

                } else {
                    Toast.makeText(MainActivity.this, "No students found!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btn_FirstOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (cursor.moveToFirst()) {
                    edt_StdNo.setText(cursor.getString(0));
                    edt_LastName.setText(cursor.getString(1));
                    edt_Avg.setText(cursor.getString(2));
                }
                else {
                    Toast.makeText(MainActivity.this, "No students found!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btn_LastOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (cursor.moveToLast()) {
                    edt_StdNo.setText(cursor.getString(0));
                    edt_LastName.setText(cursor.getString(1));
                    edt_Avg.setText(cursor.getString(2));
                }
                else {
                    Toast.makeText(MainActivity.this, "No students found!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btn_Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!cursor.moveToNext())
                    cursor.moveToFirst();

                edt_StdNo.setText(cursor.getString(0));
                edt_LastName.setText(cursor.getString(1));
                edt_Avg.setText(cursor.getString(2));
            }
        });

        btn_Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!cursor.moveToPrevious())
                    cursor.moveToLast();

                edt_StdNo.setText(cursor.getString(0));
                edt_LastName.setText(cursor.getString(1));
                edt_Avg.setText(cursor.getString(2));
            }
        });
    }
}