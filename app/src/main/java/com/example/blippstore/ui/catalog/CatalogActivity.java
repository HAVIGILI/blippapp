package com.example.blippstore.ui.catalog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blippstore.R;
import com.example.blippstore.core.SessionManager;
import com.example.blippstore.core.cart.CartRepository;
import com.example.blippstore.core.model.Product;
import com.example.blippstore.core.repository.ProductRepository;
import com.example.blippstore.ui.auth.LoginActivity;
import com.example.blippstore.ui.cart.CartActivity;

public class CatalogActivity extends AppCompatActivity implements ProductAdapter.OnAddToCartListener {

    private TextView cartBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!SessionManager.isLoggedIn(this)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_catalog);

        TextView welcome = findViewById(R.id.welcomeText);
        Button cartButton = findViewById(R.id.cartButton);
        Button logoutButton = findViewById(R.id.logoutButton);
        cartBadge = findViewById(R.id.cartBadge);
        RecyclerView recyclerView = findViewById(R.id.productRecyclerView);

        updateCartBadge();

        String name = SessionManager.getMerchantName(this);
        welcome.setText("Hej " + (name != null ? name : "") + "!");

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ProductAdapter adapter = new ProductAdapter(
                ProductRepository.getInstance().getAll(),
                this
        );
        recyclerView.setAdapter(adapter);

        cartButton.setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class))
        );

        logoutButton.setOnClickListener(v -> {
            CartRepository.getInstance().clear();
            SessionManager.logout(this);
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }

    @Override
    public void onAddToCart(Product product) {
        CartRepository.getInstance().add(product);
        updateCartBadge();
    }

    private void updateCartBadge() {
        int itemCount = CartRepository.getInstance().getItems().size();
        if (itemCount > 0) {
            cartBadge.setText(String.valueOf(itemCount));
            cartBadge.setVisibility(android.view.View.VISIBLE);
        } else {
            cartBadge.setVisibility(android.view.View.GONE);
        }
    }
}
