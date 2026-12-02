package com.smarthome.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;

public class MainActivity extends Activity {
    private WebView webView;
    private LinearLayout offlinePanel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int code, String desc, String url) {
                showOffline();
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                offlinePanel.setVisibility(View.GONE);
                webView.setVisibility(View.VISIBLE);
            }
        });
        webView.setWebChromeClient(new WebChromeClient());

        offlinePanel = new LinearLayout(this);
        offlinePanel.setOrientation(LinearLayout.VERTICAL);
        offlinePanel.setPadding(32, 48, 32, 32);
        TextView message = new TextView(this);
        message.setText("Connectez votre téléphone au Wi-Fi SmartHome-ESP32, puis réessayez.");
        message.setTextSize(18);
        Button retry = new Button(this);
        retry.setText("Réessayer");
        retry.setOnClickListener(v -> loadDashboard());
        offlinePanel.addView(message);
        offlinePanel.addView(retry);

        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        root.addView(offlinePanel, new LinearLayout.LayoutParams(-1, -2));
        setContentView(root);
        loadDashboard();
    }

    private void loadDashboard() {
        offlinePanel.setVisibility(View.VISIBLE);
        webView.setVisibility(View.VISIBLE);
        webView.loadUrl("http://192.168.4.1/");
    }

    private void showOffline() {
        offlinePanel.setVisibility(View.VISIBLE);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
