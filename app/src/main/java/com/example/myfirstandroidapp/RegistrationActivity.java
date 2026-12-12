package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        EditText edtName = findViewById(R.id.edtName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnBackToLogin = findViewById(R.id.btnBackToLogin);

        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirm = edtConfirmPassword.getText().toString();

            // Validation: stop (return) before navigating if anything is wrong
            if (name.isEmpty()) {
                edtName.setError("Enter your full name");
                edtName.requestFocus();
                return;
            }
            if (address.isEmpty()) {
                edtAddress.setError("Enter your address");
                edtAddress.requestFocus();
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Enter a valid email");
                edtEmail.requestFocus();
                return;
            }
            if (!contact.matches("09[0-9]{9}")) {
                edtContact.setError("Use 09 followed by 9 digits");
                edtContact.requestFocus();
                return;
            }
            if (password.length() < 6) {
                edtPassword.setError("At least 6 characters");
                edtPassword.requestFocus();
                return;
            }
            if (!password.equals(confirm)) {
                edtConfirmPassword.setError("Passwords do not match");
                edtConfirmPassword.requestFocus();
                return;
            }

            // Pass only the four profile values. Never pass passwords.
            Bundle b = new Bundle();
            b.putString("name", name);
            b.putString("address", address);
            b.putString("email", email);
            b.putString("contact", contact);

            Intent i = new Intent(RegistrationActivity.this, ProfileActivity.class);
            i.putExtras(b);
            startActivity(i);
        });

        // Return to the Login screen
        btnBackToLogin.setOnClickListener(v -> finish());
    }
}