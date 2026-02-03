package com.example.caninesensepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.view.animation.AnimationUtils;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class activity_splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ActionBar hide
        if (getSupportActionBar() != null)
            getSupportActionBar().hide();

        setContentView(R.layout.activity_splash);
        CardView card = findViewById(R.id.cardSignup);


        card.startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up));
        View topCircle1 = findViewById(R.id.topCircle1);
        View topCircle2 = findViewById(R.id.topCircle2);
        View bottomCircle1 = findViewById(R.id.bottomCircle1);
        View bottomCircle2 = findViewById(R.id.bottomCircle2);

        // Animations
        topCircle1.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_in_top));

        topCircle2.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_in_right));

        bottomCircle1.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_in_bottom));

        bottomCircle2.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_in_right));
        Button btnGetStarted = findViewById(R.id.btnGetStarted);

        // Set click listener to open Dashboard activity
        btnGetStarted.setOnClickListener(v -> {
            Intent intent = new Intent(activity_splash.this, activity_signup.class);
            startActivity(intent);
            finish(); // finish splash so user can't go back
        });
    }
}
