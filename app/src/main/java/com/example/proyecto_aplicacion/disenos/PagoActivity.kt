package com.example.proyecto_aplicacion.disenos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.firestore.FirebaseFirestore

class PagoActivity : AppCompatActivity() {

    private lateinit var firestore:
            FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_pago)

        firestore =
            FirebaseFirestore.getInstance()






        val etNombre =
            findViewById<EditText>(
                R.id.etNombreTitular
            )

        val etTarjeta =
            findViewById<EditText>(
                R.id.etNumeroTarjeta
            )

        val etFecha =
            findViewById<EditText>(
                R.id.etFecha
            )

        val etCVV =
            findViewById<EditText>(
                R.id.etCVV
            )

        val btnFinalizar =
            findViewById<Button>(
                R.id.btnFinalizar
            )






        btnFinalizar.setOnClickListener {

            val nombre =
                etNombre.text.toString()

            val tarjeta =
                etTarjeta.text.toString()

            val fecha =
                etFecha.text.toString()

            val cvv =
                etCVV.text.toString()






            if (
                nombre.isEmpty() ||
                tarjeta.isEmpty() ||
                fecha.isEmpty() ||
                cvv.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_LONG
                ).show()

            } else {






                val pago = hashMapOf(

                    "titular" to nombre,

                    "tarjeta" to tarjeta,

                    "fecha" to fecha,

                    "estado" to
                            "Pago aprobado"
                )






                firestore.collection("pagos")

                    .add(pago)

                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Pago realizado exitosamente",
                            Toast.LENGTH_LONG
                        ).show()

                        finish()
                    }

                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Error en el pago",
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
        }
    }
}