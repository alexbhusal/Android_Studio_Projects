package com.example.my_map;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class Personal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.personal);

        EditText etName = findViewById(R.id.etName),
                etAddress = findViewById(R.id.etAddress),
                etFaculty = findViewById(R.id.etFaculty),
                etCountry = findViewById(R.id.etCountry);
        RadioGroup rgGender = findViewById(R.id.rgGender);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString(),
                    address = etAddress.getText().toString(),
                    faculty = etFaculty.getText().toString(),
                    country = etCountry.getText().toString();
            String gender = ((RadioButton) findViewById(rgGender.getCheckedRadioButtonId())).getText().toString();

            Intent intent = new Intent(Personal.this, Displays.class);
            intent.putExtra("NAME", name);
            intent.putExtra("ADDRESS", address);
            intent.putExtra("GENDER", gender);
            intent.putExtra("FACULTY", faculty);
            intent.putExtra("COUNTRY", country);
            startActivity(intent);
        });
    }
}
