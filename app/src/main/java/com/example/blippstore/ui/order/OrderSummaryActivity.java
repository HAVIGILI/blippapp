package com.example.blippstore.ui.order;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blippstore.R;
import com.example.blippstore.core.SessionManager;
import com.example.blippstore.core.model.Order;
import com.example.blippstore.core.model.PaymentMethod;
import com.example.blippstore.core.repository.OrderRepository;
import com.example.blippstore.ui.auth.LoginActivity;
import com.example.blippstore.ui.catalog.CatalogActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    private TextView orderIdText;
    private TextView merchantText;
    private TextView itemsText;
    private TextView totalText;
    private TextView paymentMethodText;
    private TextView creditInfoText;
    private TextView statusText;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!SessionManager.isLoggedIn(this)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_order_summary);

        orderIdText = findViewById(R.id.orderIdText);
        merchantText = findViewById(R.id.merchantText);
        itemsText = findViewById(R.id.itemsText);
        totalText = findViewById(R.id.totalText);
        paymentMethodText = findViewById(R.id.paymentMethodText);
        creditInfoText = findViewById(R.id.creditInfoText);
        statusText = findViewById(R.id.statusText);
        backButton = findViewById(R.id.backButton);

        String orderId = getIntent().getStringExtra("ORDER_ID");
        Order order = OrderRepository.getInstance().getLastOrder();

        if (order != null) {
            displayOrderSummary(order);
        }

        backButton.setOnClickListener(v -> {
            startActivity(new Intent(this, CatalogActivity.class));
            finish();
        });
    }

    private void displayOrderSummary(Order order) {
        orderIdText.setText("Order ID: " + order.id);
        merchantText.setText("Handlare: " + order.merchantName);
        statusText.setText("Status: " + order.getStatus());
        paymentMethodText.setText("Betalningsmetod: " + order.paymentMethod.getDisplayName());
        creditInfoText.setText(order.getCreditInfo());
        totalText.setText(String.format("Total: %,d SEK", order.totalSEK));

        // Display items
        StringBuilder itemsBuilder = new StringBuilder();
        for (var item : order.items) {
            itemsBuilder.append("• ").append(item.product.name)
                    .append(" x").append(item.quantity)
                    .append(" (").append(String.format("%,d SEK", item.product.priceSEK))
                    .append(")\n");
        }
        itemsText.setText(itemsBuilder.toString());
    }
}
