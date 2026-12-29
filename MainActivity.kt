package com.example.chessliveassistant

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val title = TextView(this)
        title.text = "♟ CHESS LIVE ASSISTANT"
        title.textSize = 20f
        title.setPadding(16, 16, 16, 16)
        layout.addView(title)

        val analysisButton = Button(this)
        analysisButton.text = "Buka Analisis Catur"
        layout.addView(analysisButton)

        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()

        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        analysisButton.setOnClickListener {
            webView.loadUrl("https://lichess.org/analysis")
        }

        setContentView(layout)
        webView.loadUrl("https://lichess.org")
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}