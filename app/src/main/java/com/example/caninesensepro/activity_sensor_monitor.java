package com.example.caninesensepro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class activity_sensor_monitor extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sensor_monitor);

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}
