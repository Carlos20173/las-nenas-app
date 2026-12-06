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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 30, 30, 30)

        val titulo = TextView(this)
        titulo.text = "LAS NENAS"
        titulo.textSize = 28f
        layout.addView(titulo)

        val mensaje = TextView(this)
        mensaje.text = "Sistema de ventas y control del negocio"
        mensaje.textSize = 18f
        layout.addView(mensaje)

        val direccion = EditText(this)
        direccion.hint = "Dirección del servidor"
        layout.addView(direccion)

        val boton = Button(this)
        boton.text = "CONECTAR"
        layout.addView(boton)

        val web = WebView(this)
        web.webViewClient = WebViewClient()
        web.settings.javaScriptEnabled = true
        layout.addView(web)

        boton.setOnClickListener {
            val url = direccion.text.toString().trim()
            if (url.isNotEmpty()) {
                web.loadUrl(url)
            }
        }

        setContentView(layout)
    }
}
