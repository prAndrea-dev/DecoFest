package com.hekadev.decofest

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.hekadev.decofest.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    /** configurar app > build.gradle (Module: app) viewBinding

     Declarar variable binding con activity Main**/
    private lateinit var binding: ActivityMainBinding
    private lateinit var firebaseAuth: FirebaseAuth


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater) // associar binding con layout
        setContentView(binding.root) // binding para mostrar el layout

        //Inicializar sistema autenticación
        firebaseAuth = FirebaseAuth.getInstance()

        binding.btnLogin.setOnClickListener {
            //capturar datos de los inputs
            val correo = binding.etEmailLog.text.toString()
            val contrasenia = binding.etContrasenaLog.text.toString()

            //condicional - campos vacios
            if (correo.isNotEmpty() && contrasenia.isNotEmpty()) {

                firebaseAuth.signInWithEmailAndPassword(correo, contrasenia)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, HomeActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                        }
                    }
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
        binding.tvIraRegistro.setOnClickListener {
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
            finish()
        }

    }
}