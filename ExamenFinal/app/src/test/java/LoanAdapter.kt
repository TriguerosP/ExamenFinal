package com.example.tuproyecto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LoanAdapter(
    private val loanList: List<Loan>,
    private val onActionClick: (Loan, String) -> Unit
) : RecyclerView.Adapter<LoanAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvUserName: TextView = view.findViewById(R.id.tvUserName)
        val tvEquipmentName: TextView = view.findViewById(R.id.tvEquipmentName)
        val tvLoanDate: TextView = view.findViewById(R.id.tvLoanDate)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnApprove: Button = view.findViewById(R.id.btnApprove)
        val btnReject: Button = view.findViewById(R.id.btnReject)
        val btnReturn: Button = view.findViewById(R.id.btnReturn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_loan, parent, false)  // Necesitarás crear este layout
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val loan = loanList[position]

        holder.tvUserName.text = "Usuario: ${loan.userName}"
        holder.tvEquipmentName.text = "Equipo: ${loan.equipmentName}"
        holder.tvLoanDate.text = "Préstamo: ${loan.loanDate}"
        holder.tvStatus.text = "Estado: ${loan.status}"

        // Mostrar/ocultar botones según el estado
        when (loan.status) {
            "pending" -> {
                holder.btnApprove.visibility = View.VISIBLE
                holder.btnReject.visibility = View.VISIBLE
                holder.btnReturn.visibility = View.GONE
            }
            "approved" -> {
                holder.btnApprove.visibility = View.GONE
                holder.btnReject.visibility = View.GONE
                holder.btnReturn.visibility = View.VISIBLE
            }
            else -> {
                holder.btnApprove.visibility = View.GONE
                holder.btnReject.visibility = View.GONE
                holder.btnReturn.visibility = View.GONE
            }
        }

        holder.btnApprove.setOnClickListener {
            onActionClick(loan, "approve")
        }
        holder.btnReject.setOnClickListener {
            onActionClick(loan, "reject")
        }
        holder.btnReturn.setOnClickListener {
            onActionClick(loan, "return")
        }
    }

    override fun getItemCount() = loanList.size
}