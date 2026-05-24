package com.example.proyecto_aplicacion.disenos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.fragments.CarritoFragment
import com.example.proyecto_aplicacion.disenos.fragments.CatalogoFragment
import com.example.proyecto_aplicacion.disenos.fragments.InicioFragment
import com.example.proyecto_aplicacion.disenos.fragments.MarcadoresFragment
import com.example.proyecto_aplicacion.disenos.fragments.PerfilFragment
import com.example.proyecto_aplicacion.disenos.fragments.UbicacionFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)








        supportFragmentManager.commit {

            replace(
                R.id.frameContainer,
                InicioFragment()
            )
        }








        val bottomNavigation =
            findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )



        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {







                R.id.menu_inicio -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            InicioFragment()
                        )
                    }

                    true
                }








                R.id.menu_tienda -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            CatalogoFragment()
                        )
                    }

                    true
                }








                R.id.menu_carrito -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            CarritoFragment()
                        )
                    }

                    true
                }






                // UBICACION

                R.id.menu_ubicacion -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            UbicacionFragment()
                        )
                    }

                    true
                }







                R.id.menu_perfil -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            PerfilFragment()
                        )
                    }

                    true
                }






                else -> false
            }
        }








        val navigationView =
            findViewById<NavigationView>(
                R.id.navigationView
            )



        navigationView.setNavigationItemSelectedListener {

            when (it.itemId) {





                R.id.nav_inicio -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            InicioFragment()
                        )
                    }

                    true
                }






                R.id.nav_marcadores -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            MarcadoresFragment()
                        )
                    }

                    true
                }






                R.id.nav_equipos -> {

                    supportFragmentManager.commit {

                        replace(
                            R.id.frameContainer,
                            PerfilFragment()
                        )
                    }

                    true
                }






                else -> false
            }
        }
    }
}