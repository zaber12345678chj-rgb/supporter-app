package com.example.proyecto_aplicacion.disenos.inicio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()



        val etNombre =
            findViewById<EditText>(R.id.etNombre)

        val etCorreo =
            findViewById<EditText>(R.id.etCorreoRegistro)

        val etPassword =
            findViewById<EditText>(R.id.etPasswordRegistro)

        val btnCrearCuenta =
            findViewById<Button>(R.id.btnCrearCuenta)



        btnCrearCuenta.setOnClickListener {

            val nombre =
                etNombre.text.toString()

            val correo =
                etCorreo.text.toString()

            val password =
                etPassword.text.toString()



            if (nombre.isEmpty()
                || correo.isEmpty()
                || password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.createUserWithEmailAndPassword(
                    correo,
                    password
                )

                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            val usuario = hashMapOf(

                                "nombre" to nombre,
                                "correo" to correo,
                                "rol" to "cliente"
                            )

                            firestore.collection("usuarios")

                                .document(auth.currentUser!!.uid)

                                .set(usuario)

                                .addOnSuccessListener {

                                    Toast.makeText(
                                        this,
                                        "Usuario registrado correctamente",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    val intent = Intent(
                                        this,
                                        LoginActivity::class.java
                                    )

                                    startActivity(intent)
                                    finish()
                                }

                                .addOnFailureListener {

                                    Toast.makeText(
                                        this,
                                        "Error al guardar usuario",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }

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