package com.example.blippstore.core.cart;

import com.example.blippstore.core.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CartRepository {
    private static CartRepository instance;

    public static CartRepository getInstance() {
        if (instance == null) instance = new CartRepository();
        return instance;
    }

    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void add(Product product) {
        for (CartItem item : items) {
            if (item.product.id.equals(product.id)) {
                item.quantity += 1;
                return;
            }
        }
        items.add(new CartItem(product, 1));
    }

    public void clear() {
        items.clear();
    }

    public int getTotalSEK() {
        int total = 0;
        for (CartItem item : items) {
            total += item.product.priceSEK * item.quantity;
        }
        return total;
    }
}