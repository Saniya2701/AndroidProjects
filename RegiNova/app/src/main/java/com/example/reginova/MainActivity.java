package com.example.reginova;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etDate, etTime;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        // 📅 Date Picker
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            new DatePickerDialog(this, (view, y, m, d) ->
                    etDate.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // ⏰ Time Picker
        etTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            new TimePickerDialog(this, (view, h, m) ->
                    etTime.setText(h + ":" + String.format("%02d", m)),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            ).show();
        });

        // ✅ Submit Button with Validation
        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();

            // Validation
            if (name.isEmpty()) {
                etName.setError("Enter Name");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter valid Email");
                return;
            }

            if (date.isEmpty()) {
                Toast.makeText(this, "Select Date", Toast.LENGTH_SHORT).show();
                return;
            }

            if (time.isEmpty()) {
                Toast.makeText(this, "Select Time", Toast.LENGTH_SHORT).show();
                return;
            }

            // Display Result
            String result = "🎉 Registration Successful!\n\n"
                    + "Name: " + name + "\n"
                    + "Email: " + email + "\n"
                    + "Date: " + date + "\n"
                    + "Time: " + time;

            tvResult.setText(result);

            Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
        });
    }
}