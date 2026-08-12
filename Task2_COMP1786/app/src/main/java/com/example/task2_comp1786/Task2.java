package com.example.task2_comp1786;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class Task2 extends AppCompatActivity {

    private static final String KEY_CURRENT_INDEX = "current_index";

    private ImageView imageView;
    private TextView imageTitleText;
    private TextView imageCounterText;
    private Button btnPrevious;
    private Button btnNext;

    private int currentIndex = 0;

    private final int[] carImages = {
            R.drawable.car1,
            R.drawable.car2,
            R.drawable.car3
    };

    private final int[] carNames = {
            R.string.car_1,
            R.string.car_2,
            R.string.car_3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task2);

        bindViews();
        restoreCurrentImage(savedInstanceState);
        setupButtonEvents();
        showCurrentImage(getString(R.string.current_image_message));
    }

    private void bindViews() {
        imageView = findViewById(R.id.imageView);
        imageTitleText = findViewById(R.id.imageTitleText);
        imageCounterText = findViewById(R.id.imageCounterText);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);
    }

    private void restoreCurrentImage(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_CURRENT_INDEX, 0);
        }
    }

    private void setupButtonEvents() {
        btnNext.setOnClickListener(v -> moveToNextImage());
        btnPrevious.setOnClickListener(v -> moveToPreviousImage());
    }

    private void moveToNextImage() {
        currentIndex = (currentIndex + 1) % carImages.length;
        showCurrentImage(getString(R.string.next_image_message));
    }

    private void moveToPreviousImage() {
        currentIndex = (currentIndex - 1 + carImages.length) % carImages.length;
        showCurrentImage(getString(R.string.previous_image_message));
    }

    private void showCurrentImage(String messagePrefix) {
        String carName = getString(carNames[currentIndex]);

        imageView.setImageResource(carImages[currentIndex]);
        imageView.setContentDescription(carName);

        imageTitleText.setText(carName);
        imageCounterText.setText(getString(
                R.string.image_counter,
                currentIndex + 1,
                carImages.length
        ));

        Toast.makeText(this, messagePrefix + " " + carName, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt(KEY_CURRENT_INDEX, currentIndex);
        super.onSaveInstanceState(outState);
    }
}