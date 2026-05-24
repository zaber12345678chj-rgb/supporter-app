package com.example.proyecto_aplicacion.disenos.fragments

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import com.example.proyecto_aplicacion.R
import com.google.android.gms.location.LocationServices

class UbicacionFragment :
    Fragment(R.layout.fragment_ubicacion) {

    private lateinit var txtUbicacion:
            TextView



    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(
            view,
            savedInstanceState
        )



        txtUbicacion =
            view.findViewById(R.id.txtUbicacion)

        val btnUbicacion =
            view.findViewById<Button>(
                R.id.btnUbicacion
            )






        btnUbicacion.setOnClickListener {

            obtenerUbicacion()
        }
    }






    private fun obtenerUbicacion() {

        val fusedLocationClient =
            LocationServices
                .getFusedLocationProviderClient(
                    requireActivity()
                )






        if (
            ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            requestPermissions(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION
                ),
                100
            )

            return
        }






        fusedLocationClient.lastLocation

            .addOnSuccessListener { location ->

                if (location != null) {

                    val latitud =
                        location.latitude

                    val longitud =
                        location.longitude






                    txtUbicacion.text =

                        "Latitud: $latitud\n\n" +

                                "Longitud: $longitud"
                }
            }
    }
}