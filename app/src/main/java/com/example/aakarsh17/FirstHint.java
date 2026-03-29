package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FirstHint extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_firsthint);

        EditText inputCode = findViewById(R.id.enter1);
        Button checkButton = findViewById(R.id.checkhint1);
        Button askHintButton = findViewById(R.id.askhint1);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(FirstHint.this, R.string.hintbtn1, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans1);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(FirstHint.this, SecondHint.class);
                startActivity(intent);
            } else {
                Toast.makeText(FirstHint.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}