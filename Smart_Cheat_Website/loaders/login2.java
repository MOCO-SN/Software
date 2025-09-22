package com.joeliton.mods;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Show the custom dialog on startup
        showCustomDialog();
    }

    private void showCustomDialog() {
        // Create Dialog
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false); // Prevent closing when clicking outside
        dialog.setContentView(createDialogLayout());

        // Set Dialog Window Attributes (Size & Position)
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

        // Show Dialog
        dialog.show();
    }

    private View createDialogLayout() {
        // Dialog Main Layout (Centered)
        LinearLayout dialogLayout = new LinearLayout(this);
        dialogLayout.setOrientation(LinearLayout.VERTICAL);
        dialogLayout.setBackgroundColor(Color.BLACK);
        dialogLayout.setGravity(Gravity.CENTER);
        dialogLayout.setPadding(10, 0, 10, 0);

        // Title TextView (Fixed Width)
        TextView title = new TextView(this);
        title.setText("SMART CHEAT BYPASS V19");
        title.setTextSize(15);
        title.setTextColor(Color.YELLOW);
        title.setPadding(10, 0, 10, 0);
        title.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        title.setBackground(createGradientBackgroundTitle());

        // Set fixed width for title
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(800, 120);
        titleParams.setMargins(0, 20, 0, 20);
        title.setLayoutParams(titleParams);
        title.setGravity(Gravity.CENTER);

        // Create Buttons
        Button loginButton = createStyledButton("LOGIN");
//        Button registerButton = createStyledButton("REGISTER LICENSE");
        Button instagramButton = createStyledButton("INSTAGRAM");

//         Bottom Status Bar (Fixed Width)
//        TextView statusBar = new TextView(this);
//        statusBar.setText("Status: Ready");
//        statusBar.setTextSize(16);
//        statusBar.setTextColor(Color.WHITE);
//        statusBar.setPadding(20, 10, 20, 10);
//        statusBar.setBackground(createGradientBackground());

//         Set fixed width for status bar
//        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(800, 80);
//        statusParams.setMargins(0, 20, 0, 20);
//        statusBar.setLayoutParams(statusParams);
//        statusBar.setGravity(Gravity.CENTER);

        // Button Click Listeners
        loginButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, LibLoader.class);
            startActivity(intent);
        });

//        registerButton.setOnClickListener(view -> {
//            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://your-license-website.com"));
//            startActivity(browserIntent);
//        });

        instagramButton.setOnClickListener(view -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://instagram.com/yourprofile"));
            startActivity(browserIntent);
        });

        // Add Views to Dialog Layout
        dialogLayout.addView(title);
        dialogLayout.addView(loginButton);
//        dialogLayout.addView(registerButton);
        dialogLayout.addView(instagramButton);
//        dialogLayout.addView(statusBar);

        return dialogLayout;
    }

    // Method to create a button with gradient, border, and fixed width
    private Button createStyledButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(14);
        button.setBackground(createGradientBackground());

        // Set fixed width for buttons
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(1000, 100); // Width: 500px, Height: 120px
        params.setMargins(5, 10, 10, 20); // Add margin between buttons
        button.setLayoutParams(params);

        return button;
    }

    // Method to create gradient background (Black → Blue → Black)
    private GradientDrawable createGradientBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.BLACK, Color.BLUE, Color.BLACK} // Black to Blue to Black
        );
        gradientDrawable.setCornerRadius(10);
        gradientDrawable.setStroke(2, Color.WHITE); // White Border
        return gradientDrawable;
    }
    private GradientDrawable createGradientBackgroundTitle() {
        GradientDrawable gradientDrawable = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.BLACK, Color.BLUE, Color.BLACK} // Black to Blue to Black
        );
//        gradientDrawable.setCornerRadius(0);
//        gradientDrawable.setStroke(2, Color.WHITE); // White Border
        return gradientDrawable;
    }
}
