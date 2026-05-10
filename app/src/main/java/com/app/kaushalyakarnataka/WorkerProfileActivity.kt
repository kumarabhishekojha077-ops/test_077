package com.app.kaushalyakarnataka

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class WorkerProfileActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etExperience: EditText
    private lateinit var btnSave: Button

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_profile)

        etName = findViewById(R.id.etName)
        etPhone = findViewById(R.id.etPhone)
        etExperience = findViewById(R.id.etExperience)
        btnSave = findViewById(R.id.btnSave)

        loadProfile()

        btnSave.setOnClickListener {
            saveProfile()
        }
    }

    // 🔥 LOAD DATA FROM FIREBASE
    private fun loadProfile() {
        val user = auth.currentUser ?: return

        db.collection("Workers")
            .document(user.uid)
            .get()
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    etName.setText(doc.getString("name"))
                    etPhone.setText(doc.getString("phone"))
                    etExperience.setText(doc.getString("experience"))
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show()
            }
    }

    // 🔥 SAVE DATA TO FIREBASE
    private fun saveProfile() {
        val user = auth.currentUser

        if (user == null) {
            Toast.makeText(this, "Login required", Toast.LENGTH_SHORT).show()
            return
        }

        val name = etName.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val experience = etExperience.text.toString().trim()

        if (name.isEmpty() || phone.isEmpty() || experience.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val worker = hashMapOf(
            "name" to name,
            "phone" to phone,
            "experience" to experience,
            "userId" to user.uid
        )

        db.collection("workers")
            .document(user.uid) // 🔥 IMPORTANT: Use UID
            .set(worker)
            .addOnSuccessListener {
                Toast.makeText(this, "Profile Saved ✅", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}