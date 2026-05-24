package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R

class AdminDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_admin_dashboard)



        val btnUsuarios =
            findViewById<Button>(R.id.btnUsuarios)

        val btnProductos =
            findViewById<Button>(R.id.btnProductos)

        val btnVentas =
            findViewById<Button>(R.id.btnVentas)





        btnUsuarios.setOnClickListener {

            val intent =
                Intent(
                    this,
                    UsuariosAdminActivity::class.java
                )

            startActivity(intent)

        }






        btnProductos.setOnClickListener {

            val intent =
                Intent(
                    this,
                    CrudProductosActivity::class.java
                )

            startActivity(intent)

        }






        btnVentas.setOnClickListener {

            val intent =
                Intent(
                    this,
                    VentasAdminActivity::class.java
                )

            startActivity(intent)

        }
    }
}