package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private TextView txtWelcome;
    private CheckBox cbChicken, cbCoke, cbFries;
    private Button btnViewOrder;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        cbChicken = findViewById(R.id.cbChicken);
        cbCoke = findViewById(R.id.cbCoke);
        cbFries = findViewById(R.id.cbFries);
        btnViewOrder = findViewById(R.id.btnViewOrder);

        username = getIntent().getStringExtra("username");
        if (username == null || username.trim().isEmpty()) {
            username = "Student";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        btnViewOrder.setOnClickListener(v -> {
            List<String> selectedItems = new ArrayList<>();
            int totalPrice = 0;

            if (cbChicken.isChecked()) {
                selectedItems.add("Chicken (₱85)");
                totalPrice += 85;
            }
            if (cbCoke.isChecked()) {
                selectedItems.add("Coke (₱25)");
                totalPrice += 25;
            }
            if (cbFries.isChecked()) {
                selectedItems.add("Fries (₱45)");
                totalPrice += 45;
            }

            if (selectedItems.isEmpty()) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please select at least one food item!",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String foodSummary = String.join(", ", selectedItems);

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("food", foodSummary);
            intent.putExtra("price", totalPrice);
            startActivity(intent);
        });
    }
}