package com.example.database_project;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {
    private EditText id_text;
    private EditText name_text;
    private EditText email_text;
    private Button update_btn;
    SQLiteDatabase db;
    private Button previousbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        id_text = findViewById(R.id.idtext);
        name_text = findViewById(R.id.NameText);
        email_text = findViewById(R.id.EmailText);
        update_btn = findViewById(R.id.update);
        previousbtn = findViewById(R.id.previous);
        db = openOrCreateDatabase("student_DB", MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS students (SID INTEGER PRIMARY KEY AUTOINCREMENT, Name TEXT, Password TEXT, Email TEXT)");

        update_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = id_text.getText().toString();
                String name = name_text.getText().toString();
                String email = email_text.getText().toString();

                String query = "UPDATE students SET Email = '" + email + "' WHERE SID = '" + id + "' AND  Name = '" + name + "'";
                db.execSQL(query);
                Toast.makeText(getApplicationContext(), "Update Successful", Toast.LENGTH_SHORT).show();
            }
        });
    previousbtn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
            startActivity(intent);
        }
    });
    }
}