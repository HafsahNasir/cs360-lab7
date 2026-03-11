package com.example.androiduitesting;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {

    private TextView textCityName;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        textCityName = findViewById(R.id.text_city_name);
        buttonBack = findViewById(R.id.button_back);

        String cityName = getIntent().getStringExtra("city_name");
        textCityName.setText(cityName);

        buttonBack.setOnClickListener(v -> finish());
    }
}