package com.example.tuproyecto

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class AdminActivity : AppCompatActivity() {
    private lateinit var adapter: LoanAdapter
    private val loanList = mutableListOf<Loan>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)  // Asegúrate de tener este layout

        setupRecyclerView()
        loadLoans()
    }

    private fun setupRecyclerView() {
        adapter = LoanAdapter(loanList) { loan, action ->
            when (action) {
                "approve" -> updateLoanStatus(loan, "approved")
                "reject" -> updateLoanStatus(loan, "rejected")
                "return" -> updateLoanStatus(loan, "returned")
            }
        }

        val recyclerView: RecyclerView = findViewById(R.id.rvLoans)  // Corregido
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun loadLoans() {
        FirebaseFirestore.getInstance().collection("loans")
            .addSnapshotListener { value, error ->
                loanList.clear()
                if (value != null) {
                    loanList.addAll(value.toObjects(Loan::class.java))
                }
                adapter.notifyDataSetChanged()  // Corregido
            }
    }

    private fun updateLoanStatus(loan: Loan, status: String) {
        FirebaseFirestore.getInstance().collection("loans")
            .document(loan.id)
            .update("status", status)
            .addOnSuccessListener {
                Toast.makeText(this, "Estado actualizado", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show()
            }
    }
}