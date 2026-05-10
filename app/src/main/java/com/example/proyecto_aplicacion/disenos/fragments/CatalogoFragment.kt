package com.example.proyecto_aplicacion.disenos.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.ProductoDetalleActivity

class CatalogoFragment : Fragment(R.layout.fragment_catalogo) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnProducto =
            view.findViewById<Button>(R.id.btnVerProducto)

        btnProducto.setOnClickListener {

            val intent =
                Intent(requireContext(),
                    ProductoDetalleActivity::class.java)

            startActivity(intent)

        }
    }
}