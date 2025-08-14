package com.example.loginactivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ConfirmationActivity extends AppCompatActivity {

    EditText dateField, timeField, addressField, mobileField;
    Button confirmButton;

    Calendar calendar;
    int year, month, day, hour, minute;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirmation);
        dateField = findViewById(R.id.dateField);
        timeField = findViewById(R.id.timeField);
        addressField = findViewById(R.id.addressField);
        mobileField = findViewById(R.id.mobileField);
        confirmButton = findViewById(R.id.confirmButton);

        calendar = Calendar.getInstance();


        dateField.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                year = calendar.get(Calendar.YEAR);
                month = calendar.get(Calendar.MONTH);
                day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(ConfirmationActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        dateField.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                    }
                }, year, month, day);
                datePickerDialog.show();
            }
        });


        timeField.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hour = calendar.get(Calendar.HOUR_OF_DAY);
                minute = calendar.get(Calendar.MINUTE);

                TimePickerDialog timePickerDialog = new TimePickerDialog(ConfirmationActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        timeField.setText(hourOfDay + ":" + String.format("%02d", minute));
                    }
                }, hour, minute, true);
                timePickerDialog.show();
            }
        });


        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String date = dateField.getText().toString();
                String time = timeField.getText().toString();
                String address = addressField.getText().toString();
                String mobile = mobileField.getText().toString();

                if (date.isEmpty() || time.isEmpty() || address.isEmpty() || mobile.isEmpty()) {
                    Toast.makeText(ConfirmationActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                } else {

                    Intent intent = new Intent(ConfirmationActivity.this, PaymentActivity.class);
                    startActivity(intent);
                }
            }
        });
    }
}