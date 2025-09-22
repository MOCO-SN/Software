package com.joeliton.mods.smartcheat;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.joeliton.mods.R;

public class menu extends Service {

    private boolean isActivated = false;
    private boolean isBypassed = false;
    private boolean isAimbotOn = false;
    private boolean isHeadshotOn = false;
    private boolean isNoRecoilOn = false;
    private boolean isMenuVisible = false;
    private WindowManager windowManager;
    private LinearLayout floatingView;
    private LinearLayout menuLayout;
    private ImageView dragIcon;
    private WindowManager.LayoutParams params;

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        floatingView = new LinearLayout(this);
        floatingView.setOrientation(LinearLayout.VERTICAL);
        floatingView.setBackgroundColor(Color.TRANSPARENT);

        dragIcon = new ImageView(this);
        dragIcon.setImageResource(R.drawable.img);
        dragIcon.setBackgroundColor(Color.TRANSPARENT);

        dragIcon.setOnTouchListener(new FloatingTouchListener());
        dragIcon.setOnClickListener(view -> toggleMenu());

        menuLayout = new LinearLayout(this);
        menuLayout.setOrientation(LinearLayout.VERTICAL);
        menuLayout.setVisibility(View.GONE);
        menuLayout.setBackgroundColor(Color.BLACK);
        menuLayout.setPadding(20, 20, 20, 20);

        Button activateButton = createButton("ACTIVATE: OFF");
        Button bypassButton = createButton("BYPASS: OFF");
        Button aimbotButton = createButton("AIMBOT: OFF");
        Button headshotButton = createButton("HEAD 100%: OFF");
        Button recoilButton = createButton("NO RECOIL: OFF");
        Button closeButton = createButton("Close");

        menuLayout.addView(activateButton);
        menuLayout.addView(bypassButton);
        menuLayout.addView(aimbotButton);
        menuLayout.addView(headshotButton);
        menuLayout.addView(recoilButton);
        menuLayout.addView(closeButton);

        floatingView.addView(dragIcon);
        floatingView.addView(menuLayout);

        params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT);
        params.gravity = Gravity.TOP | Gravity.LEFT;
        params.x = 100;
        params.y = 100;

        windowManager.addView(floatingView, params);

        activateButton.setOnClickListener(view -> toggleFeature(activateButton, "ACTIVATE", isActivated = !isActivated));
        bypassButton.setOnClickListener(view -> toggleFeature(bypassButton, "BYPASS", isBypassed = !isBypassed));
        aimbotButton.setOnClickListener(view -> toggleFeature(aimbotButton, "AIMBOT", isAimbotOn = !isAimbotOn));
        headshotButton.setOnClickListener(view -> toggleFeature(headshotButton, "HEAD 100%", isHeadshotOn = !isHeadshotOn));
        recoilButton.setOnClickListener(view -> toggleFeature(recoilButton, "NO RECOIL", isNoRecoilOn = !isNoRecoilOn));
        closeButton.setOnClickListener(view -> stopSelf());
    }

    private Button createButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setBackgroundColor(Color.CYAN);
        button.setTextColor(Color.BLACK);
        button.setPadding(10, 10, 10, 10);
        button.setGravity(Gravity.CENTER);
        return button;
    }

    private void toggleFeature(Button button, String feature, boolean state) {
        button.setText(feature + ": " + (state ? "ON" : "OFF"));
    }

    private void toggleMenu() {
        isMenuVisible = !isMenuVisible;
        menuLayout.setVisibility(isMenuVisible ? View.VISIBLE : View.GONE);

        if (isMenuVisible) {
            params.y -= 300; // Move menu up above the icon
        } else {
            params.y += 300; // Restore original position
        }
        windowManager.updateViewLayout(floatingView, params);
    }

    private class FloatingTouchListener implements View.OnTouchListener {
        private int initialX, initialY;
        private float initialTouchX, initialTouchY;

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    initialX = params.x;
                    initialY = params.y;
                    initialTouchX = event.getRawX();
                    initialTouchY = event.getRawY();
                    return true;
                case MotionEvent.ACTION_MOVE:
                    params.x = initialX + (int) (event.getRawX() - initialTouchX);
                    params.y = initialY + (int) (event.getRawY() - initialTouchY);
                    windowManager.updateViewLayout(floatingView, params);
                    return true;
            }
            return false;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (floatingView != null) {
            windowManager.removeView(floatingView);
        }
    }
}
