package com.example.loginactivity;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SuccessActivity extends AppCompatActivity {
    Button goToServicesButton, logoutButton;
    TextView successMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_success);

        goToServicesButton = findViewById(R.id.goToServicesButton);
        logoutButton = findViewById(R.id.logoutButton);
        successMessage = findViewById(R.id.successMessage);

        // Set the success message passed from previous activity (e.g., PaymentActivity or ConfirmationActivity)
        String message = getIntent().getStringExtra("message");
        if (message != null) {
            successMessage.setText(message);
        } else {
            successMessage.setText("Congratulations! Your process was successful.");
        }


        goToServicesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SuccessActivity.this, ServiceActivity.class);
                startActivity(intent);
                finish();
            }
        });


        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SuccessActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}