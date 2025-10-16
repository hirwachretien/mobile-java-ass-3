package com.example.mobileapp.activities;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Student;

import java.util.List;

public class StudentListActivity extends AppCompatActivity {

    private TableLayout tableStudents;
    private Button btnAddStudent;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list); // XML should match this TableLayout layout

        tableStudents = findViewById(R.id.tableStudents);
        btnAddStudent = findViewById(R.id.btnAddStudent);
        db = new DatabaseHelper(this);

        loadStudentTable();

        btnAddStudent.setOnClickListener(v ->
                startActivity(new Intent(this, com.example.mobileapp.activities.AddStudentActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudentTable();
    }

    private void loadStudentTable() {
        tableStudents.removeAllViews();

        List<Student> students = db.getAllStudentsWithFaculty();
        if (students.isEmpty()) {
            Toast.makeText(this, "No students found. Add a student first!", Toast.LENGTH_LONG).show();
            return;
        }

        // Header row
        TableRow header = new TableRow(this);
        String[] headers = {"ID", "Full Name", "Email", "Phone", "Faculty", "Edit", "Delete"};
        for (String h : headers) {
            TextView tv = new TextView(this);
            tv.setText(h);
            tv.setTypeface(null, Typeface.BOLD);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(16);
            tv.setPadding(12, 12, 12, 12);
            header.addView(tv);
        }
        tableStudents.addView(header);

        for (Student s : students) {
            TableRow row = new TableRow(this);

            TextView tvId = new TextView(this);
            tvId.setText(String.valueOf(s.getId()));
            tvId.setGravity(Gravity.CENTER);
            tvId.setTextSize(14);
            tvId.setPadding(8, 8, 8, 8);
            row.addView(tvId);

            TextView tvName = new TextView(this);
            tvName.setText(s.getFullName());
            tvName.setGravity(Gravity.CENTER);
            tvName.setTextSize(14);
            tvName.setPadding(8, 8, 8, 8);
            row.addView(tvName);

            TextView tvEmail = new TextView(this);
            tvEmail.setText(s.getEmail());
            tvEmail.setGravity(Gravity.CENTER);
            tvEmail.setTextSize(14);
            tvEmail.setPadding(8, 8, 8, 8);
            row.addView(tvEmail);

            TextView tvPhone = new TextView(this);
            tvPhone.setText(s.getPhone());
            tvPhone.setGravity(Gravity.CENTER);
            tvPhone.setTextSize(14);
            tvPhone.setPadding(8, 8, 8, 8);
            row.addView(tvPhone);

            TextView tvFac = new TextView(this);
            tvFac.setText(s.getFacultyName() != null ? s.getFacultyName() : "-");
            tvFac.setGravity(Gravity.CENTER);
            tvFac.setTextSize(14);
            tvFac.setPadding(8, 8, 8, 8);
            row.addView(tvFac);

            // Edit button
            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setTextSize(12);
            btnEdit.setPadding(6, 6, 6, 6);
            btnEdit.setOnClickListener(v -> {
                Intent i = new Intent(StudentListActivity.this, com.example.mobileapp.activities.AddStudentActivity.class);
                i.putExtra("studentId", s.getId());
                i.putExtra("fullName", s.getFullName());
                i.putExtra("email", s.getEmail());
                i.putExtra("phone", s.getPhone());
                i.putExtra("facultyName", s.getFacultyName());
                startActivity(i);
            });
            row.addView(btnEdit);

            // Delete button
            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setTextSize(12);
            btnDelete.setPadding(6, 6, 6, 6);
            btnDelete.setOnClickListener(v -> {
                db.deleteStudent(s.getId());
                Toast.makeText(this, "Student deleted", Toast.LENGTH_SHORT).show();
                loadStudentTable();
            });
            row.addView(btnDelete);

            tableStudents.addView(row);
        }
    }
}
