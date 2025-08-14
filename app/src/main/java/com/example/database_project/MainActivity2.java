package com.example.database_project;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButtonToggleGroup;

public class MainActivity2 extends AppCompatActivity {
    private TextView view1;
    private Button select;
    private Button delete1;
    private EditText view2;
    private Button uptbtn;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        view1 = findViewById(R.id.textView);
        select = findViewById(R.id.button2);
        delete1 = findViewById(R.id.button3);
        view2 = findViewById(R.id.name1);
        uptbtn = findViewById(R.id.button6);
        db = openOrCreateDatabase("student_DB", MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS students (SID INTEGER PRIMARY KEY AUTOINCREMENT, Name TEXT, Password TEXT, Email TEXT)");
        select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                StringBuilder result = new StringBuilder();
                Cursor cursor  = db.rawQuery("select * from students", null);
                if(cursor.getCount()==0){
                    view1.setText("No value present");
                    return;
                }
                while(cursor.moveToNext()){
                    int ID = cursor.getInt(0);
                    String Name = cursor.getString(2);
                    String Password = cursor.getString(3);
                    String Email = cursor.getString(1);

                    result.append("id:").append(ID);
                    result.append('\n');
                    result.append("Name:").append(Name);
                    result.append('\n');
                    result.append("Password:").append(Password);
                    result.append('\n');
                    result.append("Email:").append(Email);
                    result.append('\n');
                }
                cursor.close();
                view1.setText(result.toString());
            }
        });

        delete1.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                String name = view2.getText().toString();
                String query = "DELETE FROM students where Name = '"+name+"' ";
                db.execSQL(query);

            }
        });

        uptbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
                startActivity(intent);
            }
        });

    }
}