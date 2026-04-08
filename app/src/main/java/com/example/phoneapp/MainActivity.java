package com.example.phoneapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvCurrentRandom;
    private TextView tvLastRandom;
    private TextView tvSavedTime;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();

    private int currentRandom = 0;
    private int lastRandomBeforeRotation = -1;
    private String savedTime = null;

    private static final String KEY_CURRENT = "key_current";
    private static final String KEY_LAST = "key_last";
    private static final String KEY_TIME = "key_time";

    private final Runnable randomRunnable = new Runnable() {
        @Override
        public void run() {
            currentRandom = random.nextInt(1000);
            tvCurrentRandom.setText(String.valueOf(currentRandom));
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCurrentRandom = findViewById(R.id.tvCurrentRandom);
        tvLastRandom = findViewById(R.id.tvLastRandom);
        tvSavedTime = findViewById(R.id.tvSavedTime);

        if (savedInstanceState != null) {
            currentRandom = savedInstanceState.getInt(KEY_CURRENT, 0);
            lastRandomBeforeRotation = savedInstanceState.getInt(KEY_LAST, -1);
            savedTime = savedInstanceState.getString(KEY_TIME);

            tvCurrentRandom.setText(String.valueOf(currentRandom));

            if (lastRandomBeforeRotation != -1) {
                tvLastRandom.setText(String.valueOf(lastRandomBeforeRotation));
            }

            if (savedTime != null) {
                tvSavedTime.setText(savedTime);
                Toast.makeText(this,
                        getString(R.string.toast_message) + savedTime,
                        Toast.LENGTH_SHORT).show();
            }
        }

        handler.post(randomRunnable);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        lastRandomBeforeRotation = currentRandom;
        savedTime = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
                .format(new Date());

        outState.putInt(KEY_CURRENT, currentRandom);
        outState.putInt(KEY_LAST, lastRandomBeforeRotation);
        outState.putString(KEY_TIME, savedTime);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(randomRunnable);
    }
}