package com.hekadev.decofest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.hekadev.decofest.databinding.ActivityRegistroBinding

class RegistroActivity : AppCompatActivity() {
    private lateinit var  binding: ActivityRegistroBinding
    private lateinit var firebaseAuth: FirebaseAuth




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Inicializar sistema autenticacion Firebase
        firebaseAuth = FirebaseAuth.getInstance()

        // BOTON REGISTRARME
        binding.btnRegistrarse.setOnClickListener {
            val correo = binding.etEmailR.text.toString()
            val contrasenia = binding.etPasswordR.text.toString()
            val contrarepite = binding.etPasswordRepiteR.text.toString()
            val nombre = binding.etNombreR.text.toString()
            val apellido = binding.etApellido.text.toString()
            val telefono = binding.etTelefono.text.toString()

            if (correo.isNotEmpty() && contrasenia.isNotEmpty() && contrarepite.isNotEmpty() &&
                nombre.isNotEmpty() && apellido.isNotEmpty() && telefono.isNotEmpty()) {

                if (contrasenia == contrarepite) {

                    firebaseAuth.createUserWithEmailAndPassword(correo, contrasenia).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            val userId = firebaseAuth.currentUser?.uid
                            val db = FirebaseFirestore.getInstance()

                            //MAPA PARA GUARDAR DATOS FIRESTORE CLOUD

                            val usuario = hashMapOf(
                                "nombre" to nombre,
                                "apellido" to apellido,
                                "telefono" to telefono,
                                "correo" to correo
                            )

                            //VALIDACION PARA GUARDAR EN COLECCION USUARIOS
                            if (userId != null) {
                                db.collection("usuarios").document(userId).set(usuario)
                                    .addOnSuccessListener {

                                        Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show()
                                        binding.etNombreR.setText("")
                                        binding.etApellido.setText("")
                                        binding.etTelefono.setText("")
                                        binding.etEmailR.setText("")
                                        binding.etPasswordR.setText("")
                                        binding.etPasswordRepiteR.setText("")

                                    }
                                    .addOnFailureListener { e ->
                                        Toast.makeText(this, "Error al guardar datos: ${e.message}", Toast.LENGTH_SHORT).show()
                                    }
                            }
                        } else {
                            Toast.makeText(this, task.exception?.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Toast.makeText(this, "No coincide la contraseña.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Los campos no pueden estar vacíos.", Toast.LENGTH_SHORT).show()
            }
        }


        // IR A LOGIN
        binding.tvIraLogin.setOnClickListener {
            finish();
        }
    }
}