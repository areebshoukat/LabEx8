package com.example.labex8;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInput;
    private TextView textViewDisplay;
    private Button buttonClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables to views in XML
        editTextInput = findViewById(R.id.editTextInput);
        textViewDisplay = findViewById(R.id.textViewDisplay);
        buttonClear = findViewById(R.id.buttonClear);

        // 1) As user types in the input, display it in the TextView below
        editTextInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Display the text that is being typed
                textViewDisplay.setText(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Not needed
            }
        });

        // 2) Clear button: clears the EditText and the TextView
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextInput.setText("");
                textViewDisplay.setText("");
            }
        });

        // 3) Clear the input when we click into it (onFocus)
        editTextInput.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    editTextInput.setText("");
                }
            }
        });
    }
}
