package com.example.mobileapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Student;
import com.example.mobileapp.model.Faculty;

import java.util.ArrayList;
import java.util.List;

public class FacultyDetailsActivity extends AppCompatActivity {

    private TextView tvFacultyName, tvDeanName;
    private ListView lvStudents;
    private Button btnAddStudent;
    private DatabaseHelper db;
    private int facultyId;
    private List<Student> studentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_details);

        db = new DatabaseHelper(this);
        tvFacultyName = findViewById(R.id.tvFacultyName);
        tvDeanName = findViewById(R.id.tvDeanName);
        lvStudents = findViewById(R.id.lvStudents);
        btnAddStudent = findViewById(R.id.btnAddStudent);

        facultyId = getIntent().getIntExtra("facultyId", -1);
        String facultyName = getIntent().getStringExtra("facultyName");

        Faculty faculty = db.getFacultyById(facultyId);
        String deanName = (faculty != null) ? faculty.getDean() : "N/A";

        tvFacultyName.setText("Faculty: " + facultyName);
        tvDeanName.setText("Dean: " + deanName);

        loadStudents();

        btnAddStudent.setOnClickListener(v -> {
            Intent intent = new Intent(FacultyDetailsActivity.this, AddStudentActivity.class);
            intent.putExtra("facultyId", facultyId);
            startActivity(intent);
        });

        lvStudents.setOnItemClickListener((parent, view, position, id) -> {
            Student student = studentList.get(position);
            Intent intent = new Intent(FacultyDetailsActivity.this, StudentDetailsActivity.class);

            // Use getters instead of direct field access
            intent.putExtra("studentId", student.getId());
            intent.putExtra("fullName", student.getFullName());
            intent.putExtra("gender", student.getGender());
            intent.putExtra("email", student.getEmail());
            intent.putExtra("phone", student.getPhone());
            intent.putExtra("facultyName", student.getFacultyName() != null ? student.getFacultyName() : "N/A");

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }

    private void loadStudents() {
        studentList = db.getStudentsByFaculty(facultyId);
        ArrayList<String> displayList = new ArrayList<>();
        for (Student s : studentList) {
            displayList.add(s.getFullName() + " (" + s.getGender() + ")");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lvStudents.setAdapter(adapter);
    }
}
