package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R

class ProductoDetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_producto_detalle)

        val btnCarrito =
            findViewById<Button>(R.id.btnAgregarCarrito)

        btnCarrito.setOnClickListener {

            val intent =
                Intent(this,
                    CarritoActivity::class.java)

            startActivity(intent)

        }
    }
}