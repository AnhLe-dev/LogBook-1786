package com.example.lab3_comp1786;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private LinearLayout contactContainer;
    private TextView subtitleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        databaseHelper = new DatabaseHelper(this);
        contactContainer = findViewById(R.id.container);
        subtitleText = findViewById(R.id.detailsSubtitle);

        displayContacts();
    }

    private void displayContacts() {
        contactContainer.removeAllViews();

        String[][] contacts = databaseHelper.getAllDetailsArray();

        if (contacts.length == 0) {
            subtitleText.setText("No saved contacts yet");
            showEmptyMessage();
            return;
        }

        subtitleText.setText("You have " + contacts.length + " saved contact(s)");

        for (String[] contact : contacts) {
            String name = contact[0];
            String dob = contact[1];
            String email = contact[2];
            String avatar = contact[3];

            contactContainer.addView(createContactCard(name, dob, email, avatar));
        }
    }

    private LinearLayout createContactCard(String name, String dob, String email, String avatar) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        card.setBackground(createCardBackground());
        card.setElevation(dp(3));

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, dp(16));
        card.setLayoutParams(cardParams);

        LinearLayout topSection = new LinearLayout(this);
        topSection.setOrientation(LinearLayout.HORIZONTAL);
        topSection.setGravity(Gravity.CENTER_VERTICAL);

        ImageView avatarView = createAvatarView(avatar);

        LinearLayout infoSection = new LinearLayout(this);
        infoSection.setOrientation(LinearLayout.VERTICAL);

        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1f
        );
        infoParams.setMargins(dp(14), 0, 0, 0);
        infoSection.setLayoutParams(infoParams);

        infoSection.addView(createNameText(name));
        infoSection.addView(createInfoText("Date of birth: " + dob));
        infoSection.addView(createInfoText("Email: " + email));

        topSection.addView(avatarView);
        topSection.addView(infoSection);

        Button deleteButton = createDeleteButton(name, email);

        card.addView(topSection);
        card.addView(deleteButton);

        return card;
    }

    private ImageView createAvatarView(String avatar) {
        ImageView avatarView = new ImageView(this);

        LinearLayout.LayoutParams avatarParams = new LinearLayout.LayoutParams(dp(72), dp(72));
        avatarView.setLayoutParams(avatarParams);
        avatarView.setPadding(dp(8), dp(8), dp(8), dp(8));
        avatarView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        avatarView.setBackground(createAvatarBackground());

        int avatarId = getResources().getIdentifier(
                avatar == null ? "" : avatar.toLowerCase(),
                "drawable",
                getPackageName()
        );

        if (avatarId == 0) {
            avatarView.setImageResource(android.R.drawable.sym_def_app_icon);
        } else {
            avatarView.setImageResource(avatarId);
        }

        return avatarView;
    }

    private TextView createNameText(String name) {
        TextView textView = new TextView(this);
        textView.setText(name);
        textView.setTextColor(Color.parseColor("#111827"));
        textView.setTextSize(18);
        textView.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return textView;
    }

    private TextView createInfoText(String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextColor(Color.parseColor("#667085"));
        textView.setTextSize(14);
        textView.setPadding(0, dp(4), 0, 0);
        return textView;
    }

    private Button createDeleteButton(String name, String email) {
        Button deleteButton = new Button(this);
        deleteButton.setText("Delete");
        deleteButton.setAllCaps(false);
        deleteButton.setTextColor(Color.WHITE);
        deleteButton.setTextSize(14);
        deleteButton.setBackgroundColor(Color.parseColor("#D92D20"));

        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(48)
        );
        buttonParams.setMargins(0, dp(16), 0, 0);
        deleteButton.setLayoutParams(buttonParams);

        deleteButton.setOnClickListener(v -> deleteContact(name, email));

        return deleteButton;
    }

    private void deleteContact(String name, String email) {
        boolean isDeleted = databaseHelper.deleteContactByEmail(email);

        if (isDeleted) {
            Toast.makeText(this, "Deleted: " + name, Toast.LENGTH_SHORT).show();
            displayContacts();
        } else {
            Toast.makeText(this, "Delete failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void showEmptyMessage() {
        TextView emptyText = new TextView(this);
        emptyText.setText("There are no saved details to display.");
        emptyText.setTextColor(Color.parseColor("#667085"));
        emptyText.setTextSize(16);
        emptyText.setGravity(Gravity.CENTER);
        emptyText.setPadding(dp(16), dp(40), dp(16), dp(40));

        contactContainer.addView(emptyText);
    }

    private GradientDrawable createCardBackground() {
        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.WHITE);
        background.setCornerRadius(dp(18));
        background.setStroke(dp(1), Color.parseColor("#EAECF0"));
        return background;
    }

    private GradientDrawable createAvatarBackground() {
        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.parseColor("#EEF4FF"));
        background.setCornerRadius(dp(18));
        return background;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }
}