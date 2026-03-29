package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FourthHint extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourthhint);

        EditText inputCode = findViewById(R.id.enter4);
        Button checkButton = findViewById(R.id.checkhint4);
        Button askHintButton = findViewById(R.id.askhint4);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(FourthHint.this, R.string.hintbtn4, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans4);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(FourthHint.this, FifthHint.class);
                startActivity(intent);
            } else {
                Toast.makeText(FourthHint.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}