package com.example.proyecto_aplicacion.disenos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R

class VendedorDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_vendedor_dashboard)

        val btnProductos =
            findViewById<Button>(R.id.btnCrudProductos)

        val btnPedidos =
            findViewById<Button>(R.id.btnPedidos)

        val btnPerfil =
            findViewById<Button>(R.id.btnPerfilVendedor)



        btnProductos.setOnClickListener {

            val intent =
                Intent(this,
                    CrudProductosActivity::class.java)

            startActivity(intent)

        }



        btnPedidos.setOnClickListener {

            val intent =
                Intent(this,
                    PedidosActivity::class.java)

            startActivity(intent)

        }



        btnPerfil.setOnClickListener {

            val intent =
                Intent(this,
                    PerfilVendedorActivity::class.java)

            startActivity(intent)

        }
    }
}