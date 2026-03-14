package com.example.studentprofileapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvCourse, tvPhone;
    private FloatingActionButton fabEdit;
    private MaterialToolbar toolbar;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        tvName = findViewById(R.id.tvDisplayName);
        tvEmail = findViewById(R.id.tvDisplayEmail);
        tvCourse = findViewById(R.id.tvDisplayCourse);
        tvPhone = findViewById(R.id.tvDisplayPhone);
        fabEdit = findViewById(R.id.fabEdit);
        toolbar = findViewById(R.id.toolbar);

        // Setup Toolbar
        setSupportActionBar(toolbar);

        preferences = getSharedPreferences("StudentProfile", MODE_PRIVATE);

        fabEdit.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfileData();
    }

    private void loadProfileData() {
        String name = preferences.getString("name", getString(R.string.not_set));
        String email = preferences.getString("email", getString(R.string.not_set));
        String course = preferences.getString("course", getString(R.string.not_set));
        String phone = preferences.getString("phone", getString(R.string.not_set));

        tvName.setText(name);
        tvEmail.setText(email);
        tvCourse.setText(course);
        tvPhone.setText(phone);
    }
}