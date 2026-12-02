package com.drazad.cctv;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    private WebView web;
    private EditText input;
    private LinearLayout bar;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.BLACK);

        bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(24, 24, 24, 24);

        input = new EditText(this);
        input.setHint("IP:port, contoh 10.70.193.186:8080");
        input.setHintTextColor(Color.GRAY);
        input.setTextColor(Color.WHITE);
        input.setSingleLine(true);
        bar.addView(input, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        Button go = new Button(this);
        go.setText("Buka");
        bar.addView(go);

        Button full = new Button(this);
        full.setText("Penuh");
        bar.addView(full);

        web = new WebView(this);
        web.setBackgroundColor(Color.BLACK);
        web.getSettings().setJavaScriptEnabled(true);
        web.setWebViewClient(new WebViewClient());

        root.addView(bar);
        root.addView(web, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        setContentView(root);

        final SharedPreferences sp = getSharedPreferences("cctv", MODE_PRIVATE);
        String saved = sp.getString("addr", "");
        input.setText(saved);

        go.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String a = input.getText().toString().trim();
                if (a.isEmpty()) return;
                sp.edit().putString("addr", a).apply();
                if (!a.startsWith("http")) a = "http://" + a;
                web.loadUrl(a);
                InputMethodManager im =
                        (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                im.hideSoftInputFromWindow(input.getWindowToken(), 0);
            }
        });

        full.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                bar.setVisibility(View.GONE);
            }
        });

        if (!saved.isEmpty()) go.performClick();
    }

    @Override
    public void onBackPressed() {
        if (bar.getVisibility() == View.GONE) {
            bar.setVisibility(View.VISIBLE);
        } else {
            super.onBackPressed();
        }
    }
}
