package com.example.proyecto_aplicacion.disenos

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.proyecto_aplicacion.R
import com.google.android.gms.location.LocationServices

class UbicacionActivity : AppCompatActivity() {

    private lateinit var txtUbicacion: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ubicacion)






        txtUbicacion =
            findViewById(R.id.txtUbicacion)

        val btnUbicacion =
            findViewById<Button>(R.id.btnUbicacion)






        btnUbicacion.setOnClickListener {

            obtenerUbicacion()
        }
    }




    private fun obtenerUbicacion() {

        val fusedLocationClient =
            LocationServices
                .getFusedLocationProviderClient(this)





        if (
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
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