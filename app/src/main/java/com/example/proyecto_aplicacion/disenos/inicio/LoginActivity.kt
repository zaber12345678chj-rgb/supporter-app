package com.example.proyecto_aplicacion.disenos.inicio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.AdminDashboardActivity
import com.example.proyecto_aplicacion.disenos.HomeActivity
import com.example.proyecto_aplicacion.disenos.VendedorDashboardActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)
        

        val btnIngresar =
            findViewById<Button>(R.id.btnIngresar)


        val btnRegistro =
            findViewById<Button>(R.id.btnRegistro)


        val btnAdmin =
            findViewById<Button>(R.id.btnAdmin)


        val btnVendedor =
            findViewById<Button>(R.id.btnVendedor)


        val btnHuella =
            findViewById<Button>(R.id.btnHuella)

        val txtRecuperar =
            findViewById<TextView>(R.id.txtRecuperar)


        btnIngresar.setOnClickListener {

            val intent =
                Intent(this,
                    HomeActivity::class.java)

            startActivity(intent)

        }


        btnRegistro.setOnClickListener {

            val intent =
                Intent(this,
                    RegisterActivity::class.java)

            startActivity(intent)

        }


        btnAdmin.setOnClickListener {

            val intent =
                Intent(this,
                    AdminDashboardActivity::class.java)

            startActivity(intent)

        }


        btnVendedor.setOnClickListener {

            val intent =
                Intent(this,
                    VendedorDashboardActivity::class.java)

            startActivity(intent)

        }


        btnHuella.setOnClickListener {

            Toast.makeText(
                this,
                "Autenticación biométrica exitosa",
                Toast.LENGTH_SHORT
            ).show()

            val intent =
                Intent(this,
                    HomeActivity::class.java)

            startActivity(intent)

        }


        txtRecuperar.setOnClickListener {

            val intent =
                Intent(this,
                    ForgotPasswordActivity::class.java)

            startActivity(intent)

        }
    }
}