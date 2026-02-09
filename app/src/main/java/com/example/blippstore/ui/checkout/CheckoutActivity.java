package com.example.blippstore.ui.checkout;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blippstore.R;
import com.example.blippstore.core.SessionManager;
import com.example.blippstore.core.cart.CartRepository;
import com.example.blippstore.core.model.Order;
import com.example.blippstore.core.model.PaymentMethod;
import com.example.blippstore.core.repository.OrderRepository;
import com.example.blippstore.ui.order.OrderSummaryActivity;

import java.util.ArrayList;

public class CheckoutActivity extends AppCompatActivity {

    private RadioGroup paymentMethodGroup;
    private Button confirmButton;
    private TextView totalText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        paymentMethodGroup = findViewById(R.id.paymentMethodGroup);
        confirmButton = findViewById(R.id.confirmButton);
        totalText = findViewById(R.id.totalText);

        // Display total
        int totalSEK = CartRepository.getInstance().getTotalSEK();
        totalText.setText(String.format("Ordervärde: %,d SEK", totalSEK));

        confirmButton.setOnClickListener(v -> handleCheckout());
    }

    private void handleCheckout() {
        int selectedId = paymentMethodGroup.getCheckedRadioButtonId();
        
        if (selectedId == -1) {
            // No payment method selected
            Toast.makeText(this, "Välj en betalningsmetod", Toast.LENGTH_SHORT).show();
            return;
        }
        
        PaymentMethod method = getSelectedPaymentMethod(selectedId);

        if (method != null) {
            createOrder(method);
        }
    }

    private PaymentMethod getSelectedPaymentMethod(int radioButtonId) {
        if (radioButtonId == R.id.advancePaymentButton) {
            return PaymentMethod.ADVANCE_PAYMENT;
        } else if (radioButtonId == R.id.creditButton) {
            return PaymentMethod.CREDIT;
        } else if (radioButtonId == R.id.onSiteButton) {
            return PaymentMethod.ON_SITE;
        }
        return null;
    }

    private void createOrder(PaymentMethod paymentMethod) {
        String orderId = OrderRepository.getInstance().generateOrderId();
        String merchantName = SessionManager.getMerchantName(this);
        int totalSEK = CartRepository.getInstance().getTotalSEK();

        Order order = new Order(
                orderId,
                new ArrayList<>(CartRepository.getInstance().getItems()),
                totalSEK,
                paymentMethod,
                merchantName
        );

        OrderRepository.getInstance().create(order);

        // Clear cart and navigate to order summary
        CartRepository.getInstance().clear();

        Intent intent = new Intent(this, OrderSummaryActivity.class);
        intent.putExtra("ORDER_ID", orderId);
        startActivity(intent);
        finish();
    }
}
