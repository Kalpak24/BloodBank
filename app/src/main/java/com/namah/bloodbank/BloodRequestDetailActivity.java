package com.namah.bloodbank;


import android.content.Intent;


import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import android.content.pm.PackageManager;
import android.Manifest;

public class BloodRequestDetailActivity extends AppCompatActivity {

    TextView nameTV, bloodGroupTV, addressTV, dateTV, contactTV;
    Button callButton;
    String contact;

    private static final int REQUEST_CALL_PERMISSION = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_request_detail);

        nameTV = findViewById(R.id.nameTV);
        bloodGroupTV = findViewById(R.id.bloodGroupTV);
        addressTV = findViewById(R.id.addressTV);
        dateTV = findViewById(R.id.dateTV);
        contactTV = findViewById(R.id.contactTV);
        callButton = findViewById(R.id.callButton);

        String name = getIntent().getStringExtra("name");
        String bloodGroup = getIntent().getStringExtra("bloodGroup");
        String address = getIntent().getStringExtra("address");
        String division = getIntent().getStringExtra("division");
        String time = getIntent().getStringExtra("time");
        String date = getIntent().getStringExtra("date");
        contact = getIntent().getStringExtra("contact");

        nameTV.setText(name);
        bloodGroupTV.setText(bloodGroup);
        addressTV.setText(address + ", " + division);
        dateTV.setText(date + " at " + time);
        contactTV.setText(contact);

        callButton.setOnClickListener(v -> makePhoneCall());
    }

    private void makePhoneCall() {
        if (contact != null && !contact.isEmpty()) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, REQUEST_CALL_PERMISSION);
            } else {
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + contact)));
            }
        } else {
            Toast.makeText(this, "Contact number not available", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == REQUEST_CALL_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                makePhoneCall();
            } else {
                Toast.makeText(this, "Permission DENIED to make a call", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
