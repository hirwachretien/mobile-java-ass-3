package com.example.mobileapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.model.SQLiteHelper;
import com.example.mobileapp.model.SQLiteHelper.Faculty;

import java.util.List;

public class AddStudentActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPhone;
    private RadioGroup rgGender;
    private Spinner spFaculty;
    private Button btnSaveStudent;
    private SQLiteHelper db;
    private int preselectedFacultyId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        rgGender = findViewById(R.id.rgGender);
        spFaculty = findViewById(R.id.spFaculty);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);

        db = new SQLiteHelper(this);

        preselectedFacultyId = getIntent().getIntExtra("facultyId", -1);

        loadFaculties();

        btnSaveStudent.setOnClickListener(v -> {
            String fullName = etFullName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String gender = (rgGender.getCheckedRadioButtonId() == R.id.rbMale) ? "Male" : "Female";

            Faculty selectedFaculty = (Faculty) spFaculty.getSelectedItem();

            if (TextUtils.isEmpty(fullName)) {
                Toast.makeText(this, "Full name required", Toast.LENGTH_SHORT).show();
                return;
            }

            long id = db.addStudent(fullName, email, phone, gender, selectedFaculty.id);
            if (id > 0) {
                Toast.makeText(this, "Student added", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to add student", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadFaculties() {
        List<Faculty> faculties = db.getAllFaculties();
        ArrayAdapter<Faculty> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, faculties);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFaculty.setAdapter(adapter);

        // preselect faculty if coming from FacultyDetailsActivity
        if (preselectedFacultyId != -1) {
            for (int i = 0; i < faculties.size(); i++) {
                if (faculties.get(i).id == preselectedFacultyId) {
                    spFaculty.setSelection(i);
                    break;
                }
            }
        }
    }
}
