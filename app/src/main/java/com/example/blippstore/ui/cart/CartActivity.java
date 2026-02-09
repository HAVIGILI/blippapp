package com.example.blippstore.ui.cart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blippstore.R;
import com.example.blippstore.core.SessionManager;
import com.example.blippstore.core.cart.CartItem;
import com.example.blippstore.core.cart.CartRepository;
import com.example.blippstore.ui.auth.LoginActivity;
import com.example.blippstore.ui.checkout.CheckoutActivity;

public class CartActivity extends AppCompatActivity {

    private TextView cartText;
    private TextView totalText;
    private Button clearButton;
    private Button checkoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!SessionManager.isLoggedIn(this)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_cart);

        cartText = findViewById(R.id.cartText);
        totalText = findViewById(R.id.totalText);
        clearButton = findViewById(R.id.clearButton);
        checkoutButton = findViewById(R.id.checkoutButton);

        clearButton.setOnClickListener(v -> {
            CartRepository.getInstance().clear();
            render();
        });

        checkoutButton.setOnClickListener(v -> {
            if (!CartRepository.getInstance().getItems().isEmpty()) {
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });

        render();
    }

    @Override
    protected void onResume() {
        super.onResume();
        render();
    }

    private void render() {
        StringBuilder sb = new StringBuilder();
        for (CartItem item : CartRepository.getInstance().getItems()) {
            sb.append(item.product.name)
              .append(" x")
              .append(item.quantity)
              .append(" (")
              .append(String.format("%,d SEK", item.product.priceSEK))
              .append(")")
              .append("\n");
        }

        if (sb.length() == 0) sb.append("Varukorgen är tom.");

        cartText.setText(sb.toString());

        int totalCents = CartRepository.getInstance().getTotalSEK();
        totalText.setText(String.format("Total: %,d SEK", totalCents));
    }
}