package com.hekadev.decofest

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.hekadev.decofest.FragmentsNavigation.CreateFragment
import com.hekadev.decofest.FragmentsNavigation.HomeFragment
import com.hekadev.decofest.FragmentsNavigation.ProfileFragment
import com.hekadev.decofest.FragmentsNavigation.ServicesFragment

private lateinit var bottomNavigationView: BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        bottomNavigationView = findViewById(R.id.bottom_navigation)

        //Cargar fragment por defecto
        replaceFragment(HomeFragment())
        //Marcar el icono de "Inicio" como seleccionado por defecto
        bottomNavigationView.selectedItemId = R.id.bottom_home

// Configurar los clics del menú inferior
        bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when(menuItem.itemId){
                R.id.bottom_home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.bottom_servicios -> {
                    replaceFragment(ServicesFragment())
                    true
                }
                R.id.bottom_create -> {
                    replaceFragment(CreateFragment())
                    true
                }

                R.id.bottom_message -> {
                    replaceFragment(MessageFragment())
                    true
                }
                R.id.bottom_profile -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                else -> false
            }
         //
        }


    }

    //Funcion para cambiar los fragment
    private fun replaceFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction().replace(R.id.frame_container, fragment).commit()
    }
}