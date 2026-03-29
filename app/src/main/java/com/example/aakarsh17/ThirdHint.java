package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdHint extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thirdhint);

        EditText inputCode = findViewById(R.id.enter3);
        Button checkButton = findViewById(R.id.checkhint3);
        Button askHintButton = findViewById(R.id.askhint3);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(ThirdHint.this, R.string.hintbtn3, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans3);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(ThirdHint.this, FourthHint.class);
                startActivity(intent);
            } else {
                Toast.makeText(ThirdHint.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}