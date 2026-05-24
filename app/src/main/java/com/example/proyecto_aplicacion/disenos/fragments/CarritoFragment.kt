package com.example.proyecto_aplicacion.disenos.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.PagoActivity
import com.google.firebase.firestore.FirebaseFirestore

class CarritoFragment : Fragment(R.layout.fragment_carrito) {

    private lateinit var firestore: FirebaseFirestore

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        firestore = FirebaseFirestore.getInstance()




        val txtProducto =
            view.findViewById<TextView>(R.id.txtProductoCarrito)

        val txtPrecio =
            view.findViewById<TextView>(R.id.txtPrecioCarrito)

        val txtTotal =
            view.findViewById<TextView>(R.id.txtTotalCarrito)

        val btnPagar =
            view.findViewById<Button>(R.id.btnPagar)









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

                    txtTotal.text = "Total: $$precio"
                }
            }









        btnPagar.setOnClickListener {

            val orden = hashMapOf(

                "estado" to "Compra realizada"
            )



            firestore.collection("ordenes")

                .add(orden)

                .addOnSuccessListener {

                    Toast.makeText(
                        requireContext(),
                        "Compra confirmada",
                        Toast.LENGTH_LONG
                    ).show()



                    val intent =
                        Intent(
                            requireContext(),
                            PagoActivity::class.java
                        )

                    startActivity(intent)
                }
        }
    }
}