package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        Button btnConfirm = findViewById(R.id.btnConfirm);

        Bundle b = getIntent().getExtras();
        if (b == null) {
            finish();
            return;
        }

        String name = b.getString("name", "");
        String address = b.getString("address", "");
        String email = b.getString("email", "");
        String contact = b.getString("contact", "");

        ((TextView) findViewById(R.id.txtName)).setText(name);
        ((TextView) findViewById(R.id.txtAddress)).setText(address);
        ((TextView) findViewById(R.id.txtEmail)).setText(email);
        ((TextView) findViewById(R.id.txtContact)).setText(contact);

        btnConfirm.setOnClickListener(v -> {
            Intent i = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            i.putExtra("name", name);   // send only the name to screen 3
            startActivity(i);
        });
    }
}