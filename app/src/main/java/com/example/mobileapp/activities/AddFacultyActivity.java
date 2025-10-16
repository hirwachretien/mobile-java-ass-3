package com.example.mobileapp.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;

public class AddFacultyActivity extends AppCompatActivity {
    EditText etName, etDean; Button btnSave; DatabaseHelper db;
    @Override protected void onCreate(Bundle s){
        super.onCreate(s); setContentView(R.layout.activity_add_faculty);
        etName = findViewById(R.id.etFacultyName); etDean = findViewById(R.id.etDeanName); btnSave = findViewById(R.id.btnSaveFaculty);
        db = new DatabaseHelper(this);
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String dean = etDean.getText().toString().trim();
            if (TextUtils.isEmpty(name)) { Toast.makeText(this,"Enter faculty name",Toast.LENGTH_SHORT).show(); return; }
            long id = db.addFaculty(name,dean.isEmpty()? null:dean);
            if (id>0) { Toast.makeText(this,"Saved",Toast.LENGTH_SHORT).show(); finish(); } else Toast.makeText(this,"Failed",Toast.LENGTH_SHORT).show();
        });
    }
}
