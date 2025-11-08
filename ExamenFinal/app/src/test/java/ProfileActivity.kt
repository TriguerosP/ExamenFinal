package com.example.tuproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val btnSaveProfile: Button = findViewById(R.id.btnSaveProfile)
        btnSaveProfile.setOnClickListener {
            saveProfile()
        }
    }

    private fun saveProfile() {
        val etFullName: EditText = findViewById(R.id.etFullName)
        val etStudentId: EditText = findViewById(R.id.etStudentId)
        val etCareer: EditText = findViewById(R.id.etCareer)

        val fullName = etFullName.text.toString()
        val studentId = etStudentId.text.toString()
        val career = etCareer.text.toString()

        if (fullName.isEmpty() || studentId.isEmpty() || career.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser == null) {
            Toast.makeText(this, "Usuario no autenticado", Toast.LENGTH_SHORT).show()
            return
        }

        val user = User(
            id = currentUser.uid,
            email = currentUser.email ?: "",
            fullName = fullName,
            studentId = studentId,
            career = career,
            role = "student"
        )

        FirebaseFirestore.getInstance().collection("users")
            .document(user.id)
            .set(user)
            .addOnSuccessListener {
                Toast.makeText(this, "Perfil guardado exitosamente", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, StudentActivity::class.java)
                startActivity(intent)
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar perfil: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}