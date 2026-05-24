package com.example.proyecto_aplicacion.disenos.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.inicio.LoginActivity
import com.google.firebase.auth.FirebaseAuth

class PerfilFragment :
    Fragment(R.layout.fragment_perfil) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(
            view,
            savedInstanceState
        )



        val txtCorreo =
            view.findViewById<TextView>(
                R.id.txtCorreoPerfil
            )

        val btnCerrarSesion =
            view.findViewById<Button>(
                R.id.btnCerrarSesion
            )



        val usuario =
            FirebaseAuth
                .getInstance()
                .currentUser




        if (usuario != null) {

            txtCorreo.text =
                usuario.email
        }



        btnCerrarSesion.setOnClickListener {

            FirebaseAuth
                .getInstance()
                .signOut()



            val intent =
                Intent(
                    requireContext(),
                    LoginActivity::class.java
                )

            startActivity(intent)

            requireActivity().finish()
        }
    }
}