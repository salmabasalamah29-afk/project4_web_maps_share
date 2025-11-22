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
        EditText inputText = findViewById(R.id.input_phone); // ID TETAP SAMA

        Button btnOpenWebsite = findViewById(R.id.btn_open_website);
        Button btnOpenLocation = findViewById(R.id.btn_open_location);
        Button btnShareText = findViewById(R.id.btn_call); // ID TETAP SAMA

        // 1. Open Website (TETAP SAMA)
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

        // 2. Open Maps Location (TETAP SAMA)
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

        // 3. UBAH: Call menjadi Share Text
        btnShareText.setOnClickListener(v -> {
            String textToShare = inputText.getText().toString().trim();
            if (!textToShare.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, textToShare);
                startActivity(Intent.createChooser(shareIntent, "Bagikan teks via"));
            } else {
                Toast.makeText(this, "Masukkan text untuk dibagikan dulu", Toast.LENGTH_SHORT).show();
            }
        });
    }
}