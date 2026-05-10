package com.app.kaushalyakarnataka

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AddServiceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_service)

        val etName = findViewById<EditText>(R.id.etName)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etImageUrl = findViewById<EditText>(R.id.etImageUrl)
        val btnSave = findViewById<Button>(R.id.btnAdd)

        btnSave.setOnClickListener {

            val title = etName.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val price = etPrice.text.toString().toDoubleOrNull()
            val imageUrl = etImageUrl.text.toString().trim()

            if (title.isEmpty() || category.isEmpty() || price == null) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!imageUrl.startsWith("http")) {
                Toast.makeText(this, "Enter valid image URL", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = FirebaseAuth.getInstance().currentUser
            if (user == null) {
                Toast.makeText(this, "Login required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = FirebaseFirestore.getInstance()

            db.collection("workers")
                .document(user.uid)
                .get()
                .addOnSuccessListener { doc ->

                    val workerName = doc.getString("name") ?: "Unknown"

                    val service = hashMapOf(
                        "title" to title,
                        "category" to category,
                        "price" to price,
                        "imageUrl" to imageUrl,
                        "workerId" to user.uid,
                        "workerName" to workerName
                    )

                    db.collection("services")
                        .add(service)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Service Added ✅", Toast.LENGTH_SHORT).show()
                            finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                        }
                }
        }
    }
}