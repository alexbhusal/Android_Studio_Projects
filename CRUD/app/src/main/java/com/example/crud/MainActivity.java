package com.example.crud;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_ay);  // Ensure this points to the correct layout file

        dbHelper = new DbHelper(getApplicationContext());

        EditText nameIn = findViewById(R.id.name);
        EditText addressIn = findViewById(R.id.address);
        Button submitBTN = findViewById(R.id.submitbtn);
        Button showDataBTN = findViewById(R.id.select_btn);  // Show Data button

        // Insert Data on Button Click
        submitBTN.setOnClickListener(v -> {
            String nameText = nameIn.getText().toString();
            String addText = addressIn.getText().toString();

            if (nameText.isEmpty() || addText.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter both name and address", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.insertData(nameText, addText);  // Insert data
            showInsertPopup();  // Show confirmation popup
            nameIn.setText("");  // Clear the fields
            addressIn.setText("");
        });

        // Show Data when Show Data button is clicked
        showDataBTN.setOnClickListener(v -> refreshList());

        // Load data initially
        refreshList();
    }

    // Method to refresh ListView with the latest data
    private void refreshList() {
        ArrayList<Integer> id = new ArrayList<>();
        ArrayList<String> name = new ArrayList<>();
        ArrayList<String> address = new ArrayList<>();

        // Ensure the cursor is getting data
        Cursor cr = dbHelper.selectData();
        if (cr != null && cr.moveToFirst()) {
            do {
                id.add(cr.getInt(0)); // Assuming ID is in the first column
                name.add(cr.getString(1)); // Name is in the second column
                address.add(cr.getString(2)); // Address is in the third column
            } while (cr.moveToNext());
            cr.close();  // Make sure to close the cursor
        } else {
            Log.e("MainActivity", "No data returned from database");
        }

        ListView listView = findViewById(R.id.data_list);
        ListAdapter adapter = new com.example.crud.ListAdapter(this, id, name, address);
        listView.setAdapter(adapter);
    }

    // Show a popup after data insertion
    private void showInsertPopup() {
        new AlertDialog.Builder(MainActivity.this)
                .setMessage("Data inserted successfully!")
                .setPositiveButton("OK", null)
                .create()
                .show();
    }
}
