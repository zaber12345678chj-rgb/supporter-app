package com.example.proyecto_aplicacion.disenos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.firestore.FirebaseFirestore

class UsuariosAdminActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_usuarios_admin)

        firestore = FirebaseFirestore.getInstance()



        val etUid =
            findViewById<EditText>(R.id.etUidUsuario)

        val btnEliminar =
            findViewById<Button>(R.id.btnEliminarUsuario)



        btnEliminar.setOnClickListener {

            val uid =
                etUid.text.toString()

            if (uid.isEmpty()) {

                Toast.makeText(
                    this,
                    "Ingresa el UID",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                firestore.collection("usuarios")

                    .document(uid)

                    .delete()

                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Usuario eliminado",
                            Toast.LENGTH_LONG
                        ).show()

                        etUid.text.clear()
                    }

                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Error al eliminar",
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
        }
    }
}