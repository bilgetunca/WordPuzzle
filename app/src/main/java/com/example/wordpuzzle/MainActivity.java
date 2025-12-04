package com.example.wordpuzzle;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView textViewScrambledWord;
    private EditText editTextGuess;
    private Button buttonSubmit;
    private TextView textViewTimer;
    private String currentWord;
    private CountDownTimer countDownTimer;

    private static final String[] WORDS = {
            "brown", "court", "final", "nurse", "smile", "relax"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewScrambledWord = findViewById(R.id.textViewScrambledWord);
        editTextGuess = findViewById(R.id.editTextGuess);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        textViewTimer = findViewById(R.id.textViewTimer);

        loadNewWord();

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });
    }

    private void loadNewWord() {
        Random random = new Random();
        currentWord = WORDS[random.nextInt(WORDS.length)];
        textViewScrambledWord.setText(scrambleWord(currentWord));

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(30000, 1000) {
            public void onTick(long millisUntilFinished) {
                textViewTimer.setText("Time remaining: " + millisUntilFinished / 1000);
            }

            public void onFinish() {
                Toast.makeText(MainActivity.this, "Time's up! The word was: " + currentWord, Toast.LENGTH_LONG).show();
                loadNewWord();
            }
        }.start();
    }

    private String scrambleWord(String word) {
        List<String> letters = Arrays.asList(word.split(""));
        Collections.shuffle(letters);
        StringBuilder scrambled = new StringBuilder();
        for (String letter : letters) {
            scrambled.append(letter);
        }
        return scrambled.toString();
    }

    private void checkGuess() {
        String guess = editTextGuess.getText().toString();
        if (guess.equalsIgnoreCase(currentWord)) {
            Toast.makeText(this, "Correct! The word was: " + currentWord, Toast.LENGTH_SHORT).show();
            loadNewWord();
        } else {
            Toast.makeText(this, "Incorrect. Try again!", Toast.LENGTH_SHORT).show();
        }
    }
}
