package com.example.mobileapp.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp.R;

public class StudentDetailsActivity extends AppCompatActivity {

    private TextView tvWelcome, tvUserInfo, tvLoginTime, tvPhone, tvEmail, tvGender;
    private Button btnLogout, btnAUCA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        initializeViews();
        displayUserInfo();
        setupClickListeners();
    }

    private void initializeViews() {
        tvWelcome = findViewById(R.id.tv_welcome);
        tvUserInfo = findViewById(R.id.tv_user_info);
        tvLoginTime = findViewById(R.id.tv_login_time);
        tvPhone = findViewById(R.id.tv_phone);
        tvEmail = findViewById(R.id.tv_email);
        tvGender = findViewById(R.id.tv_gender);
        btnLogout = findViewById(R.id.btn_logout);
        btnAUCA = findViewById(R.id.btn_auca);
    }

    private void displayUserInfo() {
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        String fullName = intent.getStringExtra("fullName");
        String email = intent.getStringExtra("email");
        String phone = intent.getStringExtra("phone");
        String gender = intent.getStringExtra("gender");

        tvWelcome.setText("Welcome, " + (fullName != null ? fullName : username) + "!");
        tvUserInfo.setText("Username: " + username + "\nName: " + fullName);
        tvEmail.setText(email);
        tvPhone.setText(phone);
        tvGender.setText("Gender: " + gender);
        tvLoginTime.setText("Login Time: " + java.text.DateFormat.getDateTimeInstance().format(new java.util.Date()));
    }

    private void setupClickListeners() {
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentDetailsActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });

        btnAUCA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.auca.ac.rw/"));
                startActivity(browserIntent);
            }
        });

        tvPhone.setOnClickListener(v -> {
            String phone = tvPhone.getText().toString();
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
            startActivity(dialIntent);
        });

        tvEmail.setOnClickListener(v -> {
            String email = tvEmail.getText().toString();
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            startActivity(emailIntent);
        });
    }
}
