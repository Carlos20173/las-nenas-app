package com.lasnenas.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var address: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 20, 20, 20)

        val title = TextView(this)
        title.text = "LAS NENAS"
        title.textSize = 26f
        layout.addView(title)

        address = EditText(this)
        address.hint = "Dirección del servidor"
        address.setSingleLine(true)
        address.setText(
            getPreferences(0).getString("server", "")
        )
        layout.addView(address)

        val connect = Button(this)
        connect.text = "CONECTAR"
        layout.addView(connect)

        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        connect.setOnClickListener {
            val url = address.text.toString().trim()
            if (url.isNotEmpty()) {
                getPreferences(0).edit()
                    .putString("server", url)
                    .apply()

                webView.loadUrl(url)
            }
        }

        setContentView(layout)
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
