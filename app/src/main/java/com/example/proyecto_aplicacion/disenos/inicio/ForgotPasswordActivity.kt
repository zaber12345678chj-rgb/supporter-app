package com.example.proyecto_aplicacion.disenos.inicio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.auth.FirebaseAuth

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_forgot_password)

        auth = FirebaseAuth.getInstance()



        val etCorreo =
            findViewById<EditText>(R.id.etCorreoRecuperacion)

        val btnEnviar =
            findViewById<Button>(R.id.btnEnviarRecuperacion)



        btnEnviar.setOnClickListener {

            val correo =
                etCorreo.text.toString()

            if (correo.isEmpty()) {

                Toast.makeText(
                    this,
                    "Ingresa un correo",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.sendPasswordResetEmail(correo)

                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            Toast.makeText(
                                this,
                                "Correo de recuperación enviado",
                                Toast.LENGTH_LONG
                            ).show()

                        } else {

                            Toast.makeText(
                                this,
                                "Error: ${task.exception?.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
            }
        }
    }
}