package com.example.proyecto_aplicacion.disenos.inicio

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.AdminDashboardActivity
import com.example.proyecto_aplicacion.disenos.HomeActivity
import com.example.proyecto_aplicacion.disenos.VendedorDashboardActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        firestore = FirebaseFirestore.getInstance()






        val etCorreo =
            findViewById<EditText>(R.id.etCorreo)

        val etPassword =
            findViewById<EditText>(R.id.etPassword)






        val btnIngresar =
            findViewById<Button>(R.id.btnIngresar)

        val btnRegistro =
            findViewById<Button>(R.id.btnRegistro)

        val btnAdmin =
            findViewById<Button>(R.id.btnAdmin)

        val btnVendedor =
            findViewById<Button>(R.id.btnVendedor)

        val btnHuella =
            findViewById<Button>(R.id.btnHuella)

        val txtRecuperar =
            findViewById<TextView>(R.id.txtRecuperar)








        btnAdmin.visibility = View.GONE

        btnVendedor.visibility = View.GONE








        btnIngresar.setOnClickListener {

            val correo =
                etCorreo.text.toString()

            val password =
                etPassword.text.toString()






            if (
                correo.isEmpty() ||
                password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.signInWithEmailAndPassword(
                    correo,
                    password
                )

                    .addOnCompleteListener(this) { task ->

                        if (task.isSuccessful) {

                            val uid =
                                auth.currentUser!!.uid






                            firestore.collection("usuarios")

                                .document(uid)

                                .get()

                                .addOnSuccessListener { document ->

                                    if (document.exists()) {

                                        val rol =
                                            document.getString("rol")






                                        when (rol) {

                                            "admin" -> {

                                                startActivity(
                                                    Intent(
                                                        this,
                                                        AdminDashboardActivity::class.java
                                                    )
                                                )
                                            }






                                            "vendedor" -> {

                                                startActivity(
                                                    Intent(
                                                        this,
                                                        VendedorDashboardActivity::class.java
                                                    )
                                                )
                                            }






                                            else -> {

                                                startActivity(
                                                    Intent(
                                                        this,
                                                        HomeActivity::class.java
                                                    )
                                                )
                                            }
                                        }

                                        finish()

                                    } else {

                                        Toast.makeText(
                                            this,
                                            "Usuario no encontrado",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }

                        } else {

                            Toast.makeText(
                                this,
                                "Correo o contraseña incorrectos",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
            }
        }








        btnRegistro.setOnClickListener {

            val intent =
                Intent(
                    this,
                    RegisterActivity::class.java
                )

            startActivity(intent)

        }








        btnHuella.setOnClickListener {

            val executor =
                ContextCompat.getMainExecutor(this)






            val biometricPrompt =

                BiometricPrompt(

                    this,

                    executor,

                    object :
                        BiometricPrompt
                        .AuthenticationCallback() {

                        override fun onAuthenticationSucceeded(
                            result:
                            BiometricPrompt
                            .AuthenticationResult
                        ) {

                            super.onAuthenticationSucceeded(
                                result
                            )






                            Toast.makeText(
                                this@LoginActivity,
                                "Huella verificada",
                                Toast.LENGTH_LONG
                            ).show()






                            startActivity(

                                Intent(
                                    this@LoginActivity,
                                    HomeActivity::class.java
                                )
                            )
                        }






                        override fun onAuthenticationFailed() {

                            super.onAuthenticationFailed()

                            Toast.makeText(
                                this@LoginActivity,
                                "Huella incorrecta",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                )






            val promptInfo =

                BiometricPrompt
                    .PromptInfo.Builder()

                    .setTitle(
                        "Inicio biométrico"
                    )

                    .setSubtitle(
                        "Usa tu huella para ingresar"
                    )

                    .setNegativeButtonText(
                        "Cancelar"
                    )

                    .build()






            biometricPrompt.authenticate(
                promptInfo
            )
        }








        txtRecuperar.setOnClickListener {

            val intent =
                Intent(
                    this,
                    ForgotPasswordActivity::class.java
                )

            startActivity(intent)

        }
    }
}