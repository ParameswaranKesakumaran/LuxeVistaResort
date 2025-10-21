package com.yourcompany.luxevistaresort;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private ImageView logo;
    private TextView resortTitle;
    private MaterialButton loginBtn, registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        logo = findViewById(R.id.logo);
        resortTitle = findViewById(R.id.resortTitle);
        loginBtn = findViewById(R.id.loginBtn);
        registerBtn = findViewById(R.id.registerBtn);

        // Load animations
        Animation fadeSlideUp = AnimationUtils.loadAnimation(this, R.anim.fade_slide_up);

        logo.startAnimation(fadeSlideUp);
        resortTitle.startAnimation(fadeSlideUp);
        loginBtn.startAnimation(fadeSlideUp);
        registerBtn.startAnimation(fadeSlideUp);

        // Navigate to Login
        loginBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LoginActivity.class)));

        // Navigate to Register
        registerBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegisterActivity.class)));
    }
}
