package com.example.loginactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ServiceActivity extends AppCompatActivity {


    Button service1Button, service2Button, service3Button, service4Button, service5Button, confirmButton;
    TextView serviceDetailsTextView;

    String selectedServiceName = "";
    String selectedServicePrice = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_service);
        service1Button = findViewById(R.id.service1Button);
        service2Button = findViewById(R.id.service2Button);
        service3Button = findViewById(R.id.service3Button);
        service4Button = findViewById(R.id.service4Button);
        service5Button = findViewById(R.id.service5Button);
        serviceDetailsTextView = findViewById(R.id.serviceDetailsTextView);
        confirmButton = findViewById(R.id.confirmButton);


        confirmButton.setVisibility(View.GONE);


        service1Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayServiceDetails("Basic Cleaning", "500/-", "Includes sweeping, mopping, and dusting.");
            }
        });

        service2Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayServiceDetails("Deep Cleaning", "600/-", "Includes cleaning of hard-to-reach areas and disinfection.");
            }
        });

        service3Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayServiceDetails("Window Cleaning", "300/-", "Professional cleaning of all windows inside and out.");
            }
        });

        service4Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayServiceDetails("Carpet Cleaning", "200/-", "Deep cleaning of carpets using steam and shampoo.");
            }
        });

        service5Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayServiceDetails("Bathroom Sanitization", "450/-", "Comprehensive cleaning and sanitization of all bathroom areas.");
            }
        });


        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!selectedServiceName.isEmpty()) {
                    // Navigate to ConfirmationActivity with the selected service details
                    Intent intent = new Intent(ServiceActivity.this, ConfirmationActivity.class);
                    intent.putExtra("serviceName", selectedServiceName);
                    intent.putExtra("servicePrice", selectedServicePrice);
                    startActivity(intent);
                } else {
                    Toast.makeText(ServiceActivity.this, "Please select a service", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    private void displayServiceDetails(String serviceName, String servicePrice, String serviceDescription) {
        String details = serviceName + "\n" + servicePrice + "\n" + serviceDescription;
        serviceDetailsTextView.setText(details);


        selectedServiceName = serviceName;
        selectedServicePrice = servicePrice;


        confirmButton.setVisibility(View.VISIBLE);
    }
}