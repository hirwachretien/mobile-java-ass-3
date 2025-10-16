package com.example.mobileapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Student;

public class SignUpActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPassword, etConfirmPassword, etPhone;
    private RadioGroup rgGender;
    private CheckBox cbTerms;
    private Button btnSignUp, btnBackToLogin;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        db = new DatabaseHelper(this);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etPassword = findViewById(R.id.et_password_signup);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        rgGender = findViewById(R.id.rg_gender);
        cbTerms = findViewById(R.id.cb_terms);
        btnSignUp = findViewById(R.id.btn_signup);
        btnBackToLogin = findViewById(R.id.btn_back_to_login);
    }

    private void setupClickListeners() {
        btnSignUp.setOnClickListener(v -> handleSignUp());
        btnBackToLogin.setOnClickListener(v -> finish());
    }

    private void handleSignUp() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbTerms.isChecked()) {
            Toast.makeText(this, "Please accept terms and conditions", Toast.LENGTH_SHORT).show();
            return;
        }

        String username = email.split("@")[0];
        String gender = (rgGender.getCheckedRadioButtonId() == R.id.rb_male) ? "Male" : "Female";

        // Correct constructor usage
        Student student = new Student(0, username, fullName, email, password, gender);

        // Save student to SQLite database
        long id = db.addStudent(fullName, gender, email, phone, null); // facultyId can be null
        if (id > 0) {
            Toast.makeText(this, "Sign up successful!", Toast.LENGTH_SHORT).show();
            student.setId((int) id); // Update student ID
            navigateToUserDetails(student);
        } else {
            Toast.makeText(this, "Failed to sign up. Try again.", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToUserDetails(Student student) {
        Intent intent = new Intent(SignUpActivity.this, StudentDetailsActivity.class);
        intent.putExtra("username", student.getUsername());
        intent.putExtra("fullName", student.getFullName());
        intent.putExtra("email", student.getEmail());
        intent.putExtra("phone", student.getPhone());
        intent.putExtra("gender", student.getGender());
        startActivity(intent);
    }
}
