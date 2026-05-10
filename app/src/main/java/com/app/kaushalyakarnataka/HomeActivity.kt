package com.app.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ServiceAdapter
    private var serviceList = ArrayList<Service>()
    private var filteredList = ArrayList<Service>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnElectrician = findViewById<Button>(R.id.btnElectrician)
        val btnPlumber = findViewById<Button>(R.id.btnPlumber)
        val btnPainter = findViewById<Button>(R.id.btnPainter)
        val btnCleaner = findViewById<Button>(R.id.btnCleaner)
        val btnAddService = findViewById<Button>(R.id.btnAddService)
        val btnBookings = findViewById<Button>(R.id.btnBookings)

        recyclerView = findViewById(R.id.rvServices)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ServiceAdapter(filteredList)
        recyclerView.adapter = adapter

        // ✅ Hide both initially
        btnAddService.visibility = View.GONE
        btnBookings.visibility = View.GONE

        // ✅ Role-based UI
        val userId = FirebaseAuth.getInstance().currentUser?.uid

        if (userId != null) {
            FirebaseFirestore.getInstance()
                .collection("users") // ⚠️ MUST be lowercase
                .document(userId)
                .get()
                .addOnSuccessListener { doc ->

                    val role = doc.getString("role")

                    if (role == "worker") {
                        // 👷 Worker UI
                        btnAddService.visibility = View.VISIBLE
                        btnBookings.visibility = View.GONE
                    } else {
                        // 👤 Customer UI
                        btnAddService.visibility = View.GONE
                        btnBookings.visibility = View.VISIBLE
                    }
                }
        }

        // ✅ Button actions
        btnAddService.setOnClickListener {
            startActivity(Intent(this, AddServiceActivity::class.java))
        }

        btnBookings.setOnClickListener {
            startActivity(Intent(this, BookingsActivity::class.java))
        }

        // 🔥 Load services
        loadServices()

        // 🔍 Search
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                filter(text.toString())
            }
        })

        // 🎯 Category filters
        btnElectrician.setOnClickListener { filterByCategory("Electrician") }
        btnPlumber.setOnClickListener { filterByCategory("Plumber") }
        btnPainter.setOnClickListener { filterByCategory("Painter") }
        btnCleaner.setOnClickListener { filterByCategory("Cleaner") }
    }

    // 🔥 Load all services
    private fun loadServices() {
        FirebaseFirestore.getInstance()
            .collection("services")
            .get()
            .addOnSuccessListener { result ->
                serviceList.clear()

                for (doc in result) {
                    val service = doc.toObject(Service::class.java)
                    serviceList.add(service)
                }

                filteredList.clear()
                filteredList.addAll(serviceList)
                adapter.notifyDataSetChanged()
            }
    }

    // 🔍 Search filter
    private fun filter(text: String) {
        filteredList.clear()

        for (item in serviceList) {
            if (item.title.lowercase().contains(text.lowercase())) {
                filteredList.add(item)
            }
        }

        adapter.notifyDataSetChanged()
    }

    // 🎯 Category filter
    private fun filterByCategory(category: String) {
        filteredList.clear()

        for (item in serviceList) {
            if (item.category.equals(category, true)) {
                filteredList.add(item)
            }
        }

        adapter.notifyDataSetChanged()
    }
}