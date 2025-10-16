package com.example.mobileapp.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Course;
import com.example.mobileapp.model.Student;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddEnrollmentActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private Spinner spinnerStudents;
    private Spinner spinnerCourses;
    private Button btnEnroll;
    private Button btnCancel;

    private List<Student> students;
    private List<Course> courses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_enrollment);

        db = new DatabaseHelper(this);

        spinnerStudents = findViewById(R.id.spinnerStudents);
        spinnerCourses = findViewById(R.id.spinnerCourses);
        btnEnroll = findViewById(R.id.btnEnroll);
        btnCancel = findViewById(R.id.btnCancel);

        loadStudents();
        loadCourses();

        btnEnroll.setOnClickListener(v -> enrollStudent());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadStudents() {
        students = db.getAllStudents();

        if (students.isEmpty()) {
            Toast.makeText(this, "No students available", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] studentNames = new String[students.size()];
        for (int i = 0; i < students.size(); i++) {
            studentNames[i] = students.get(i).getFullName();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                studentNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStudents.setAdapter(adapter);
    }

    private void loadCourses() {
        courses = db.getAllCourses();

        if (courses.isEmpty()) {
            Toast.makeText(this, "No courses available", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] courseNames = new String[courses.size()];
        for (int i = 0; i < courses.size(); i++) {
            courseNames[i] = courses.get(i).getName() + " (" + courses.get(i).getCode() + ")";
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courseNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourses.setAdapter(adapter);
    }

    private void enrollStudent() {
        int studentPos = spinnerStudents.getSelectedItemPosition();
        int coursePos = spinnerCourses.getSelectedItemPosition();

        if (studentPos < 0 || coursePos < 0) {
            Toast.makeText(this, "Please select a student and a course", Toast.LENGTH_SHORT).show();
            return;
        }

        int studentId = students.get(studentPos).getId();
        int courseId = courses.get(coursePos).getId();

        // Get current date
        String enrollmentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        // Pass 3 parameters: studentId, courseId, and enrollment date
        long id = db.addEnrollment(studentId, courseId, enrollmentDate);

        if (id > 0) {
            Toast.makeText(this, "Enrollment successful", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Enrollment failed (maybe duplicate)", Toast.LENGTH_SHORT).show();
        }
    }
}