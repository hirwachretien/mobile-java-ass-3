package com.example.mobileapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileapp.model.SQLiteHelper;
import com.example.mobileapp.model.SQLiteHelper.Faculty;
import com.example.mobileapp.model.SQLiteHelper.StudentWithFaculty;
import java.util.ArrayList;
import java.util.List;

public class FacultyDetailsActivity extends AppCompatActivity {

    private TextView tvFacultyName, tvDeanName;
    private ListView lvStudents;
    private Button btnAddStudent, btnViewCourses;
    private SQLiteHelper db;
    private int facultyId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_details);

        tvFacultyName = findViewById(R.id.tvFacultyName);
        tvDeanName = findViewById(R.id.tvDeanName);
        lvStudents = findViewById(R.id.lvStudents);
        btnAddStudent = findViewById(R.id.btnAddStudent);
        btnViewCourses = findViewById(R.id.btnViewCourses);
        db = new SQLiteHelper(this);

        facultyId = getIntent().getIntExtra("facultyId", -1);
        String facultyName = getIntent().getStringExtra("facultyName");

        Faculty faculty = db.getFacultyById(facultyId);
        if (faculty != null) {
            tvFacultyName.setText("Faculty: " + faculty.name);
            tvDeanName.setText("Dean: " + (faculty.dean != null ? faculty.dean : "—"));
        } else {
            tvFacultyName.setText("Faculty: " + facultyName);
        }

        loadStudents();

        btnAddStudent.setOnClickListener(v -> {
            Intent intent = new Intent(FacultyDetailsActivity.this, AddStudentActivity.class);
            intent.putExtra("facultyId", facultyId);
            startActivity(intent);
        });

        btnViewCourses.setOnClickListener(v -> {
            Intent intent = new Intent(FacultyDetailsActivity.this, CourseListActivity.class);
            intent.putExtra("facultyId", facultyId);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }

    private void loadStudents() {
        List<StudentWithFaculty> students = db.getStudentsByFacultyId(facultyId);
        ArrayList<String> display = new ArrayList<>();
        for (StudentWithFaculty s : students) {
            display.add(s.fullName + " (" + s.gender + ")");
        }
        lvStudents.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, display));
    }
}
