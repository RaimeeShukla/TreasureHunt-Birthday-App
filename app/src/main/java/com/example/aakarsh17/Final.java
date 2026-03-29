package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Final extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_final);

        EditText inputCode = findViewById(R.id.enter6);
        Button checkButton = findViewById(R.id.checkhint6);
        Button askHintButton = findViewById(R.id.askhint6);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(Final.this, R.string.hintbtn6, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans6);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(Final.this, Happy.class);
                startActivity(intent);
            } else {
                Toast.makeText(Final.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}