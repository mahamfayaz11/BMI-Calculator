package com.example.caninesensepro;


import android.content.Intent;
import android.os.Bundle;

import androidx.activity.ComponentActivity;
import androidx.cardview.widget.CardView;

public class activity_dashboard extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Dashboard cards
        CardView cardSensors = findViewById(R.id.cardSensors);
        CardView cardHistory = findViewById(R.id.cardHistory);

        // Sensor Monitor button
        cardSensors.setOnClickListener(v -> {
            Intent intent = new Intent(
                    activity_dashboard.this,
                    activity_sensor_monitor.class
            );
            startActivity(intent);
        });

        // History button
        cardHistory.setOnClickListener(v -> {
            Intent intent = new Intent(
                    activity_dashboard.this,
                    activity_history.class
            );
            startActivity(intent);
        });
    }
}
