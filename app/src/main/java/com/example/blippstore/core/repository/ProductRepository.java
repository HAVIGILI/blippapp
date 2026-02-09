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
        products.add(new Product("p1", "Ris (25kg)", 250000));    // 2500 KES
        products.add(new Product("p2", "Maize Meal (50kg)", 180000)); // 1800 KES
        products.add(new Product("p3", "Sugar (20kg)", 220000));   // 2200 KES
        products.add(new Product("p4", "Oil (20L)", 300000));      // 3000 KES
        products.add(new Product("p5", "Beans (25kg)", 200000));   // 2000 KES
        products.add(new Product("p6", "Wheat Flour (50kg)", 160000)); // 1600 KES
        products.add(new Product("p7", "Salt (10kg)", 50000));     // 500 KES
        products.add(new Product("p8", "Tea Leaves (5kg)", 400000)); // 4000 KES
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
