package com.yamraaj.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
  private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
  private GradientDrawable shape(int color, int stroke, int radius) {
    GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius));
    if (stroke != 0) d.setStroke(dp(1), stroke); return d;
  }
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().setStatusBarColor(Color.rgb(8,12,18)); getWindow().setNavigationBarColor(Color.BLACK);
    LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
    root.setGravity(Gravity.CENTER); root.setPadding(dp(28), dp(24), dp(28), dp(24));
    root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{0xff080d14,0xff05080d}));
    LinearLayout panel = new LinearLayout(this); panel.setOrientation(LinearLayout.VERTICAL); panel.setGravity(Gravity.CENTER_HORIZONTAL);
    panel.setPadding(dp(24),dp(42),dp(24),dp(34)); panel.setBackground(shape(0xff0d141e,0xff65300e,28));
    TextView mark = new TextView(this); mark.setText("Y"); mark.setTextColor(0xffff7900); mark.setTextSize(66); mark.setTypeface(Typeface.DEFAULT_BOLD); mark.setGravity(Gravity.CENTER);
    TextView title = new TextView(this); title.setText("YAMRAAJ"); title.setTextColor(Color.WHITE); title.setTextSize(34); title.setTypeface(Typeface.DEFAULT_BOLD); title.setGravity(Gravity.CENTER); title.setPadding(0,dp(12),0,dp(8));
    TextView sub = new TextView(this); sub.setText("SECURE ACCESS"); sub.setTextColor(0xffaab4c1); sub.setTextSize(13); sub.setTypeface(Typeface.DEFAULT_BOLD); sub.setPadding(0,0,0,dp(34));
    EditText key = new EditText(this); key.setSingleLine(true); key.setHint("Enter your access key"); key.setHintTextColor(0xff8993a1); key.setTextColor(Color.WHITE); key.setTextSize(16); key.setPadding(dp(18),0,dp(18),0); key.setBackground(shape(0xff0b121b,0xff65300e,24));
    LinearLayout.LayoutParams field = new LinearLayout.LayoutParams(-1,dp(64)); field.bottomMargin=dp(20);
    Button login = new Button(this); login.setText("LOGIN"); login.setTextColor(Color.WHITE); login.setTextSize(16); login.setTypeface(Typeface.DEFAULT_BOLD); login.setBackground(shape(0xffff7900,0,40));
    login.setOnClickListener(v -> Toast.makeText(this,"Authentication is not configured yet. The original Beat Loader key/server was not recovered.",Toast.LENGTH_LONG).show());
    TextView note = new TextView(this); note.setText("YAMRAAJ • ACCESS PORTAL\nRestored interface preview — authentication pending"); note.setTextColor(0xff778392); note.setTextSize(11); note.setGravity(Gravity.CENTER); note.setPadding(0,dp(26),0,0);
    panel.addView(mark); panel.addView(title); panel.addView(sub); panel.addView(key,field); panel.addView(login,new LinearLayout.LayoutParams(-1,dp(64))); panel.addView(note);
    root.addView(panel,new LinearLayout.LayoutParams(-1,-2)); setContentView(root);
  }
}
