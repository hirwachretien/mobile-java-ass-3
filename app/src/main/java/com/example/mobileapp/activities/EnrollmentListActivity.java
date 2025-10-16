package com.example.mobileapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Enrollment;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentListActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private ListView lvEnrollments;
    private Button btnAddEnrollment;
    private List<Enrollment> enrollmentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment_list);

        db = new DatabaseHelper(this);
        lvEnrollments = findViewById(R.id.lvEnrollments);
        btnAddEnrollment = findViewById(R.id.btnAddEnrollment);

        loadEnrollments();

        btnAddEnrollment.setOnClickListener(v ->
                startActivity(new Intent(this, AddEnrollmentActivity.class))
        );

        lvEnrollments.setOnItemLongClickListener((parent, view, position, id) -> {
            Enrollment e = enrollmentList.get(position);
            int deleted = db.unenroll(e.getId()); // Use unenroll() method
            if (deleted > 0) {
                Toast.makeText(this, "Enrollment deleted", Toast.LENGTH_SHORT).show();
                loadEnrollments();
            } else {
                Toast.makeText(this, "Failed to delete enrollment", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEnrollments();
    }

    private void loadEnrollments() {
        enrollmentList = db.getAllEnrollments();
        ArrayList<String> display = new ArrayList<>();

        if (enrollmentList.isEmpty()) {
            display.add("No enrollments found");
        } else {
            for (Enrollment e : enrollmentList) {
                display.add("Student ID: " + e.getStudentId() +
                        " | Course: " + e.getCourseName() +
                        " (" + e.getCourseCode() + ")");
            }
        }

        lvEnrollments.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, display));
    }
}