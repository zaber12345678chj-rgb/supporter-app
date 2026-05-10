package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R

class CarritoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_carrito)

        val btnPago =
            findViewById<Button>(R.id.btnIrPago)

        btnPago.setOnClickListener {

            val intent =
                Intent(this,
                    PagoActivity::class.java)

            startActivity(intent)

        }
    }
}