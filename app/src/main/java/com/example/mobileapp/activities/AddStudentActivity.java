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

public class AddStudentActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etGender, etPhone;
    private Spinner spFaculty;
    private Button btnSave;
    private DatabaseHelper db;
    private List<Faculty> faculties;

    private int studentId = -1; // for editing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        db = new DatabaseHelper(this);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etGender = findViewById(R.id.etGender);
        etPhone = findViewById(R.id.etPhone);
        spFaculty = findViewById(R.id.spFaculty);
        btnSave = findViewById(R.id.btnSaveStudent);

        loadFaculties();

        // Check if editing
        studentId = getIntent().getIntExtra("studentId", -1);
        if (studentId != -1) {
            loadStudentData(studentId);
        }

        btnSave.setOnClickListener(v -> saveStudent());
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

    private void loadStudentData(int id) {
        // Use your DatabaseHelper method to get student by ID
        // For simplicity, we assume you have getStudentById()
        com.example.mobileapp.model.Student s = db.getAllStudents().stream()
                .filter(st -> st.getId() == id).findFirst().orElse(null);

        if (s != null) {
            etFullName.setText(s.getFullName());
            etEmail.setText(s.getEmail());
            etGender.setText(s.getGender());
            etPhone.setText(s.getPhone());

            // Set spinner selection
            for (int i = 0; i < faculties.size(); i++) {
                if (faculties.get(i).getId() == s.getFacultyId()) {
                    spFaculty.setSelection(i);
                    break;
                }
            }
        }
    }

    private void saveStudent() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String gender = etGender.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        int facultyId = faculties.get(spFaculty.getSelectedItemPosition()).getId();

        if (fullName.isEmpty() || email.isEmpty() || gender.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        long result;
        if (studentId == -1) {
            result = db.addStudent(fullName, gender, email, phone, facultyId);
        } else {
            result = db.updateStudent(studentId, fullName, gender, email, phone, facultyId);
        }

        if (result > 0) {
            Toast.makeText(this, "Student saved successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to save student", Toast.LENGTH_SHORT).show();
        }
    }
}
