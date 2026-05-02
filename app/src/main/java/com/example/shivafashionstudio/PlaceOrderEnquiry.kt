package com.example.shivafashionstudio

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class PlaceOrderEnquiry : AppCompatActivity() {

    private val phoneNumber = "7330880146" // 🔴 Replace with your WhatsApp number

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_place_order_enquiry)

        // Get data passed from previous screen
        val serviceName = intent.getStringExtra("serviceName") ?: ""
        val servicePrice = intent.getStringExtra("servicePrice") ?: ""
        val itemTitle = intent.getStringExtra("itemTitle") ?: serviceName
        val itemPrice = intent.getStringExtra("itemPrice") ?: servicePrice

        // Back button
        findViewById<ImageView>(R.id.placeOrderbtnBack).setOnClickListener {
            finish()
        }

        // Category spinner
        val spinner = findViewById<Spinner>(R.id.spCategory)
        val categories = listOf(
            "Select a category",
            "Maggam Work Blouses",
            "Sarees Collection",
            "Dress Materials",
            "Tailoring Services"
        )
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        // Pre-fill category if coming from a specific service
        if (itemTitle.isNotEmpty()) {
            val index = categories.indexOfFirst {
                it.contains(itemTitle, ignoreCase = true)
            }
            if (index > 0) spinner.setSelection(index)
        }

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etRequirement = findViewById<EditText>(R.id.etRequirement)

        // Pre-fill requirement if coming from specific item
        if (itemTitle.isNotEmpty()) {
            etRequirement.setText("I am interested in: $itemTitle${if (itemPrice.isNotEmpty()) " ($itemPrice)" else ""}")
        }

        // Send Enquiry via WhatsApp button
        findViewById<MaterialButton>(R.id.btnSendWhatsapp).setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val category = spinner.selectedItem.toString()
            val requirement = etRequirement.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (phone.isEmpty() || phone.length != 10) {
                Toast.makeText(this, "Please enter valid 10 digit phone number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (category == "Select a category") {
                Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (requirement.isEmpty()) {
                Toast.makeText(this, "Please describe your requirement", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val message = """
                Hello Shiva Fashion Studio 👋
                
                New Enquiry Details:
                ━━━━━━━━━━━━━━━━
                👤 Name: $name
                📞 Phone: $phone
                🏷️ Category: $category
                📝 Requirement: $requirement
                ━━━━━━━━━━━━━━━━
                
                Please get back to me soon!
            """.trimIndent()

            openWhatsApp(message)
        }

        // Call button
        findViewById<MaterialButton>(R.id.btnCall).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+$phoneNumber")
            startActivity(intent)
        }

        // WhatsApp button
        findViewById<MaterialButton>(R.id.btnWhatsapp).setOnClickListener {
            val message = "Hello Shiva Fashion Studio 👋\n\nI would like to know more about your services."
            openWhatsApp(message)
        }
    }

    private fun openWhatsApp(message: String) {
        val url = "https://wa.me/$phoneNumber?text=${Uri.encode(message)}"
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }
}