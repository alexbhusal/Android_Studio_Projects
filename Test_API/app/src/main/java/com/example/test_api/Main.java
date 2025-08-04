package com.example.test_api;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Main extends AppCompatActivity {
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_layout);
        recyclerView = findViewById(R.id.rView);

        volleyRequest();
    }

    public void volleyRequest() {
        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "https://jsonplaceholder.typicode.com/users";

        StringRequest sReq = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("Response: ", response);
                        decodeJSON(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(Main.this, error.toString(), Toast.LENGTH_LONG).show();
                    }
                });

        queue.add(sReq);
    }

    void decodeJSON(String response) {
        try {
            ArrayList<DataModel> list = new ArrayList<>();
            JSONArray array = new JSONArray(response);

            for (int i = 0; i < array.length(); i++) {
                JSONObject user = array.getJSONObject(i);
                String name = user.getString("name");
                String userName = user.getString("username");
                String email = user.getString("email");
                list.add(new DataModel(name, userName, email));
            }

            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            RecycleAdapter adapter = new RecycleAdapter(this, list);
            recyclerView.setAdapter(adapter);

        } catch (Exception e) {
            Log.d("Error", e.toString());
        }
    }
}
