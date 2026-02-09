package com.example.blippstore.core.model;

import com.example.blippstore.core.cart.CartItem;

import java.util.List;

public class Order {
    public final String id;
    public final List<CartItem> items;
    public final int totalSEK;
    public final PaymentMethod paymentMethod;
    public final String merchantName;
    public final long createdAt;

    public Order(String id, List<CartItem> items, int totalSEK, PaymentMethod paymentMethod, String merchantName) {
        this.id = id;
        this.items = items;
        this.totalSEK = totalSEK;
        this.paymentMethod = paymentMethod;
        this.merchantName = merchantName;
        this.createdAt = System.currentTimeMillis();
    }

    public String getStatus() {
        return "Väntande";
    }

    public String getCreditInfo() {
        if (paymentMethod == PaymentMethod.CREDIT) {
            return "Kredit tillåten upp till 50% av ordervärdet";
        }
        return "Ingen kredit för denna betalningsmetod";
    }
}
