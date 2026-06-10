package com.techiguru.dietplanner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        RadioGroup rgGender = findViewById(R.id.rg_gender);
        EditText etAge = findViewById(R.id.et_age);
        EditText etWeight = findViewById(R.id.et_weight);
        Button btnSave = findViewById(R.id.btn_save_profile);
        SwitchCompat switchTheme = findViewById(R.id.switch_theme);

        // Check current theme
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            switchTheme.setChecked(true);
        }

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        findViewById(R.id.btn_profile_back).setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {
            int selectedId = rgGender.getCheckedRadioButtonId();
            String age = etAge.getText().toString();
            String weight = etWeight.getText().toString();

            if (selectedId == -1 || age.isEmpty() || weight.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show();
            } else {
                String gender = (selectedId == R.id.rb_male) ? "Male" : "Female";
                Toast.makeText(this, "Profile Saved: " + gender, Toast.LENGTH_SHORT).show();
                
                // Go to MainActivity
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
