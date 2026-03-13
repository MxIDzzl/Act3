package com.example.actc2

import android.graphics.drawable.Icon
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.core.text.ICUCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listaUsuarios = mutableListOf<Usuario_>()
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnDelete = findViewById<Button>(R.id.btnDelete)


        val edNombre = findViewById<EditText>(R.id.edNombre)
        val edNumero = findViewById<EditText>(R.id.edNumero)
        val edCorreo = findViewById<EditText>(R.id.editTextTextEmailAddress)
        val edBuscarCorreo = findViewById<EditText>(R.id.edBuscarCorreo)

        btnSave.setOnClickListener {
            val nombre = edNombre.text.toString().trim()
            val telefono = edNumero.text.toString().trim()
            val correo = edCorreo.text.toString().trim()


            if(!validarFormulario(nombre, correo, telefono)){
                return@setOnClickListener
            }
            val usuarioGuardado= Usuario_(nombre, correo, telefono)
            listaUsuarios.add(usuarioGuardado)




            Toast.makeText(this,"Datos guardados", Toast.LENGTH_SHORT).show()

            edNombre.text.clear()
            edNumero.text.clear()
            edCorreo.text.clear()

        }

        btnBuscar.setOnClickListener {
            val correoBuscado = edBuscarCorreo.text.toString().trim()

            if (correoBuscado.isBlank()){
                Toast.makeText(this, "El correo no puede estar vacio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usuarioEncontrado = listaUsuarios.find { it.correo == correoBuscado }

            if (usuarioEncontrado!=null){
                edNombre.setText(usuarioEncontrado.nombre)
                edNumero.setText(usuarioEncontrado.telefono)
                edCorreo.setText(usuarioEncontrado.correo)

                Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
             val correo = edCorreo.text.toString().trim()

            if (correo.isBlank()){
                Toast.makeText(this, "Ingresa un correo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var usuarioEncontradp = listaUsuarios.find {it.correo==correo}

            if (usuarioEncontradp!=null){
                listaUsuarios.remove(usuarioEncontradp)
                edNombre.text.clear()
                edNumero.text.clear()
                edCorreo.text.clear()
                Toast.makeText(this, "Usuario eliminado", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
            }

        }

    }

    private fun validarFormulario(nombre: String, correo: String, telefono: String): Boolean {
        if (nombre.isEmpty()) {
            Toast.makeText(this, "El nombre no puede estar vacio", Toast.LENGTH_SHORT).show()
            return false
        }
        if (telefono.length != 10) {
            Toast.makeText(this, "El telefono debe tener 10 dígitos", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!correo.contains("@")) {
            Toast.makeText(this, "El correo debe contener @", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

}