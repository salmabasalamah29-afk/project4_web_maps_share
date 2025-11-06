package com.example.project4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText inputUrl = findViewById(R.id.input_url);
        EditText inputLocation = findViewById(R.id.input_location);
        EditText inputPhone = findViewById(R.id.input_phone);

        Button btnOpenWebsite = findViewById(R.id.btn_open_website);
        Button btnOpenLocation = findViewById(R.id.btn_open_location);
        Button btnCall = findViewById(R.id.btn_call);

        // 1. Open Website
        btnOpenWebsite.setOnClickListener(v -> {
            String url = inputUrl.getText().toString().trim();
            if (!url.isEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } else {
                Toast.makeText(this, "Masukkan URL dulu", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Open Maps Location
        btnOpenLocation.setOnClickListener(v -> {
            String location = inputLocation.getText().toString().trim();
            if (!location.isEmpty()) {
                Uri mapUri = Uri.parse("geo:0,0?q=" + location);
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, "Masukkan lokasi dulu", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Call Phone Number
        btnCall.setOnClickListener(v -> {
            String phone = inputPhone.getText().toString().trim();
            if (!phone.isEmpty()) {
                Uri callUri = Uri.parse("tel:" + phone);
                Intent callIntent = new Intent(Intent.ACTION_DIAL, callUri);
                startActivity(callIntent);
            } else {
                Toast.makeText(this, "Masukkan nomor telepon dulu", Toast.LENGTH_SHORT).show();
            }
        });
    }
}