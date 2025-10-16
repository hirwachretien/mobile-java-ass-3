package com.example.mobileapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Typeface;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Faculty;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btnManageFaculties, btnManageStudents, btnManageCourses, btnEnrollments;
    private TableLayout tableFaculties;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        btnManageFaculties = findViewById(R.id.btnManageFaculties);
        btnManageStudents = findViewById(R.id.btnManageStudents);
        btnManageCourses = findViewById(R.id.btnManageCourses);
        btnEnrollments = findViewById(R.id.btnEnrollments);
        tableFaculties = findViewById(R.id.tableFaculties);

        btnManageFaculties.setOnClickListener(v ->
                startActivity(new Intent(this, FacultyListActivity.class))
        );

        btnManageStudents.setOnClickListener(v ->
                startActivity(new Intent(this, StudentListActivity.class))
        );

        btnManageCourses.setOnClickListener(v ->
                startActivity(new Intent(this, CourseListActivity.class))
        );

        btnEnrollments.setOnClickListener(v ->
                startActivity(new Intent(this, EnrollmentListActivity.class))
        );

        loadFacultiesTable();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFacultiesTable();
    }

    private void loadFacultiesTable() {
        tableFaculties.removeAllViews();

        List<Faculty> faculties = db.getAllFaculties();
        if (faculties.isEmpty()) return;

        // Table Header
        TableRow headerRow = new TableRow(this);
        String[] headers = {"ID", "Faculty Name", "Dean"};
        for (String header : headers) {
            TextView tv = new TextView(this);
            tv.setText(header);
            tv.setTypeface(null, Typeface.BOLD);
            tv.setPadding(16, 16, 16, 16);
            tv.setGravity(Gravity.CENTER);
            headerRow.addView(tv);
        }
        tableFaculties.addView(headerRow);

        // Table Rows
        for (Faculty f : faculties) {
            TableRow row = new TableRow(this);

            TextView tvId = new TextView(this);
            tvId.setText(String.valueOf(f.getId())); // Use getter
            tvId.setPadding(16, 16, 16, 16);
            tvId.setGravity(Gravity.CENTER);
            row.addView(tvId);

            TextView tvName = new TextView(this);
            tvName.setText(f.getName()); // Use getter
            tvName.setPadding(16, 16, 16, 16);
            tvName.setGravity(Gravity.CENTER);
            row.addView(tvName);

            TextView tvDean = new TextView(this);
            tvDean.setText(f.getDean() != null ? f.getDean() : "N/A"); // Use getter
            tvDean.setPadding(16, 16, 16, 16);
            tvDean.setGravity(Gravity.CENTER);
            row.addView(tvDean);

            tableFaculties.addView(row);
        }
    }
}
