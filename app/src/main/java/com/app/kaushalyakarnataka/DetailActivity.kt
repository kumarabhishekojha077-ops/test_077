package com.app.kaushalyakarnataka

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*

class DetailActivity : AppCompatActivity() {

    private lateinit var service: Service
    private var workerPhone: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val img = findViewById<ImageView>(R.id.imgService)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val tvWorkerName = findViewById<TextView>(R.id.tvWorkerName)
        val btnBook = findViewById<Button>(R.id.btnBook)
        val btnCall = findViewById<Button>(R.id.btnCall)

        // ✅ Get service data
        service = intent.getSerializableExtra("service") as Service

        // ✅ Set UI
        tvTitle.text = service.title
        tvPrice.text = "₹${service.price}"
        tvCategory.text = service.category
        tvWorkerName.text = "👷 ${service.workerName}"

        Glide.with(this)
            .load(service.imageUrl)
            .into(img)

        // ✅ Control Book Button visibility based on role
        checkUserRole(btnBook)

        // 🔥 Load worker phone
        loadWorker()

        // 📦 Book service
        btnBook.setOnClickListener {
            bookService()
        }

        // 📞 Call worker
        btnCall.setOnClickListener {
            if (workerPhone.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:$workerPhone")
                startActivity(intent)
            } else {
                Toast.makeText(this, "Phone not available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ✅ SHOW BOOK BUTTON ONLY FOR CUSTOMER
    private fun checkUserRole(btnBook: Button) {
        val user = FirebaseAuth.getInstance().currentUser ?: return

        FirebaseFirestore.getInstance()
            .collection("users") // ⚠️ make sure this is lowercase
            .document(user.uid)
            .get()
            .addOnSuccessListener { doc ->
                val role = doc.getString("role")

                if (role == "worker") {
                    btnBook.visibility = View.GONE   // ❌ hide for workers
                } else {
                    btnBook.visibility = View.VISIBLE // ✅ show for customers
                }
            }
    }

    // 🔥 Get worker phone
    private fun loadWorker() {
        FirebaseFirestore.getInstance()
            .collection("workers")
            .document(service.workerId)
            .get()
            .addOnSuccessListener { doc ->
                workerPhone = doc.getString("phone") ?: ""
            }
    }

    // 📦 Booking logic
    private fun bookService() {
        val user = FirebaseAuth.getInstance().currentUser

        if (user == null) {
            Toast.makeText(this, "Login required", Toast.LENGTH_SHORT).show()
            return
        }

        val db = FirebaseFirestore.getInstance()

        db.collection("workers")
            .document(service.workerId)
            .get()
            .addOnSuccessListener { doc ->

                val booking = hashMapOf(
                    "userId" to user.uid,
                    "serviceTitle" to service.title,
                    "price" to service.price,
                    "category" to service.category,
                    "workerId" to service.workerId,
                    "workerName" to (doc.getString("name") ?: ""),
                    "workerPhone" to (doc.getString("phone") ?: ""),
                    "location" to "Your City",
                    "bookingDate" to SimpleDateFormat(
                        "dd MMM yyyy, hh:mm a",
                        Locale.getDefault()
                    ).format(Date()),
                    "timestamp" to System.currentTimeMillis()
                )

                db.collection("bookings")
                    .add(booking)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Booked ✅", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                    }
            }
    }
}