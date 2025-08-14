package com.example.loginactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class PaymentActivity extends AppCompatActivity {
    RadioGroup paymentOptionsGroup;
    RadioButton payAfterWorkOption, onlineUPIOption, cardPaymentOption;
    EditText upiIdField, cardNumberField, expiryField, cvvField;
    Button confirmPaymentButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);
        paymentOptionsGroup = findViewById(R.id.paymentOptionsGroup);
        payAfterWorkOption = findViewById(R.id.payAfterWorkOption);
        onlineUPIOption = findViewById(R.id.onlineUPIOption);
        cardPaymentOption = findViewById(R.id.cardPaymentOption);
        upiIdField = findViewById(R.id.upiIdField);
        cardNumberField = findViewById(R.id.cardNumberField);
        expiryField = findViewById(R.id.expiryField);
        cvvField = findViewById(R.id.cvvField);
        confirmPaymentButton = findViewById(R.id.confirmPaymentButton);


        upiIdField.setVisibility(View.GONE);
        cardNumberField.setVisibility(View.GONE);
        expiryField.setVisibility(View.GONE);
        cvvField.setVisibility(View.GONE);


        paymentOptionsGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.onlineUPIOption) {

                    upiIdField.setVisibility(View.VISIBLE);
                    cardNumberField.setVisibility(View.GONE);
                    expiryField.setVisibility(View.GONE);
                    cvvField.setVisibility(View.GONE);
                } else if (checkedId == R.id.cardPaymentOption) {

                    upiIdField.setVisibility(View.GONE);
                    cardNumberField.setVisibility(View.VISIBLE);
                    expiryField.setVisibility(View.VISIBLE);
                    cvvField.setVisibility(View.VISIBLE);
                } else {

                    upiIdField.setVisibility(View.GONE);
                    cardNumberField.setVisibility(View.GONE);
                    expiryField.setVisibility(View.GONE);
                    cvvField.setVisibility(View.GONE);
                }
            }
        });

        confirmPaymentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedPaymentOptionId = paymentOptionsGroup.getCheckedRadioButtonId();
                RadioButton selectedPaymentOption = findViewById(selectedPaymentOptionId);

                if (selectedPaymentOption == null) {
                    Toast.makeText(PaymentActivity.this, "Please select a payment option", Toast.LENGTH_SHORT).show();
                } else {

                    if (selectedPaymentOptionId == R.id.onlineUPIOption && upiIdField.getText().toString().isEmpty()) {
                        Toast.makeText(PaymentActivity.this, "Please enter UPI ID", Toast.LENGTH_SHORT).show();
                    }

                    else if (selectedPaymentOptionId == R.id.cardPaymentOption && (cardNumberField.getText().toString().isEmpty()
                            || expiryField.getText().toString().isEmpty() || cvvField.getText().toString().isEmpty())) {
                        Toast.makeText(PaymentActivity.this, "Please fill in all card details", Toast.LENGTH_SHORT).show();
                    } else {

                        Intent intent = new Intent(PaymentActivity.this, SuccessActivity.class);
                        startActivity(intent);
                    }
                }
            }
        });
    }
}