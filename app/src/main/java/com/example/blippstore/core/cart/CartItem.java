package com.example.blippstore.core.cart;

import com.example.blippstore.core.model.Product;

public class CartItem {
    public final Product product;
    public int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}