package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FifthHint extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fifthhint);

        EditText inputCode = findViewById(R.id.enter5);
        Button checkButton = findViewById(R.id.checkhint5);
        Button askHintButton = findViewById(R.id.askhint5);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(FifthHint.this, R.string.hintbtn5, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans5);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(FifthHint.this, Final.class);
                startActivity(intent);
            } else {
                Toast.makeText(FifthHint.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}