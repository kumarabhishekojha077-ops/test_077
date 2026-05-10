package com.app.kaushalyakarnataka

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class BookingAdapter(private val list: MutableList<Booking>) :
    RecyclerView.Adapter<BookingAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val category: TextView = view.findViewById(R.id.tvCategory)
        val date: TextView = view.findViewById(R.id.tvDate)
        val location: TextView = view.findViewById(R.id.tvLocation)
        val worker: TextView = view.findViewById(R.id.tvWorker)
        val phone: TextView = view.findViewById(R.id.tvPhone)
        val btnCancel: Button = view.findViewById(R.id.btnCancel)
        val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.serviceTitle
        holder.price.text = "₹${item.price}"
        holder.category.text = item.category
        holder.date.text = "🕒 ${item.bookingDate}"
        holder.location.text = "📍 ${item.location}"
        holder.worker.text = "👷 ${item.workerName}"
        holder.phone.text = "📞 ${item.workerPhone}"

        // ❌ Cancel Booking
        holder.btnCancel.setOnClickListener {
            FirebaseFirestore.getInstance()
                .collection("bookings")
                .document(item.id)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(holder.itemView.context, "Cancelled", Toast.LENGTH_SHORT).show()
                    list.removeAt(position)
                    notifyItemRemoved(position)
                }
        }

        // ⭐ Rating
        holder.ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            FirebaseFirestore.getInstance()
                .collection("ratings")
                .add(
                    hashMapOf(
                        "bookingId" to item.id,
                        "workerId" to item.workerId,
                        "rating" to rating
                    )
                )
        }
    }
}