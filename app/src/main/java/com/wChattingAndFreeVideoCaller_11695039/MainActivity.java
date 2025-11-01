package com.wChattingAndFreeVideoCaller_11695039;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerDifficulty;
    private Button btnGenerateRiddle, btnRevealRiddle, btnCopyRiddle, btnShareRiddle, btnResetRiddle;
    private CardView resultCard;
    private TextView textRiddle, textRiddleAnswer;

    private static final String[] DIFFICULTIES = {"Easy", "Hard"};

    private static final List<Riddle> EASY_RIDDLES = Arrays.asList(
            new Riddle("What has keys but can't open locks?", "A piano."),
            new Riddle("What has hands but can’t clap?", "A clock."),
            new Riddle("I’m tall when I’m young, and short when I’m old. What am I?", "A candle."),
            new Riddle("What has a face and two hands but no arms or legs?", "A clock."),
            new Riddle("What gets wetter as it dries?", "A towel.")
    );

    private static final List<Riddle> HARD_RIDDLES = Arrays.asList(
            new Riddle("I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?", "An echo."),
            new Riddle("The more you take, the more you leave behind. What are they?", "Footsteps."),
            new Riddle("You see me once in June, twice in November, and not at all in May. What am I?", "The letter 'e'."),
            new Riddle("I have cities but no houses, forests but no trees, and water but no fish. What am I?", "A map."),
            new Riddle("What disappears as soon as you say its name?", "Silence.")
    );

    private Riddle currentRiddle = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerDifficulty = findViewById(R.id.spinnerDifficulty);
        btnGenerateRiddle = findViewById(R.id.btnGenerateRiddle);
        btnRevealRiddle = findViewById(R.id.btnRevealRiddle);
        btnCopyRiddle = findViewById(R.id.btnCopyRiddle);
        btnShareRiddle = findViewById(R.id.btnShareRiddle);
        btnResetRiddle = findViewById(R.id.btnResetRiddle);
        resultCard = findViewById(R.id.resultCardThinkTwist);
        textRiddle = findViewById(R.id.textRiddle);
        textRiddleAnswer = findViewById(R.id.textRiddleAnswer);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, DIFFICULTIES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDifficulty.setAdapter(adapter);

        btnGenerateRiddle.setOnClickListener(v -> {
            String difficulty = spinnerDifficulty.getSelectedItem().toString();
            List<Riddle> riddleList = "Easy".equalsIgnoreCase(difficulty) ? EASY_RIDDLES : HARD_RIDDLES;
            currentRiddle = riddleList.get(new Random().nextInt(riddleList.size()));
            textRiddle.setText("Riddle: " + currentRiddle.question);
            textRiddleAnswer.setText("Answer: " + currentRiddle.answer);
            textRiddleAnswer.setVisibility(View.GONE);
            btnRevealRiddle.setVisibility(View.VISIBLE);
            resultCard.setVisibility(View.VISIBLE);
            btnCopyRiddle.setVisibility(View.GONE);
            btnShareRiddle.setVisibility(View.GONE);
        });

        btnRevealRiddle.setOnClickListener(v -> {
            if (currentRiddle != null) {
                textRiddleAnswer.setVisibility(View.VISIBLE);
                btnRevealRiddle.setVisibility(View.GONE);
                btnCopyRiddle.setVisibility(View.VISIBLE);
                btnShareRiddle.setVisibility(View.VISIBLE);
            }
        });

        btnResetRiddle.setOnClickListener(v -> {
            resultCard.setVisibility(View.GONE);
            btnCopyRiddle.setVisibility(View.GONE);
            btnShareRiddle.setVisibility(View.GONE);
            textRiddle.setText("Riddle: --");
            textRiddleAnswer.setText("Answer: --");
            textRiddleAnswer.setVisibility(View.GONE);
            btnRevealRiddle.setVisibility(View.GONE);
        });

        btnCopyRiddle.setOnClickListener(v -> {
            String payload = textRiddle.getText().toString() + "\n" + textRiddleAnswer.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                ClipData clip = ClipData.newPlainText("Riddle", payload);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(MainActivity.this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShareRiddle.setOnClickListener(v -> {
            String payload = textRiddle.getText().toString() + "\n" + textRiddleAnswer.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, payload);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }

    private static class Riddle {
        String question, answer;
        Riddle(String q, String a) { question = q; answer = a; }
    }
}