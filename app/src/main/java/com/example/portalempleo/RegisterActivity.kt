package com.example.portalempleo

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.example.portalempleo.datos.Usuario

class RegisterActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase
    private lateinit var buttonRegister: Button
    private lateinit var textViewLogin: TextView
    private lateinit var spinnerRole: Spinner

    private lateinit var authStateListener: FirebaseAuth.AuthStateListener

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtApellido = findViewById<EditText>(R.id.txtApellido)
        val txtEmail = findViewById<EditText>(R.id.txtEmail)
        val txtPassword = findViewById<EditText>(R.id.txtPassword)
        val txtAniosExperiencia = findViewById<EditText>(R.id.txtAniosExperiencia)
        val txtTituloAcademico = findViewById<EditText>(R.id.txtTituloAcademico)
        spinnerRole = findViewById(R.id.spinnerRole)
        buttonRegister = findViewById(R.id.btnRegister)
        textViewLogin = findViewById(R.id.textViewLogin)

        buttonRegister.setOnClickListener {
            val nombre = txtNombre.text.toString().trim()
            val apellido = txtApellido.text.toString().trim()
            val email = txtEmail.text.toString().trim()
            val password = txtPassword.text.toString().trim()
            val rol = spinnerRole.selectedItem.toString()
            val aniosExp = txtAniosExperiencia.text.toString().toIntOrNull()
            val tituloAcad = txtTituloAcademico.text.toString().trim()

            if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() ||
                password.isEmpty() || rol.isEmpty() || aniosExp == null || tituloAcad.isEmpty()) {
                Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                register(nombre, apellido, email, password, rol, aniosExp, tituloAcad)
            }
        }

        textViewLogin.setOnClickListener {
            goToLogin()
        }

        checkUser()
    }

    private fun register(
        nombre: String,
        apellido: String,
        email: String,
        password: String,
        rol: String,
        aniosExp: Int,
        tituloAcad: String
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userId = auth.currentUser?.uid ?: return@addOnCompleteListener

                    val usuario = Usuario(
                        nombre = nombre,
                        apellido = apellido,
                        correo = email,
                        rol = rol,
                        anios_experiencia = aniosExp,
                        titulo_academico = tituloAcad
                    )

                    database.reference.child("usuarios").child(userId)
                        .setValue(usuario)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Error al guardar datos: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                        }
                }
            }.addOnFailureListener { exception ->
                Toast.makeText(this, exception.localizedMessage, Toast.LENGTH_LONG).show()
            }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        auth.addAuthStateListener(authStateListener)
    }

    override fun onPause() {
        super.onPause()
        auth.removeAuthStateListener(authStateListener)
    }

    private fun checkUser() {
        authStateListener = FirebaseAuth.AuthStateListener { auth ->
            if (auth.currentUser != null) {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
