package com.app.kaushalyakarnataka

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class BookingsActivity : AppCompatActivity() {

    private val list = ArrayList<Booking>()
    private lateinit var adapter: BookingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bookings)

        val rv = findViewById<RecyclerView>(R.id.rvBookings)

        adapter = BookingAdapter(list)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        loadBookings()
    }

    private fun loadBookings() {
        val user = FirebaseAuth.getInstance().currentUser ?: return

        FirebaseFirestore.getInstance()
            .collection("bookings")
            .whereEqualTo("userId", user.uid)
            .get()
            .addOnSuccessListener {
                list.clear()

                for (doc in it) {
                    val booking = doc.toObject(Booking::class.java)
                        .copy(id = doc.id)

                    list.add(booking)
                }

                adapter.notifyDataSetChanged()
            }
    }
}