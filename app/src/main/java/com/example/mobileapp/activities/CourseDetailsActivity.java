package com.example.mobileapp.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Course;
import com.example.mobileapp.model.Faculty;

public class CourseDetailsActivity extends AppCompatActivity {

    private TextView tvCourseName, tvCourseCode, tvFacultyName;
    private Button btnDelete, btnBack;
    private DatabaseHelper db;
    private int courseId;
    private Course course;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        db = new DatabaseHelper(this);

        tvCourseName = findViewById(R.id.tvCourseName);
        tvCourseCode = findViewById(R.id.tvCourseCode);
        tvFacultyName = findViewById(R.id.tvFacultyName);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        // Get data from intent
        courseId = getIntent().getIntExtra("courseId", -1);
        String courseName = getIntent().getStringExtra("courseName");
        String courseCode = getIntent().getStringExtra("courseCode");

        // Display course info
        tvCourseName.setText("Course: " + courseName);
        tvCourseCode.setText("Code: " + courseCode);

        // Get full course object to display faculty
        course = db.getCourseById(courseId);
        if (course != null) {
            Faculty faculty = db.getFacultyById(course.getFacultyId()); // use getter
            String facultyName = (faculty != null) ? faculty.getName() : "N/A"; // use getter
            tvFacultyName.setText("Faculty: " + facultyName);
        }

        btnDelete.setOnClickListener(v -> deleteCourse());
        btnBack.setOnClickListener(v -> finish());
    }

    private void deleteCourse() {
        long deleted = db.deleteCourse(courseId);
        if (deleted > 0) {
            Toast.makeText(this, "Course deleted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to delete course", Toast.LENGTH_SHORT).show();
        }
    }
}
