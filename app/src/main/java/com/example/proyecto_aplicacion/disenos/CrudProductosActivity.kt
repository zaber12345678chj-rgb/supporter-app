package com.example.proyecto_aplicacion.disenos

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.proyecto_aplicacion.R
import com.google.firebase.firestore.FirebaseFirestore

class CrudProductosActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    private lateinit var imgProducto: ImageView

    private var imageUri: Uri? = null

    companion object {

        const val PICK_IMAGE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_crud_productos)

        firestore = FirebaseFirestore.getInstance()



        val etNombre =
            findViewById<EditText>(R.id.etNombreProducto)

        val etPrecio =
            findViewById<EditText>(R.id.etPrecioProducto)

        val etDescripcion =
            findViewById<EditText>(R.id.etDescripcionProducto)

        val etIdProducto =
            findViewById<EditText>(R.id.etIdProducto)



        imgProducto =
            findViewById(R.id.imgProducto)



        val btnSeleccionarImagen =
            findViewById<Button>(R.id.btnSeleccionarImagen)

        val btnGuardar =
            findViewById<Button>(R.id.btnGuardarProducto)

        val btnBuscar =
            findViewById<Button>(R.id.btnBuscarProducto)

        val btnActualizar =
            findViewById<Button>(R.id.btnActualizarProducto)

        val btnEliminar =
            findViewById<Button>(R.id.btnEliminarProducto)



        btnSeleccionarImagen.setOnClickListener {

            val galleryIntent = Intent(

                Intent.ACTION_PICK,

                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            )

            startActivityForResult(
                galleryIntent,
                PICK_IMAGE
            )
        }

        btnGuardar.setOnClickListener {

            val nombre =
                etNombre.text.toString()

            val precio =
                etPrecio.text.toString()

            val descripcion =
                etDescripcion.text.toString()



            if (
                nombre.isEmpty() ||
                precio.isEmpty() ||
                descripcion.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val idProducto =
                    firestore.collection("productos")
                        .document().id



                val producto = hashMapOf(

                    "idProducto" to idProducto,
                    "nombre" to nombre,
                    "precio" to precio,
                    "descripcion" to descripcion
                )



                firestore.collection("productos")

                    .document(idProducto)

                    .set(producto)

                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Producto guardado",
                            Toast.LENGTH_LONG
                        ).show()

                        etIdProducto.setText(idProducto)

                        etNombre.text.clear()
                        etPrecio.text.clear()
                        etDescripcion.text.clear()

                    }

                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Error al guardar",
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
        }



        btnBuscar.setOnClickListener {

            val idProducto =
                etIdProducto.text.toString()

            firestore.collection("productos")

                .document(idProducto)

                .get()

                .addOnSuccessListener { document ->

                    if (document.exists()) {

                        etNombre.setText(
                            document.getString("nombre")
                        )

                        etPrecio.setText(
                            document.getString("precio")
                        )

                        etDescripcion.setText(
                            document.getString("descripcion")
                        )

                        Toast.makeText(
                            this,
                            "Producto encontrado",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }


        btnActualizar.setOnClickListener {

            val idProducto =
                etIdProducto.text.toString()

            val productoActualizado = hashMapOf(

                "nombre" to etNombre.text.toString(),
                "precio" to etPrecio.text.toString(),
                "descripcion" to etDescripcion.text.toString()
            )

            firestore.collection("productos")

                .document(idProducto)

                .update(productoActualizado as Map<String, Any>)

                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Producto actualizado",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }

        btnEliminar.setOnClickListener {

            val idProducto =
                etIdProducto.text.toString()

            firestore.collection("productos")

                .document(idProducto)

                .delete()

                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Producto eliminado",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }


    override fun onActivityResult(

        requestCode: Int,
        resultCode: Int,
        data: Intent?

    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (
            requestCode == PICK_IMAGE &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {

            imageUri = data.data

            imgProducto.setImageURI(imageUri)
        }
    }
}