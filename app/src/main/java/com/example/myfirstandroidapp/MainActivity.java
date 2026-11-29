package com.example.myfirstandroidapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String username = etUsername.getText()
                        .toString().trim();

                String password = etPassword.getText()
                        .toString().trim();

                if (username.isEmpty()) {
                    etUsername.setError(
                            "Please enter your username");
                    etUsername.requestFocus();
                    return;
                }

                if (password.isEmpty()) {
                    etPassword.setError(
                            "Please enter your password");
                    etPassword.requestFocus();
                    return;
                }

                View focusedView = getCurrentFocus();

                if (focusedView != null) {
                    InputMethodManager imm =
                            (InputMethodManager) getSystemService(
                                    Context.INPUT_METHOD_SERVICE);

                    if (imm != null) {
                        imm.hideSoftInputFromWindow(
                                focusedView.getWindowToken(), 0);
                    }
                }

                Toast.makeText(
                        MainActivity.this,
                        "Login successful! Welcome, " + username,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
