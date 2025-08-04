package com.example.my_map;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class FragMain extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.frag_lay);

        // Add SimpleInterestFragment
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new SimpleInterestFragment())
                    .commit();
        }
    }
}
