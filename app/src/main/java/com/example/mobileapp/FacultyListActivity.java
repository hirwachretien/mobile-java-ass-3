package com.example.mobileapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileapp.model.SQLiteHelper;
import com.example.mobileapp.model.SQLiteHelper.Faculty;

import java.util.ArrayList;
import java.util.List;

public class FacultyListActivity extends AppCompatActivity {

    private ListView lvFaculties;
    private Button btnAddFaculty;
    private SQLiteHelper db;
    private List<Faculty> faculties;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_list);

        lvFaculties = findViewById(R.id.lvFaculties);
        btnAddFaculty = findViewById(R.id.btnAddFaculty);
        db = new SQLiteHelper(this);

        loadFaculties();

        btnAddFaculty.setOnClickListener(v -> {
            startActivity(new Intent(FacultyListActivity.this, AddFacultyActivity.class));
        });

        lvFaculties.setOnItemClickListener((parent, view, position, id) -> {
            Faculty f = faculties.get(position);
            // Open page to view faculty details or student list under faculty
            Intent intent = new Intent(FacultyListActivity.this, FacultyDetailsActivity.class);
            intent.putExtra("facultyId", f.id);
            intent.putExtra("facultyName", f.name);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFaculties();
    }

    private void loadFaculties() {
        faculties = db.getAllFaculties();
        ArrayList<String> display = new ArrayList<>();
        for (Faculty f : faculties) {
            display.add(f.name + " — Dean: " + (f.dean != null ? f.dean : "--"));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, display);
        lvFaculties.setAdapter(adapter);
    }
}
