package com.tuempresa.examenfinal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        // Verificar si el usuario ya está autenticado
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        val currentUser = auth.currentUser

        // Siempre ir al LoginActivity por ahora
        // (puedes cambiar esto después)
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}