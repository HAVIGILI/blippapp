package com.example.blippstore.core.repository;

import com.example.blippstore.core.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;

    public static ProductRepository getInstance() {
        if (instance == null) instance = new ProductRepository();
        return instance;
    }

    private final List<Product> products = new ArrayList<>();

    private ProductRepository() {
        initializeMockData();
    }

    private void initializeMockData() {
        // Mock wholesale products
        products.add(new Product("p1", "Ris (25kg)", 2950));
        products.add(new Product("p2", "Mjölk (50L)", 2150));
        products.add(new Product("p3", "Socker (20kg)", 2650));
        products.add(new Product("p4", "Olja (20L)", 3650));
        products.add(new Product("p5", "Potatis (25kg)", 450));
        products.add(new Product("p6", "Vetemjöl (50kg)", 1950));
        products.add(new Product("p7", "Salt (10kg)", 6500));
        products.add(new Product("p8", "Pasta (20kg)", 4850));
    }

    public List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public Product getById(String id) {
        for (Product p : products) {
            if (p.id.equals(id)) return p;
        }
        return null;
    }
}
