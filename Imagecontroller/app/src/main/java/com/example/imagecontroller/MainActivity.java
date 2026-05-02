package com.example.Imagecontroller;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButton;
    CheckBox checkBox;
    RadioGroup radioGroup;
    ToggleButton toggleButton;
    Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButton = findViewById(R.id.imageButton);
        checkBox = findViewById(R.id.checkBox);
        radioGroup = findViewById(R.id.radioGroup);
        toggleButton = findViewById(R.id.toggleButton);
        spinner = findViewById(R.id.spinner);

        // Spinner data
        String[] items = {"India", "USA", "UK", "Canada"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                items
        );
        spinner.setAdapter(adapter);

        // ImageButton click
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String checkStatus = checkBox.isChecked() ? "Checked" : "Not Checked";

                int selectedId = radioGroup.getCheckedRadioButtonId();
                String gender = "Not Selected";

                if (selectedId != -1) {
                    RadioButton rb = findViewById(selectedId);
                    gender = rb.getText().toString();
                }

                String toggleStatus = toggleButton.isChecked() ? "ON" : "OFF";
                String country = spinner.getSelectedItem().toString();

                String msg = "Checkbox: " + checkStatus +
                        "\nGender: " + gender +
                        "\nToggle: " + toggleStatus +
                        "\nCountry: " + country;

                Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show();
            }
        });
    }
}