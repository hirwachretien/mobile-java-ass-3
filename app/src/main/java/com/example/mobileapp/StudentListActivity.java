package com.example.mobileapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileapp.model.Students;
import com.example.mobileapp.model.StudentDatabase;
import java.util.ArrayList;

public class StudentListActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<Students> studentsList;
    private ArrayList<String> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        listView = findViewById(R.id.listView);
        studentsList = StudentDatabase.getAllStudents();

        displayList = new ArrayList<>();
        for (Students s : studentsList) {
            displayList.add(s.getUsername() + " - " + s.getFullName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Students selected = studentsList.get(position);
                Intent intent = new Intent(StudentListActivity.this, UserDetailsActivity.class);
                intent.putExtra("username", selected.getUsername());
                intent.putExtra("fullName", selected.getFullName());
                intent.putExtra("email", selected.getEmail());
                intent.putExtra("phone", selected.getPhone());
                intent.putExtra("gender", selected.getGender());
                startActivity(intent);
            }
        });
    }
}
