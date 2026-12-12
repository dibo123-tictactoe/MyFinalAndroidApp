package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OrderSummaryActivity extends AppCompatActivity {

    private TextView txtCustomer, txtTotalPrice, txtOrderDate;
    private LinearLayout itemsContainer;
    private Button btnShareOrder, btnBackDashboard;

    private String username;
    private String food;
    private int price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtCustomer = findViewById(R.id.txtCustomer);
        txtTotalPrice = findViewById(R.id.txtTotalPrice);
        txtOrderDate = findViewById(R.id.txtOrderDate);
        itemsContainer = findViewById(R.id.itemsContainer);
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
        txtTotalPrice.setText("PHP " + price + ".00");
        txtOrderDate.setText(new SimpleDateFormat("MMM dd, yyyy  •  hh:mm a", Locale.getDefault())
                .format(new Date()));

        buildItemRows();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnBackDashboard.setOnClickListener(v -> finish());

        btnShareOrder.setOnClickListener(v -> {
            String orderMessage =
                    "NU ORDERING SYSTEM\n\n" +
                            "ORDER SUMMARY\n\n" +
                            "Customer: " + username + "\n\n" +
                            "Food:\n" + food.replace(", ", "\n") + "\n\n" +
                            "Total: PHP " + price + ".00\n\n" +
                            "Thank you for ordering with NU!";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, orderMessage);

            startActivity(Intent.createChooser(shareIntent, "Share Order"));
        });
    }

    // Splits "Chicken x2 (₱170), Coke x1 (₱25)" into one receipt row per item
    private void buildItemRows() {
        LayoutInflater inflater = LayoutInflater.from(this);
        Pattern pattern = Pattern.compile("^(.*) x(\\d+) \\(₱(\\d+)\\)$");

        for (String part : food.split(", ")) {
            View row = inflater.inflate(R.layout.item_order_line, itemsContainer, false);
            TextView tvQty = row.findViewById(R.id.tvLineQty);
            TextView tvName = row.findViewById(R.id.tvLineName);
            TextView tvPrice = row.findViewById(R.id.tvLinePrice);

            Matcher m = pattern.matcher(part.trim());
            if (m.matches()) {
                tvQty.setText(m.group(2) + "×");
                tvName.setText(m.group(1));
                tvPrice.setText("₱" + m.group(3));
            } else {
                // Fallback if the text isn't in the expected format
                tvQty.setVisibility(View.GONE);
                tvName.setText(part);
                tvPrice.setVisibility(View.GONE);
            }
            itemsContainer.addView(row);
        }
    }
}