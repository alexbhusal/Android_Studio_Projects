package com.example.my_map;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class CMenu extends AppCompatActivity {

    LinearLayout linearLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.c_menu);

        // Initialize the LinearLayout
        linearLayout = findViewById(R.id.linearLayout);

        // Register the LinearLayout for the context menu
        registerForContextMenu(linearLayout);
    }

    // Create the context menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.cmenu, menu); // Inflate the menu resource
    }

    // Handle menu item clicks
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId(); // Get the selected menu item ID

        // Change the background color based on the selected menu item
        if (id == R.id.menu_red) {
            linearLayout.setBackgroundColor(Color.RED);
        } else if (id == R.id.menu_yellow) {
            linearLayout.setBackgroundColor(Color.YELLOW);
        } else if (id == R.id.menu_green) {
            linearLayout.setBackgroundColor(Color.GREEN);
        } else if (id == R.id.menu_black) {
            linearLayout.setBackgroundColor(Color.BLACK);
        } else if (id == R.id.menu_blue) {
            linearLayout.setBackgroundColor(Color.BLUE);
        } else {
            return super.onContextItemSelected(item);
        }
        return true;
    }
}