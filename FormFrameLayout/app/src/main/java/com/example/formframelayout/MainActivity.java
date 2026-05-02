package com.example.formframelayout;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtMobile;
    RadioGroup radioGroupGender;
    Spinner spinnerCourse;
    Button btnRegister;

    String[] courses = {"Select Course", "CSE", "IT", "ENTC", "Mechanical"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking XML with Java
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtMobile = findViewById(R.id.edtMobile);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        spinnerCourse = findViewById(R.id.spinnerCourse);
        btnRegister = findViewById(R.id.btnRegister);

        // Spinner adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses
        );
        spinnerCourse.setAdapter(adapter);

        // Button click
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = edtName.getText().toString();
                String email = edtEmail.getText().toString();
                String mobile = edtMobile.getText().toString();

                if (name.isEmpty() || email.isEmpty() || mobile.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please fill all details",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            "Registration Successful",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
