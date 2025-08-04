package com.example.my_map;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class SimpleInterestFragment extends Fragment {

    private EditText principalEditText, rateEditText, timeEditText;
    private TextView resultTextView;
    private Button calculateButton;

    public SimpleInterestFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the fragment layout
        View view = inflater.inflate(R.layout.fragment_ex, container, false);

        // Initialize the views
        principalEditText = view.findViewById(R.id.principalEditText);
        rateEditText = view.findViewById(R.id.rateEditText);
        timeEditText = view.findViewById(R.id.timeEditText);
        resultTextView = view.findViewById(R.id.resultTextView);
        calculateButton = view.findViewById(R.id.calculateButton);

        // Set up the button click listener
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSimpleInterest();
            }
        });

        return view;
    }

    // Method to calculate Simple Interest
    private void calculateSimpleInterest() {
        String principalStr = principalEditText.getText().toString();
        String rateStr = rateEditText.getText().toString();
        String timeStr = timeEditText.getText().toString();

        if (principalStr.isEmpty() || rateStr.isEmpty() || timeStr.isEmpty()) {
            resultTextView.setText("Please fill all fields!");
            return;
        }

        // Convert input values to float
        float principal = Float.parseFloat(principalStr);
        float rate = Float.parseFloat(rateStr);
        float time = Float.parseFloat(timeStr);

        // Calculate Simple Interest
        float simpleInterest = (principal * rate * time) / 100;

        // Display the result
        resultTextView.setText("Simple Interest: " + simpleInterest);
    }
}
