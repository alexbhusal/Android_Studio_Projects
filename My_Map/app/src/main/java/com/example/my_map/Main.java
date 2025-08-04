package com.example.my_map;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

public class Main extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        Button openCalculatorButton = findViewById(R.id.openCalculatorButton);

        openCalculatorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openCalculatorDialog();
            }
        });
    }

    private void openCalculatorDialog() {
        // Create dialog layout
        final View calculatorView = getLayoutInflater().inflate(R.layout.calculater, null);

        final EditText number1EditText = calculatorView.findViewById(R.id.number1EditText);
        final EditText number2EditText = calculatorView.findViewById(R.id.number2EditText);
        final Button addButton = calculatorView.findViewById(R.id.addButton);
        final Button subtractButton = calculatorView.findViewById(R.id.subtractButton);
        final Button multiplyButton = calculatorView.findViewById(R.id.multiplyButton);
        final Button divideButton = calculatorView.findViewById(R.id.divideButton);

        // Create the dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Simple Calculator")
                .setView(calculatorView)
                .setCancelable(true);

        // Show the dialog
        AlertDialog dialog = builder.create();
        dialog.show();

        // Set button click listeners for calculations
        addButton.setOnClickListener(v -> performCalculation(number1EditText, number2EditText, "+"));
        subtractButton.setOnClickListener(v -> performCalculation(number1EditText, number2EditText, "-"));
        multiplyButton.setOnClickListener(v -> performCalculation(number1EditText, number2EditText, "*"));
        divideButton.setOnClickListener(v -> performCalculation(number1EditText, number2EditText, "/"));
    }

    private void performCalculation(EditText num1EditText, EditText num2EditText, String operator) {
        try {
            double num1 = Double.parseDouble(num1EditText.getText().toString());
            double num2 = Double.parseDouble(num2EditText.getText().toString());

            double result = 0;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            // Show result
            Toast.makeText(this, "Result: " + result, Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}
