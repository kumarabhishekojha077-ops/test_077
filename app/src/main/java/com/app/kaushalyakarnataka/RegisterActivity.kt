package com.app.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()

        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)
        val roleSpinner = findViewById<Spinner>(R.id.spinnerRole)

        val roles = arrayOf("customer", "worker")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)
        roleSpinner.adapter = adapter

        registerBtn.setOnClickListener {

            val nameText = name.text.toString().trim()
            val emailText = email.text.toString().trim()
            val passText = password.text.toString().trim()
            val role = roleSpinner.selectedItem.toString()

            if (nameText.isEmpty() || emailText.isEmpty() || passText.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            registerUser(nameText, emailText, passText, role)
        }
    }

    private fun registerUser(name: String, email: String, password: String, role: String) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {

                val userId = auth.currentUser!!.uid

                val user = hashMapOf(
                    "name" to name,
                    "email" to email,
                    "role" to role
                )

                db.collection("users").document(userId).set(user)

                Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show()

                // ✅ FIXED NAVIGATION (NO CRASH)
                if (role == "worker") {
                    startActivity(Intent(this, WorkerProfileActivity::class.java))
                } else {
                    startActivity(Intent(this, HomeActivity::class.java))
                }

                finish()
            }
            .addOnFailureListener {
                if (it.message?.contains("already in use") == true) {
                    Toast.makeText(this, "Email already exists. Please login.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }
            }
    }
}