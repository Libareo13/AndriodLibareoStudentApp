package com.example.libareostudentapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editName, editGrade;
    private Button btnSave;
    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private StudentDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editGrade = findViewById(R.id.editGrade);
        btnSave = findViewById(R.id.btnSave);
        recyclerView = findViewById(R.id.recyclerView);

        db = StudentDatabase.getInstance(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadStudents();

        btnSave.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String grade = editGrade.getText().toString().trim();

            if (name.isEmpty() || grade.isEmpty()) {
                Toast.makeText(this, getString(R.string.msg_enter_both), Toast.LENGTH_SHORT).show();
            } else {
                db.studentDao().insert(new Student(name, grade));
                editName.setText("");
                editGrade.setText("");
                loadStudents();
                Toast.makeText(this, getString(R.string.msg_saved), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadStudents() {
        List<Student> students = db.studentDao().getAllStudents();
        adapter = new StudentAdapter(students);
        recyclerView.setAdapter(adapter);
    }
}
