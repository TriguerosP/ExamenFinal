class EquipmentAdapter(
    private val equipmentList: List<Equipment>,
    private val onItemClick: (Equipment) -> Unit
) : RecyclerView.Adapter<EquipmentAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvEquipmentName)
        val tvDescription: TextView = view.findViewById(R.id.tvEquipmentDescription)
        val btnRequest: Button = view.findViewById(R.id.btnRequest)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val equipment = equipmentList[position]
        holder.tvName.text = equipment.name
        holder.tvDescription.text = equipment.description

        holder.btnRequest.isEnabled = equipment.available
        holder.btnRequest.setOnClickListener {
            onItemClick(equipment)
        }
    }

    override fun getItemCount() = equipmentList.size
}
