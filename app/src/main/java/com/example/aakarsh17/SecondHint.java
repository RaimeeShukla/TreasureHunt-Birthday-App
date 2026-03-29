package com.example.aakarsh17;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondHint extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondhint);

        EditText inputCode = findViewById(R.id.enter2);
        Button checkButton = findViewById(R.id.checkhint2);
        Button askHintButton = findViewById(R.id.askhint2);

        askHintButton.setOnClickListener(v -> {
            Toast.makeText(SecondHint.this, R.string.hintbtn2, Toast.LENGTH_LONG).show();
        });

        checkButton.setOnClickListener(v -> {
            String enteredText = inputCode.getText().toString().trim();
            String correctAns = getString(R.string.ans2);

            if (enteredText.equals(correctAns)) {
                Intent intent = new Intent(SecondHint.this, ThirdHint.class);
                startActivity(intent);
            } else {
                Toast.makeText(SecondHint.this, R.string.cheat, Toast.LENGTH_SHORT).show();
            }
        });
    }
}