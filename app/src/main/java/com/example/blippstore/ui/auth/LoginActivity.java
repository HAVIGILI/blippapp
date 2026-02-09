package com.example.blippstore.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blippstore.core.SessionManager;
import com.example.blippstore.ui.catalog.CatalogActivity;
import com.example.blippstore.R;

public class LoginActivity extends AppCompatActivity {

    private EditText nameInput;
    private Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (SessionManager.isLoggedIn(this)) {
            startActivity(new Intent(this, CatalogActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        nameInput = findViewById(R.id.nameInput);
        loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {
            String name = nameInput.getText() != null ? nameInput.getText().toString().trim() : "";

            if (TextUtils.isEmpty(name)) {
                nameInput.setError("Skriv ditt namn");
                return;
            }

            SessionManager.login(this, name);
            startActivity(new Intent(this, CatalogActivity.class));
            finish();
        });
    }
}

