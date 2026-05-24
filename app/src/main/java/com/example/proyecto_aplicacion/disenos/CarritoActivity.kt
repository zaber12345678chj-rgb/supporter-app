package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.google.firebase.firestore.FirebaseFirestore

class CarritoActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_carrito)

        firestore = FirebaseFirestore.getInstance()



        val txtProducto =
            findViewById<TextView>(R.id.txtProductoCarrito)

        val txtPrecio =
            findViewById<TextView>(R.id.txtPrecioCarrito)

        val btnPago =
            findViewById<Button>(R.id.btnIrPago)







        // LEER PRODUCTO DEL CARRITO

        firestore.collection("carrito")

            .limit(1)

            .get()

            .addOnSuccessListener { result ->

                for (document in result) {

                    val producto =
                        document.getString("producto")

                    val precio =
                        document.getString("precio")



                    txtProducto.text = producto

                    txtPrecio.text = "$ $precio"
                }
            }









        btnPago.setOnClickListener {

            val orden = hashMapOf(

                "estado" to "Compra realizada"
            )



            firestore.collection("ordenes")

                .add(orden)

                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Compra confirmada",
                        Toast.LENGTH_LONG
                    ).show()

                    val intent =
                        Intent(
                            this,
                            PagoActivity::class.java
                        )

                    startActivity(intent)
                }
        }
    }
}