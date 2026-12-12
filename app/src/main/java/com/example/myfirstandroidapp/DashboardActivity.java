package com.example.myfirstandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    // Menu data: add or remove items here and the list updates automatically
    private final String[] names = {
            "Chicken", "Burger", "Spaghetti", "Siomai Rice", "Pizza Slice", "Fries",
            "Hotdog Sandwich", "Brownie", "Halo-Halo", "Milk Tea", "Iced Tea", "Coke"
    };
    private final int[] prices = {85, 70, 65, 50, 55, 45, 35, 40, 75, 60, 30, 25};
    private final String[] emojis = {
            "🍗", "🍔", "🍝", "🥟", "🍕", "🍟",
            "🌭", "🍫", "🍧", "🧋", "🍹", "🥤"
    };

    private int[] quantities;
    private View[] rows;

    private TextView txtWelcome, txtTotal;
    private LinearLayout menuContainer;
    private Button btnViewOrder;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Back button: return to the login screen
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            Intent back = new Intent(DashboardActivity.this, MainActivity.class);
            back.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(back);
            finish();
        });

        txtWelcome = findViewById(R.id.txtWelcome);
        txtTotal = findViewById(R.id.txtTotal);
        menuContainer = findViewById(R.id.menuContainer);
        btnViewOrder = findViewById(R.id.btnViewOrder);

        username = getIntent().getStringExtra("username");
        if (username == null || username.trim().isEmpty()) {
            username = "Student";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        quantities = new int[names.length];
        rows = new View[names.length];
        buildMenu();
        updateTotal();

        btnViewOrder.setOnClickListener(v -> {
            List<String> selectedItems = new ArrayList<>();
            int totalPrice = 0;

            for (int i = 0; i < names.length; i++) {
                if (quantities[i] > 0) {
                    int subtotal = prices[i] * quantities[i];
                    selectedItems.add(names[i] + " x" + quantities[i] + " (₱" + subtotal + ")");
                    totalPrice += subtotal;
                }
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

    // Creates one row per menu item and wires up the + / - buttons
    private void buildMenu() {
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < names.length; i++) {
            final int index = i;
            View row = inflater.inflate(R.layout.item_menu, menuContainer, false);

            ((TextView) row.findViewById(R.id.tvEmoji)).setText(emojis[i]);
            ((TextView) row.findViewById(R.id.tvItemName)).setText(names[i]);
            ((TextView) row.findViewById(R.id.tvItemPrice)).setText("₱" + prices[i]);

            row.findViewById(R.id.btnPlus).setOnClickListener(v -> {
                if (quantities[index] < 20) {
                    quantities[index]++;
                    refreshRow(index);
                    updateTotal();
                }
            });

            row.findViewById(R.id.btnMinus).setOnClickListener(v -> {
                if (quantities[index] > 0) {
                    quantities[index]--;
                    refreshRow(index);
                    updateTotal();
                }
            });

            rows[i] = row;
            menuContainer.addView(row);
        }
    }

    // Updates the quantity text and highlights the row when selected
    private void refreshRow(int index) {
        View row = rows[index];
        ((TextView) row.findViewById(R.id.tvQty)).setText(String.valueOf(quantities[index]));
        row.setBackgroundResource(quantities[index] > 0
                ? R.drawable.food_option_selected
                : R.drawable.food_option);
    }

    // Live total shown at the bottom
    private void updateTotal() {
        int total = 0;
        int count = 0;
        for (int i = 0; i < names.length; i++) {
            total += prices[i] * quantities[i];
            count += quantities[i];
        }
        txtTotal.setText("Total: ₱" + total + "  •  " + count + (count == 1 ? " item" : " items"));
    }
}