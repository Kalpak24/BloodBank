package com.namah.bloodbank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DonorDetailActivity extends AppCompatActivity {
    TextView name, contact, address, totalDonate, lastDonate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_detail);

        name = findViewById(R.id.nameText);
        contact = findViewById(R.id.contactText);
        address = findViewById(R.id.addressText);
        totalDonate = findViewById(R.id.totalDonateText);
        lastDonate = findViewById(R.id.lastDonateText);

        Intent intent = getIntent();
        name.setText(intent.getStringExtra("name"));
        contact.setText(intent.getStringExtra("contact"));
        address.setText(intent.getStringExtra("address"));
        totalDonate.setText(intent.getStringExtra("totalDonate"));
        lastDonate.setText(intent.getStringExtra("lastDonate"));
    }
}
