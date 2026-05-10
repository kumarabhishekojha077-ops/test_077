package com.app.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class WorkerProfileSetupActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_setup)

        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etSkills = findViewById<EditText>(R.id.etSkills)
        val etExperience = findViewById<EditText>(R.id.etExperience)
        val etPriceHour = findViewById<EditText>(R.id.etPriceHour)
        val etCity = findViewById<EditText>(R.id.etCity)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val user = auth.currentUser ?: return@setOnClickListener

            val worker = Worker(
                workerId = user.uid,
                name = user.email ?: "",
                email = user.email ?: "",
                phone = etPhone.text.toString(),

                category = etCategory.text.toString(),
                skills = etSkills.text.toString().split(","),

                experience = etExperience.text.toString().toIntOrNull() ?: 0,
                pricePerHour = etPriceHour.text.toString().toDoubleOrNull() ?: 0.0,

                city = etCity.text.toString()
            )

            db.collection("workers")
                .document(user.uid)
                .set(worker)
                .addOnSuccessListener {
                    Toast.makeText(this, "Profile Saved ✅", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, WorkerDashboardActivity::class.java))
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }
        }
    }
}