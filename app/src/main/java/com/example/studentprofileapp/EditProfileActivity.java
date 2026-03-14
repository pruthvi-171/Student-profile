package com.example.studentprofileapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class EditProfileActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etCourse, etPhone;
    private MaterialButton btnUpdate;
    private MaterialToolbar toolbar;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etCourse = findViewById(R.id.etCourse);
        etPhone = findViewById(R.id.etPhone);
        btnUpdate = findViewById(R.id.btnUpdate);
        toolbar = findViewById(R.id.toolbar);

        preferences = getSharedPreferences("StudentProfile", MODE_PRIVATE);

        // Setup Toolbar
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Load existing data
        loadExistingData();

        btnUpdate.setOnClickListener(v -> updateProfile());
    }

    private void loadExistingData() {
        etName.setText(preferences.getString("name", ""));
        etEmail.setText(preferences.getString("email", ""));
        etCourse.setText(preferences.getString("course", ""));
        etPhone.setText(preferences.getString("phone", ""));
    }

    private void updateProfile() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String course = etCourse.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("course", course);
        editor.putString("phone", phone);
        editor.apply();

        Toast.makeText(this, getString(R.string.profile_updated), Toast.LENGTH_SHORT).show();
        finish();
    }
}