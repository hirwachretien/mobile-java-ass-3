package com.example.mobileapp.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;

public class EditFacultyActivity extends AppCompatActivity {

    private EditText etFacultyName, etDeanName;
    private Button btnSave, btnDelete, btnCancel;
    private DatabaseHelper db;
    private int facultyId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_faculty);

        db = new DatabaseHelper(this);

        etFacultyName = findViewById(R.id.etFacultyName);
        etDeanName = findViewById(R.id.etDeanName);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnCancel = findViewById(R.id.btnCancel);

        // Get data from intent
        facultyId = getIntent().getIntExtra("facultyId", -1);
        String facultyName = getIntent().getStringExtra("facultyName");
        String deanName = getIntent().getStringExtra("deanName");

        // Populate fields
        etFacultyName.setText(facultyName);
        etDeanName.setText(deanName);

        btnSave.setOnClickListener(v -> updateFaculty());
        btnDelete.setOnClickListener(v -> deleteFaculty());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void updateFaculty() {
        String name = etFacultyName.getText().toString().trim();
        String dean = etDeanName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Faculty name cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        long result = db.updateFaculty(facultyId, name, dean);
        if (result > 0) {
            Toast.makeText(this, "Faculty updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to update faculty", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteFaculty() {
        long result = db.deleteFaculty(facultyId);
        if (result > 0) {
            Toast.makeText(this, "Faculty deleted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to delete faculty", Toast.LENGTH_SHORT).show();
        }
    }
}