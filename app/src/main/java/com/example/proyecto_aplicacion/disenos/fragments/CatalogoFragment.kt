package com.example.proyecto_aplicacion.disenos.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.adapters.ProductoAdapter
import com.google.firebase.firestore.FirebaseFirestore

class CatalogoFragment :
    Fragment(R.layout.fragment_catalogo) {

    private lateinit var recyclerProductos:
            RecyclerView

    private lateinit var firestore:
            FirebaseFirestore

    private lateinit var listaProductos:
            ArrayList<HashMap<String, String>>





    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(
            view,
            savedInstanceState
        )



        recyclerProductos =
            view.findViewById(R.id.recyclerProductos)

        firestore =
            FirebaseFirestore.getInstance()

        listaProductos =
            ArrayList()






        recyclerProductos.layoutManager =
            LinearLayoutManager(requireContext())






        firestore.collection("productos")

            .get()

            .addOnSuccessListener { result ->

                listaProductos.clear()

                for (document in result) {

                    val producto =
                        hashMapOf(

                            "nombre" to
                                    document.getString("nombre")
                                        .toString(),

                            "precio" to
                                    document.getString("precio")
                                        .toString()
                        )

                    listaProductos.add(producto)
                }






                val adapter =
                    ProductoAdapter(listaProductos)

                recyclerProductos.adapter =
                    adapter
            }
    }
}