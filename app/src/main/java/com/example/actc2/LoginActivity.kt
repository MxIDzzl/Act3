package com.example.actc2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    private val usuarioCorrecto = "Dzul"
    private val passwordCorrecto = "Test"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val edUsuario = findViewById<EditText>(R.id.edUser)
        val edPassword = findViewById<EditText>(R.id.edPassword)
        val btnLogin = findViewById<Button>(R.id.btnlogin)

        btnLogin.setOnClickListener {
            val usuario = edUsuario.text.toString().trim()
            val password = edPassword.text.toString().trim()

            if (!validarLogin(usuario, password)){
                return@setOnClickListener

            }
            Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, MainActivity:: class.java)
            startActivity(intent)
            finish()
        }

    }
    private fun validarLogin(usuario: String, password: String): Boolean{
        if (usuario.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "Los datos no pieden estar en blanco", Toast.LENGTH_SHORT).show()
            return false

        }
        if (usuario != usuarioCorrecto || password != passwordCorrecto){
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            return false
        }
        return true

    }

}