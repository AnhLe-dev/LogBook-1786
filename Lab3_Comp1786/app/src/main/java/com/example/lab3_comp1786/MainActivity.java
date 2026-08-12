package com.example.lab3_comp1786;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] avatarList = {"user1", "user2", "user3"};

    private DatabaseHelper databaseHelper;

    private EditText nameInput;
    private EditText dobInput;
    private EditText emailInput;
    private Spinner avatarSpinner;
    private ImageView avatarPreview;

    private String selectedAvatar = avatarList[0];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);

        bindViews();
        setupAvatarSpinner();
        setupButtons();
    }

    private void bindViews() {
        nameInput = findViewById(R.id.editTextText);
        dobInput = findViewById(R.id.editTextText2);
        emailInput = findViewById(R.id.editTextText3);
        avatarSpinner = findViewById(R.id.avatarSpinner);
        avatarPreview = findViewById(R.id.avatarPreview);
    }

    private void setupAvatarSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                avatarList
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        avatarSpinner.setAdapter(adapter);

        avatarSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedAvatar = avatarList[position];
                showSelectedAvatar();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                selectedAvatar = avatarList[0];
                showSelectedAvatar();
            }
        });
    }

    private void showSelectedAvatar() {
        int avatarId = getResources().getIdentifier(
                selectedAvatar,
                "drawable",
                getPackageName()
        );

        if (avatarId != 0) {
            avatarPreview.setImageResource(avatarId);
        }
    }

    private void setupButtons() {
        Button saveButton = findViewById(R.id.button);
        Button viewButton = findViewById(R.id.button2);

        saveButton.setOnClickListener(v -> saveContact());
        viewButton.setOnClickListener(v -> openDetailsScreen());
    }

    private void saveContact() {
        String name = nameInput.getText().toString().trim();
        String dob = dobInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();

        if (!isValidInput(name, dob, email)) {
            return;
        }

        long insertedId = databaseHelper.insertDetails(name, dob, email, selectedAvatar);

        if (insertedId > 0) {
            Toast.makeText(this, "Saved successfully", Toast.LENGTH_SHORT).show();
            clearForm();
        } else {
            Toast.makeText(this, "Save failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isValidInput(String name, String dob, String email) {
        if (name.isEmpty()) {
            nameInput.setError("Name is required");
            nameInput.requestFocus();
            return false;
        }

        if (dob.isEmpty()) {
            dobInput.setError("Date of birth is required");
            dobInput.requestFocus();
            return false;
        }

        if (email.isEmpty()) {
            emailInput.setError("Email is required");
            emailInput.requestFocus();
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Please enter a valid email");
            emailInput.requestFocus();
            return false;
        }

        return true;
    }

    private void clearForm() {
        nameInput.setText("");
        dobInput.setText("");
        emailInput.setText("");
        avatarSpinner.setSelection(0);
        selectedAvatar = avatarList[0];
    }

    private void openDetailsScreen() {
        Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
        startActivity(intent);
    }
}