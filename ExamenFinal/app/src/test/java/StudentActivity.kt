class StudentActivity : AppCompatActivity() {
    private lateinit var adapter: EquipmentAdapter
    private val equipmentList = mutableListOf<Equipment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student)

        setupRecyclerView()
        loadEquipment()
    }

    private fun setupRecyclerView() {
        adapter = EquipmentAdapter(equipmentList) { equipment ->
            requestLoan(equipment)
        }
        findViewById<RecyclerView>(R.id.rvEquipment).adapter = adapter
        findViewById<RecyclerView>(R.id.rvEquipment).layoutManager = LinearLayoutManager(this)
    }

    private fun loadEquipment() {
        FirebaseFirestore.getInstance().collection("equipment")
            .get()
            .addOnSuccessListener { result ->
                equipmentList.clear()
                equipmentList.addAll(result.toObjects(Equipment::class.java))
                adapter.notifyDataSetChanged()
            }
    }

    private fun requestLoan(equipment: Equipment) {
        val loan = Loan(
            userId = FirebaseAuth.getInstance().currentUser?.uid ?: "",
            userName = "Current User", // Deberías obtener esto del usuario
            equipmentId = equipment.id,
            equipmentName = equipment.name,
            loanDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date()),
            returnDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(
                Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 7) }.time
            ),
            status = "pending"
        )

        FirebaseFirestore.getInstance().collection("loans")
            .add(loan)
            .addOnSuccessListener {
                Toast.makeText(this, "Solicitud enviada", Toast.LENGTH_SHORT).show()
            }
    }
}