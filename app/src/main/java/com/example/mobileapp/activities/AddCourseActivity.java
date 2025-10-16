package com.example.mobileapp.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Faculty;

import java.util.List;

public class AddCourseActivity extends AppCompatActivity {

    private EditText etCourseName, etCourseCode;
    private Spinner spFaculty;
    private Button btnSave, btnCancel;
    private DatabaseHelper db;
    private List<Faculty> faculties;

    private int courseId = -1; // -1 means new course, otherwise edit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        db = new DatabaseHelper(this);

        etCourseName = findViewById(R.id.etCourseName);
        etCourseCode = findViewById(R.id.etCourseCode);
        spFaculty = findViewById(R.id.spFaculty);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        loadFaculties();
        checkEditMode();

        btnSave.setOnClickListener(v -> saveCourse());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadFaculties() {
        faculties = db.getAllFaculties();
        if (faculties.isEmpty()) {
            Toast.makeText(this, "Please add a faculty first!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        String[] names = new String[faculties.size()];
        for (int i = 0; i < faculties.size(); i++) {
            names[i] = faculties.get(i).getName();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, names);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFaculty.setAdapter(adapter);
    }

    private void checkEditMode() {
        if (getIntent().hasExtra("courseId")) {
            courseId = getIntent().getIntExtra("courseId", -1);
            String courseName = getIntent().getStringExtra("courseName");
            String courseCode = getIntent().getStringExtra("courseCode");
            int facultyId = getIntent().getIntExtra("facultyId", -1);

            etCourseName.setText(courseName);
            etCourseCode.setText(courseCode);

            // set spinner selection
            for (int i = 0; i < faculties.size(); i++) {
                if (faculties.get(i).getId() == facultyId) {
                    spFaculty.setSelection(i);
                    break;
                }
            }
        }
    }

    private void saveCourse() {
        String courseName = etCourseName.getText().toString().trim();
        String courseCode = etCourseCode.getText().toString().trim();
        int selectedPosition = spFaculty.getSelectedItemPosition();

        if (courseName.isEmpty() || courseCode.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int facultyId = faculties.get(selectedPosition).getId();

        if (courseId == -1) {
            // Add new course
            long id = db.addCourse(courseName, courseCode, facultyId);
            if (id > 0) {
                Toast.makeText(this, "Course added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to add course", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update existing course
            long rows = db.updateCourse(courseId, courseName, courseCode, facultyId);
            if (rows > 0) {
                Toast.makeText(this, "Course updated successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to update course", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
