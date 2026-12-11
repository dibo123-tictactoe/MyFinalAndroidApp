package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    private TextView txtCustomer, txtOrderDetails, txtTotalPrice;
    private Button btnShareOrder, btnBackDashboard;

    private String username;
    private String food;
    private int price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtCustomer = findViewById(R.id.txtCustomer);
        txtOrderDetails = findViewById(R.id.txtOrderDetails);
        txtTotalPrice = findViewById(R.id.txtTotalPrice);

        btnShareOrder = findViewById(R.id.btnShareOrder);
        btnBackDashboard = findViewById(R.id.btnBackDashboard);

        Intent intent = getIntent();
        username = intent.getStringExtra("username");
        food = intent.getStringExtra("food");
        price = intent.getIntExtra("price", 0);

        if (username == null || username.trim().isEmpty()) {
            username = "Student";
        }
        if (food == null || food.trim().isEmpty()) {
            food = "No food selected";
        }

        txtCustomer.setText(username);
        txtOrderDetails.setText(food);
        txtTotalPrice.setText("PHP " + price + ".00");

        btnShareOrder.setOnClickListener(v -> {
            String orderMessage =
                    "NU ORDERING SYSTEM\n\n" +
                            "ORDER SUMMARY\n\n" +
                            "Customer: " + username + "\n" +
                            "Food: " + food + "\n" +
                            "Total: PHP " + price + ".00\n\n" +
                            "Thank you for ordering with NU!";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, orderMessage);

            startActivity(Intent.createChooser(shareIntent, "Share Order"));
        });

        btnBackDashboard.setOnClickListener(v -> finish());
    }
}