package com.example.mobileapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.model.SQLiteHelper;

public class AddFacultyActivity extends AppCompatActivity {

    private EditText etFacultyName, etDeanName;
    private Button btnSave;
    private SQLiteHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_faculty);

        etFacultyName = findViewById(R.id.etFacultyName);
        etDeanName = findViewById(R.id.etDeanName);
        btnSave = findViewById(R.id.btnSaveFaculty);
        db = new SQLiteHelper(this);

        btnSave.setOnClickListener(v -> {
            String name = etFacultyName.getText().toString().trim();
            String dean = etDeanName.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "Please enter faculty name", Toast.LENGTH_SHORT).show();
                return;
            }

            long id = db.addFaculty(name, dean.isEmpty() ? null : dean);
            if (id > 0) {
                Toast.makeText(this, "Faculty added", Toast.LENGTH_SHORT).show();
                finish(); // return to list (onResume will refresh)
            } else {
                Toast.makeText(this, "Failed to add faculty", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
