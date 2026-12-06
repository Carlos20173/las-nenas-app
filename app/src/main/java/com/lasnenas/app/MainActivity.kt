
package com.lasnenas.app

import android.app.Activity
import android.os.Bundle
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private lateinit var db: BaseDatos
    private lateinit var lista: TextView
    private lateinit var nombre: EditText
    private lateinit var codigo: EditText
    private lateinit var compra: EditText
    private lateinit var venta: EditText
    private lateinit var stock: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        db = BaseDatos(this)

        val pantalla = LinearLayout(this)
        pantalla.orientation = LinearLayout.VERTICAL
        pantalla.setPadding(24, 24, 24, 24)

        val scroll = ScrollView(this)
        scroll.addView(pantalla)

        val titulo = TextView(this)
        titulo.text = "LAS NENAS"
        titulo.textSize = 30f
        titulo.setPadding(0, 10, 0, 10)
        pantalla.addView(titulo)

        val subtitulo = TextView(this)
        subtitulo.text = "CONTROL DE PRODUCTOS Y STOCK"
        subtitulo.textSize = 18f
        pantalla.addView(subtitulo)

        nombre = campo("Nombre del producto", pantalla)
        codigo = campo("Código de barras (opcional)", pantalla)
        compra = campo("Precio de compra", pantalla)
        venta = campo("Precio de venta", pantalla)
        stock = campo("Cantidad inicial", pantalla)

        val boton = Button(this)
        boton.text = "GUARDAR PRODUCTO"
        pantalla.addView(boton)

        val encabezado = TextView(this)
        encabezado.text = "PRODUCTOS GUARDADOS"
        encabezado.textSize = 20f
        encabezado.setPadding(0, 25, 0, 10)
        pantalla.addView(encabezado)

        lista = TextView(this)
        lista.textSize = 16f
        pantalla.addView(lista)

        boton.setOnClickListener {
            guardarProducto()
        }

        actualizarLista()
        setContentView(scroll)
    }

    private fun campo(texto: String, pantalla: LinearLayout): EditText {
        val entrada = EditText(this)
        entrada.hint = texto
        pantalla.addView(
            entrada,
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        return entrada
    }

    private fun guardarProducto() {
        val n = nombre.text.toString().trim()
        val c = codigo.text.toString().trim()
        val pCompra = compra.text.toString().replace(",", ".").toDoubleOrNull()
        val pVenta = venta.text.toString().replace(",", ".").toDoubleOrNull()
        val cantidad = stock.text.toString().toIntOrNull()

        if (n.isEmpty() || pCompra == null ||
            pVenta == null || cantidad == null || cantidad < 0) {
            Toast.makeText(
                this,
                "Completá nombre, precios y cantidad correctamente",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val datos = ContentValues().apply {
            put("nombre", n)
            put("codigo", c)
            put("compra", pCompra)
            put("venta", pVenta)
            put("stock", cantidad)
        }

        db.writableDatabase.insert("productos", null, datos)

        nombre.text.clear()
        codigo.text.clear()
        compra.text.clear()
        venta.text.clear()
        stock.text.clear()

        actualizarLista()

        Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show()
    }

    private fun actualizarLista() {
        val cursor = db.readableDatabase.rawQuery(
            "SELECT nombre, codigo, compra, venta, stock FROM productos ORDER BY nombre",
            null
        )

        val texto = StringBuilder()

        while (cursor.moveToNext()) {
            texto.append("Producto: ${cursor.getString(0)}\n")
            texto.append("Código: ${cursor.getString(1)}\n")
            texto.append("Compra: $${cursor.getDouble(2)}\n")
            texto.append("Venta: $${cursor.getDouble(3)}\n")
            texto.append("Stock: ${cursor.getInt(4)} unidades\n")
            texto.append("------------------------\n")
        }

        cursor.close()

        lista.text = if (texto.isEmpty()) {
            "Todavía no hay productos cargados."
        } else {
            texto.toString()
        }
    }

    class BaseDatos(context: android.content.Context) :
        SQLiteOpenHelper(context, "LasNenas.db", null, 1) {

        override fun onCreate(db: SQLiteDatabase) {
            db.execSQL(
                """CREATE TABLE productos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    codigo TEXT,
                    compra REAL,
                    venta REAL,
                    stock INTEGER
                )"""
            )
        }

        override fun onUpgrade(
            db: SQLiteDatabase,
            oldVersion: Int,
            newVersion: Int
        ) {
        }
    }
}
