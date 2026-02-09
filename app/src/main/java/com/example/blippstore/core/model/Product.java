package com.example.blippstore.core.model;

public class Product {
    public final String id;
    public final String name;
    public final int priceSEK;

    public Product(String id, String name, int priceSEK) {
        this.id = id;
        this.name = name;
        this.priceSEK = priceSEK;
    }
}