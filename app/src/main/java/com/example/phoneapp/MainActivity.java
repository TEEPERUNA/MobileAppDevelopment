package com.example.phoneapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName, etBirthday, etPhone, etHomeAddress, etEmail;
    private Button btnRegister, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etBirthday = findViewById(R.id.etBirthday);
        etPhone = findViewById(R.id.etPhone);

        etHomeAddress = findViewById(R.id.etHomeAddress);
        etEmail = findViewById(R.id.etEmail);

        btnRegister = findViewById(R.id.btnRegister);
        btnClear = findViewById(R.id.btnClear);

        btnRegister.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Registration submitted", Toast.LENGTH_SHORT).show()
        );

        btnClear.setOnClickListener(v -> {
            etFirstName.setText("");
            etLastName.setText("");
            etBirthday.setText("");
            etPhone.setText("");

            if (etHomeAddress != null) {
                etHomeAddress.setText("");
            }

            if (etEmail != null) {
                etEmail.setText("");
            }
        });
    }
}