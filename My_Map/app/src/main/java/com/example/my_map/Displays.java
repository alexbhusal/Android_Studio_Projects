package com.example.my_map;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Displays extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.personal_display);

        TextView tvDisplay = findViewById(R.id.tvDisplay);
        Intent intent = getIntent();

        String displayText = String.format("Name: %s\nAddress: %s\nGender: %s\nFaculty: %s\nCountry: %s",
                intent.getStringExtra("NAME"),
                intent.getStringExtra("ADDRESS"),
                intent.getStringExtra("GENDER"),
                intent.getStringExtra("FACULTY"),
                intent.getStringExtra("COUNTRY"));

        tvDisplay.setText(displayText);
    }
}
