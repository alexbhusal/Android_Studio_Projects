package com.example.crud;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ListAdapter extends ArrayAdapter<String> {

    Activity context;
    ArrayList<Integer> id;
    ArrayList<String> name;
    ArrayList<String> address;
    DbHelper dbHelper;

    public ListAdapter(Activity context, ArrayList<Integer> id, ArrayList<String> name, ArrayList<String> address) {
        super(context, R.layout.list_item);
        this.context = context;
        this.id = id;
        this.name = name;
        this.address = address;
        this.dbHelper = new DbHelper(context); // Create the DbHelper instance
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        View rowView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);

        TextView nameInput = rowView.findViewById(R.id.item_name);
        TextView addressInput = rowView.findViewById(R.id.item_address);
        Button deleteBtn = rowView.findViewById(R.id.delete_btn);
        Button updateBtn = rowView.findViewById(R.id.update_btn);

        nameInput.setText(name.get(position));
        addressInput.setText(address.get(position));

        // Delete Button functionality
        deleteBtn.setOnClickListener(v -> {
            dbHelper.deleteData(id.get(position));
            context.recreate();  // Refresh activity to update the ListView
        });

        // Update Button functionality
        updateBtn.setOnClickListener(v -> showUpdateDialog(position));

        return rowView;
    }

    private void showUpdateDialog(int position) {
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_update, null);

        EditText nameEditText = dialogView.findViewById(R.id.update_name);
        EditText addressEditText = dialogView.findViewById(R.id.update_address);

        nameEditText.setText(name.get(position));
        addressEditText.setText(address.get(position));

        new AlertDialog.Builder(context)
                .setTitle("Update Data")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String newName = nameEditText.getText().toString();
                    String newAddress = addressEditText.getText().toString();
                    dbHelper.updateData(String.valueOf(id.get(position)), newName, newAddress);  // Update database
                    context.recreate();  // Refresh activity to update the ListView
                })
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }
}
