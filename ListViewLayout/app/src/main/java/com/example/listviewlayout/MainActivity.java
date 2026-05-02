package com.example.listviewlayout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnSubmit;
    FormAdapter adapter;

    String[] fields = {
            "Name",
            "Email",
            "Mobile",
            "Password"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnSubmit = findViewById(R.id.btnSubmit);

        adapter = new FormAdapter(this, fields);
        listView.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            String[] data = adapter.getValues();

            String msg =
                    "Name: " + data[0] + "\n" +
                            "Email: " + data[1] + "\n" +
                            "Mobile: " + data[2] + "\n" +
                            "Password: " + data[3];

            Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show();
        });
    }
}
