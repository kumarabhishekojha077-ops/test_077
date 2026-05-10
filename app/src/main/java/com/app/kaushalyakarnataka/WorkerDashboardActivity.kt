package com.app.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class WorkerDashboardActivity : AppCompatActivity() {

    private val list = ArrayList<Booking>()
    private lateinit var adapter: WorkerBookingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_dashboard)

        val rv = findViewById<RecyclerView>(R.id.rvBookings)
        val tvTotal = findViewById<TextView>(R.id.tvTotalBookings)

        adapter = WorkerBookingAdapter(list)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        loadBookings(tvTotal)
    }

    private fun loadBookings(tvTotal: TextView) {

        val user = FirebaseAuth.getInstance().currentUser ?: return

        FirebaseFirestore.getInstance()
            .collection("bookings")
            .whereEqualTo("workerId", user.uid)
            .get()
            .addOnSuccessListener { result ->

                list.clear()

                for (doc in result) {
                    val booking = doc.toObject(Booking::class.java)
                    list.add(booking.copy(id = doc.id))
                }

                tvTotal.text = "Total Bookings: ${list.size}"
                adapter.notifyDataSetChanged()
            }
    }
}