package com.example.blippstore.core.model;

public enum PaymentMethod {
    ADVANCE_PAYMENT("Förskottsbetalning"),
    CREDIT("Kredit"),
    ON_SITE("Betalning på plats");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
