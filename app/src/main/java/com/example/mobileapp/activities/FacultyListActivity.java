package com.example.mobileapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Typeface;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;
import com.example.mobileapp.dao.DatabaseHelper;
import com.example.mobileapp.model.Faculty;

import java.util.List;

public class FacultyListActivity extends AppCompatActivity {

    private TableLayout tableFaculties;
    private Button btnAddFaculty;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_list);

        tableFaculties = findViewById(R.id.tableFaculties);
        btnAddFaculty = findViewById(R.id.btnAddFaculty);
        db = new DatabaseHelper(this);

        loadFacultyTable();

        btnAddFaculty.setOnClickListener(v -> {
            Intent intent = new Intent(FacultyListActivity.this, AddFacultyActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFacultyTable();
    }

    private void loadFacultyTable() {
        tableFaculties.removeAllViews();

        List<Faculty> faculties = db.getAllFaculties();
        if (faculties.isEmpty()) {
            Toast.makeText(this, "No faculties found. Add a faculty first!", Toast.LENGTH_LONG).show();
            return;
        }

        // Create header row
        TableRow headerRow = new TableRow(this);
        String[] headers = {"ID", "Faculty Name", "Dean", "Edit", "Delete"};
        for (String header : headers) {
            TextView tv = new TextView(this);
            tv.setText(header);
            tv.setTypeface(null, Typeface.BOLD);
            tv.setPadding(16, 16, 16, 16);
            tv.setGravity(Gravity.CENTER);
            headerRow.addView(tv);
        }
        tableFaculties.addView(headerRow);

        // Populate rows
        for (Faculty f : faculties) {
            TableRow row = new TableRow(this);

            TextView tvId = new TextView(this);
            tvId.setText(String.valueOf(f.getId()));
            tvId.setPadding(16, 16, 16, 16);
            tvId.setGravity(Gravity.CENTER);
            row.addView(tvId);

            TextView tvName = new TextView(this);
            tvName.setText(f.getName());
            tvName.setPadding(16, 16, 16, 16);
            tvName.setGravity(Gravity.CENTER);
            row.addView(tvName);

            TextView tvDean = new TextView(this);
            tvDean.setText(f.getDean());
            tvDean.setPadding(16, 16, 16, 16);
            tvDean.setGravity(Gravity.CENTER);
            row.addView(tvDean);

            // EDIT button
            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setOnClickListener(v -> {
                Intent intent = new Intent(FacultyListActivity.this, EditFacultyActivity.class);
                intent.putExtra("facultyId", f.getId());
                intent.putExtra("facultyName", f.getName());
                intent.putExtra("deanName", f.getDean());
                startActivity(intent);
            });
            row.addView(btnEdit);

            // DELETE button
            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setOnClickListener(v -> {
                db.deleteFaculty(f.getId());
                Toast.makeText(FacultyListActivity.this, "Faculty deleted", Toast.LENGTH_SHORT).show();
                loadFacultyTable(); // refresh table
            });
            row.addView(btnDelete);

            tableFaculties.addView(row);
        }
    }
}
