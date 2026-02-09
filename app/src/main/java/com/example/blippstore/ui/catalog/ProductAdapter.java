package com.example.blippstore.ui.catalog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blippstore.R;
import com.example.blippstore.core.model.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final List<Product> products;
    private final OnAddToCartListener listener;

    public ProductAdapter(List<Product> products, OnAddToCartListener listener) {
        this.products = products;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_product, parent, false),
                listener
        );
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.bind(product);
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView name;
        private final TextView price;
        private final Button addButton;
        private Product product;

        public ViewHolder(@NonNull android.view.View itemView, OnAddToCartListener listener) {
            super(itemView);
            name = itemView.findViewById(R.id.productName);
            price = itemView.findViewById(R.id.productPrice);
            addButton = itemView.findViewById(R.id.addToCartButton);

            addButton.setOnClickListener(v -> {
                if (listener != null && product != null) {
                    listener.onAddToCart(product);
                }
            });
        }

        public void bind(Product product) {
            this.product = product;
            name.setText(product.name);
            price.setText(String.format("KES %,d", product.priceCents / 100));
        }
    }

    public interface OnAddToCartListener {
        void onAddToCart(Product product);
    }
}
