package com.example.proyecto_aplicacion.disenos.inicio

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_forgot_password)

        val btnEnviar =
            findViewById<Button>(R.id.btnEnviarRecuperacion)

        btnEnviar.setOnClickListener {

            Toast.makeText(this,
                "Correo enviado",
                Toast.LENGTH_SHORT).show()

        }
    }
}