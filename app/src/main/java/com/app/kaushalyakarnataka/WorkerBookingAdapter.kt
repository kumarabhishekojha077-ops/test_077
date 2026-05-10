package com.app.kaushalyakarnataka

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class WorkerBookingAdapter(
    private val list: List<Booking>
) : RecyclerView.Adapter<WorkerBookingAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val category: TextView = view.findViewById(R.id.tvCategory)
        val location: TextView = view.findViewById(R.id.tvLocation)
        val date: TextView = view.findViewById(R.id.tvDate)
        val rating: RatingBar = view.findViewById(R.id.ratingBar)
        val btnCall: Button = view.findViewById(R.id.btnCall)
        val btnCancel: Button = view.findViewById(R.id.btnCancel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_worker_booking, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val b = list[position]

        holder.title.text = b.serviceTitle
        holder.price.text = "₹${b.price}"
        holder.category.text = b.category
        holder.location.text = "📍 ${b.location}"
        holder.date.text = "🕒 ${b.bookingDate}"
        holder.rating.rating = b.rating

        // 📞 CALL USER (dummy for now)
        holder.btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:1234567890") // replace with user phone if stored
            holder.itemView.context.startActivity(intent)
        }

        // ❌ CANCEL BOOKING
        holder.btnCancel.setOnClickListener {
            FirebaseFirestore.getInstance()
                .collection("bookings")
                .document(b.id)
                .delete()
        }
    }
}