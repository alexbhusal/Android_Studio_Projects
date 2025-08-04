////package com.example.my_map;
////
////import android.os.Bundle;
////
////import androidx.annotation.NonNull;
////import androidx.annotation.Nullable;
////import androidx.appcompat.app.AppCompatActivity;
////
////import com.google.android.gms.maps.CameraUpdateFactory;
////import com.google.android.gms.maps.GoogleMap;
////import com.google.android.gms.maps.OnMapReadyCallback;
////import com.google.android.gms.maps.SupportMapFragment;
////import com.google.android.gms.maps.model.LatLng;
////import com.google.android.gms.maps.model.MarkerOptions;
////
////
////public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {
////    GoogleMap gMap;
////
////    @Override
////    protected void onCreate(@Nullable Bundle savedInstanceState) {
////        super.onCreate(savedInstanceState);
////        setContentView(R.layout.map_frag);
////        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
////                .findFragmentById(R.id.map);
////        mapFragment.getMapAsync(this);
////    }
////
////    @Override
////    public void onMapReady(@NonNull GoogleMap googleMap) {
////        gMap= googleMap;
////        LatLng location= new LatLng(27.6284835, 83.4705031);
////        gMap.addMarker(new MarkerOptions().position(location).title(" you are here "));
////        gMap.moveCamera(CameraUpdateFactory.newLatLng(location));
////        gMap.animateCamera(CameraUpdateFactory.zoomTo(20.0f));
////    }
////}
////
//
//
//package com.example.my_map;
//
//import androidx.appcompat.app.AppCompatActivity;
//import android.os.AsyncTask;
//import android.os.Bundle;
//
//import android.widget.Button;
//import android.widget.TextView;
//import org.json.JSONObject;
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//
//public class MainActivity extends AppCompatActivity {
//
//    private TextView jokeText;
//    private Button fetchJokeButton;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//
//        jokeText = findViewById(R.id.jokeText);
//        fetchJokeButton = findViewById(R.id.fetchJokeButton);
//
//        fetchJokeButton.setOnClickListener(v -> new FetchJokeTask().execute());
//    }
//
//    private class FetchJokeTask extends AsyncTask<Void, Void, String> {
//        @Override
//        protected String doInBackground(Void... voids) {
//            try {
//                URL url = new URL("https://api.chucknorris.io/jokes/random");
//                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//                StringBuilder response = new StringBuilder();
//                String line;
//                while ((line = reader.readLine()) != null) response.append(line);
//                reader.close();
//                return new JSONObject(response.toString()).getString("value");
//            } catch (Exception e) {
//                return "Failed to fetch joke!";
//            }
//        }
//
//        @Override
//        protected void onPostExecute(String result) {
//            jokeText.setText(result);
//        }
//    }
//}

package com.example.my_map;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etPhone;
    private ListView lvContacts;
    private DatabaseHelper dbHelper;
    private ArrayAdapter<String> adapter;
    private String[] contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activitymain);

        // Initialize views
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        lvContacts = findViewById(R.id.lvContacts);

        // Initialize database helper
        dbHelper = new DatabaseHelper(this);

        // Set up button click listener
        findViewById(R.id.btnAddContact).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString();
                String phone = etPhone.getText().toString();

                if (!name.isEmpty() && !phone.isEmpty()) {
                    long id = dbHelper.addContact(name, phone);
                    if (id != -1) {
                        Toast.makeText(MainActivity.this, "Contact added!", Toast.LENGTH_SHORT).show();
                        etName.setText("");
                        etPhone.setText("");
                        loadContacts();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Please enter both name and phone number.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Load initial contacts
        loadContacts();
    }

    private void loadContacts() {
        Cursor cursor = dbHelper.getAllContacts();
        if (cursor != null) {
            contactList = new String[cursor.getCount()];
            int index = 0;
            while (cursor.moveToNext()) {
                String name = cursor.getString(cursor.getColumnIndex("name"));
                String phone = cursor.getString(cursor.getColumnIndex("phone"));
                contactList[index] = name + " - " + phone;
                index++;
            }
            cursor.close();

            // Set up adapter
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactList);
            lvContacts.setAdapter(adapter);

            // Set item click listener to delete contact
            lvContacts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    String selectedContact = contactList[position];
                    String contactName = selectedContact.split(" - ")[0];

                    // Delete contact by name (for simplicity)
                    dbHelper.deleteContact(Integer.parseInt(contactName));
                    Toast.makeText(MainActivity.this, "Contact deleted!", Toast.LENGTH_SHORT).show();
                    loadContacts();
                }
            });
        }
    }
}
