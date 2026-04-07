package com.example.phoneapp;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    String tag="EVH_Demo: ";
    long lastTime = 0;

    private void logEvent(String eventName) {
        long currentTime = SystemClock.elapsedRealtime();

        if (lastTime == 0) {
            Log.d(tag, eventName);
        } else {
            long elapsedTime = currentTime - lastTime;
            Log.d(tag, eventName + " " + elapsedTime + " ms");
        }

        lastTime = currentTime;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText editTextFirstName = findViewById(R.id.editTextFirstName);
        EditText editTextLastName = findViewById(R.id.editTextLastName);
        EditText editTextPhone = findViewById(R.id.editTextPhone);
        EditText editComment = findViewById(R.id.editComment);

        Button buttonSend = findViewById(R.id.buttonSend);
        Button buttonReset = findViewById(R.id.buttonReset);
        logEvent("onCreate()");
        buttonReset.setOnClickListener(v -> {
            editTextFirstName.setText("");
            editTextLastName.setText("");
            editTextPhone.setText("");
            editComment.setText("");
        });
        buttonSend.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Feedback sent", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        logEvent("onStart()");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        logEvent("onRestart()");
    }
    @Override
    protected void onResume() {
        super.onResume();
        logEvent("onResume()");
    }
    @Override
    protected void onPause() {
        super.onPause();
        logEvent("onPause()");
    }
    @Override
    protected void onStop() {
        super.onStop();
        logEvent("onStop()");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        logEvent("onDestroy()");
    }
}