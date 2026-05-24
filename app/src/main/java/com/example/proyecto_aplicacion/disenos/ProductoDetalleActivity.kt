package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.firestore.FirebaseFirestore

class ProductoDetalleActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    private var nombreProducto = ""

    private var precioProducto = ""

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_producto_detalle)

        firestore = FirebaseFirestore.getInstance()



        val txtNombre =
            findViewById<TextView>(R.id.txtNombreDetalle)

        val txtPrecio =
            findViewById<TextView>(R.id.txtPrecioDetalle)

        val txtDescripcion =
            findViewById<TextView>(R.id.txtDescripcionDetalle)

        val btnCarrito =
            findViewById<Button>(R.id.btnAgregarCarrito)






        // RECIBIR DATOS DEL PRODUCTO

        val nombre =
            intent.getStringExtra("nombre")

        val precio =
            intent.getStringExtra("precio")

        val descripcion =
            intent.getStringExtra("descripcion")



        nombreProducto = nombre ?: ""

        precioProducto = precio ?: ""






        txtNombre.text =
            nombre

        txtPrecio.text =
            "$ $precio"

        txtDescripcion.text =
            descripcion







        // AGREGAR AL CARRITO

        btnCarrito.setOnClickListener {

            val carrito = hashMapOf(

                "producto" to nombreProducto,

                "precio" to precioProducto
            )



            firestore.collection("carrito")

                .add(carrito)

                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Producto agregado al carrito",
                        Toast.LENGTH_LONG
                    ).show()



                    val intent =
                        Intent(
                            this,
                            CarritoActivity::class.java
                        )

                    startActivity(intent)
                }

                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Error al agregar al carrito",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}