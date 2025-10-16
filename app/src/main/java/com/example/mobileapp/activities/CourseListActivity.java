package com.example.mobileapp.activities;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Course;
import com.example.mobileapp.model.Faculty;

import java.util.List;

public class CourseListActivity extends AppCompatActivity {

    private TableLayout tableCourses;
    private Button btnAddCourse;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_list); // your existing XML

        tableCourses = findViewById(R.id.tableCourses);
        btnAddCourse = findViewById(R.id.btnAddCourse);
        db = new DatabaseHelper(this);

        loadCourseTable();

        btnAddCourse.setOnClickListener(v ->
                startActivity(new Intent(this, AddCourseActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCourseTable();
    }

    private void loadCourseTable() {
        tableCourses.removeAllViews();

        List<Course> courses = db.getAllCourses();
        if (courses.isEmpty()) {
            Toast.makeText(this, "No courses found. Add a course first!", Toast.LENGTH_LONG).show();
            return;
        }

        // Header row
        TableRow header = new TableRow(this);
        String[] headers = {"ID", "Name", "Code", "Faculty", "Edit", "Delete"};
        for (String h : headers) {
            TextView tv = new TextView(this);
            tv.setText(h);
            tv.setTypeface(null, Typeface.BOLD);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(16); // slightly smaller header
            tv.setPadding(12, 12, 12, 12);
            header.addView(tv);
        }
        tableCourses.addView(header);

        for (Course c : courses) {
            TableRow row = new TableRow(this);

            TextView tvId = new TextView(this);
            tvId.setText(String.valueOf(c.getId()));
            tvId.setGravity(Gravity.CENTER);
            tvId.setTextSize(14);
            tvId.setPadding(8, 8, 8, 8);
            row.addView(tvId);

            TextView tvName = new TextView(this);
            tvName.setText(c.getName());
            tvName.setGravity(Gravity.CENTER);
            tvName.setTextSize(14);
            tvName.setPadding(8, 8, 8, 8);
            row.addView(tvName);

            TextView tvCode = new TextView(this);
            tvCode.setText(c.getCode());
            tvCode.setGravity(Gravity.CENTER);
            tvCode.setTextSize(14);
            tvCode.setPadding(8, 8, 8, 8);
            row.addView(tvCode);

            Faculty f = db.getFacultyById(c.getFacultyId());
            TextView tvFac = new TextView(this);
            tvFac.setText(f != null ? f.getName() : "-");
            tvFac.setGravity(Gravity.CENTER);
            tvFac.setTextSize(14);
            tvFac.setPadding(8, 8, 8, 8);
            row.addView(tvFac);

            // Edit button
            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setTextSize(12); // smaller button text
            btnEdit.setPadding(6, 6, 6, 6);
            btnEdit.setOnClickListener(v -> {
                Intent intent = new Intent(CourseListActivity.this, AddCourseActivity.class);
                intent.putExtra("courseId", c.getId());
                intent.putExtra("courseName", c.getName());
                intent.putExtra("courseCode", c.getCode());
                intent.putExtra("facultyId", c.getFacultyId());
                startActivity(intent);
            });
            row.addView(btnEdit);

            // Delete button
            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setTextSize(12); // smaller button text
            btnDelete.setPadding(6, 6, 6, 6);
            btnDelete.setOnClickListener(v -> {
                db.deleteCourse(c.getId());
                Toast.makeText(this, "Course deleted", Toast.LENGTH_SHORT).show();
                loadCourseTable();
            });
            row.addView(btnDelete);

            tableCourses.addView(row);
        }
    }
}
