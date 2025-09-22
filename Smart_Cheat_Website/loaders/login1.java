package com.joeliton.mods;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LibLoader extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lib_loader);

        // Show dialog on launch
        showCustomDialog();
    }

    private void showCustomDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setCancelable(false);

        // Create dialog layout with fixed width and height
        LinearLayout dialogLayout = new LinearLayout(this);
        dialogLayout.setLayoutParams(new LinearLayout.LayoutParams(
                1000, // Fixed width
                600  // Fixed height
        ));
        dialogLayout.setOrientation(LinearLayout.VERTICAL);
        dialogLayout.setPadding(50, 50, 50, 50);
        dialogLayout.setGravity(Gravity.CENTER);

        GradientDrawable border = new GradientDrawable();
        border.setColor(Color.BLACK);
        border.setCornerRadius(10);
        border.setStroke(5, Color.CYAN);
        dialogLayout.setBackground(border);

        // Create Title
        TextView title = new TextView(this);
        title.setText("SMART CHEAT V19");
        title.setTextColor(Color.CYAN);
        title.setTextSize(20);
        title.setGravity(Gravity.CENTER);
        dialogLayout.addView(title);

        // Create Subtitle
        TextView subtitle = new TextView(this);
        subtitle.setText("TELEGRAM: @mocosn");
        subtitle.setTextColor(Color.CYAN);
        subtitle.setGravity(Gravity.CENTER);
        dialogLayout.addView(subtitle);

        // Create Username Display
        TextView username = new TextView(this);
        username.setText("MOCO SN");
        username.setTextColor(Color.CYAN);
        username.setTextSize(18);
        username.setGravity(Gravity.CENTER);
        dialogLayout.addView(username);

        // Create Remember Me Checkbox
        CheckBox rememberMe = new CheckBox(this);
        rememberMe.setText("Remember me");
        rememberMe.setTextColor(Color.CYAN);
        dialogLayout.addView(rememberMe);

        // Create Button Style
        GradientDrawable buttonBorder = new GradientDrawable();
        buttonBorder.setColor(Color.CYAN);
        buttonBorder.setCornerRadius(15);
        buttonBorder.setStroke(3, Color.BLACK);

        // Create Login Button
        Button loginButton = new Button(this);
        loginButton.setText("LOGIN");
        loginButton.setTextColor(Color.WHITE);
        loginButton.setBackground(buttonBorder);
        dialogLayout.addView(loginButton);

        // Set click listener to dismiss dialog
//        loginButton.setOnClickListener(v -> dialog.dismiss());
        loginButton.setOnClickListener(view -> {
            Intent intent = new Intent(LibLoader.this, MainMenu.class);
            startActivity(intent);
        });
        // Create Get Key Button
        Button getKeyButton = new Button(this);
        getKeyButton.setText("TELEGRAM");
        getKeyButton.setTextColor(Color.WHITE);
        getKeyButton.setBackground(buttonBorder);
        dialogLayout.addView(getKeyButton);

        // Set click listener to open website
        getKeyButton.setOnClickListener(v -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://sachinsoft.surge.sh/Smart_Cheat_Website/index.html"));
            startActivity(browserIntent);
        });

        // Set the dialog view
        dialog.setContentView(dialogLayout);
        dialog.show();
    }
}