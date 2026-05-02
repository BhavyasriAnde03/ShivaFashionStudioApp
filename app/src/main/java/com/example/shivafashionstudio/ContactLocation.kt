package com.example.shivafashionstudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ContactLocation : AppCompatActivity() {

    private val phoneNumber = "7330880146" // 🔴 Replace with your number
    private val email = "shivafashion.ande@gmail.com" // 🔴 Replace with your email
    private val googleMapsUrl = "https://maps.app.goo.gl/3g9LNAAPu4aDFkqR8" // 🔴 Replace with your location https://maps.app.goo.gl/3g9LNAAPu4aDFkqR8
    private val facebookUrl = "https://www.facebook.com/yourpage" // 🔴 Replace
    private val instagramUrl = "https://www.instagram.com/shiva.maggamartistry" // 🔴 Replace https://www.instagram.com/shiva.maggamartistry

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_location)

        // Back button
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        // Call Us card
        findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardCall).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+$phoneNumber")
            startActivity(intent)
        }

        // WhatsApp card
        findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardWhatsapp).setOnClickListener {
            openWhatsApp("Hello Shiva Fashion Studio 👋\n\nI would like to know more about your services.")
        }

        // Open in Google Maps button
        findViewById<MaterialButton>(R.id.btnGoogleMaps).setOnClickListener {
            openUrl(googleMapsUrl)
        }

        // Directions button
        findViewById<MaterialButton>(R.id.btnDirections).setOnClickListener {
            openUrl(googleMapsUrl)
        }

        // Facebook button
        findViewById<MaterialButton>(R.id.btnFacebook).setOnClickListener {
            openUrl(facebookUrl)
        }

        // Instagram button
        findViewById<MaterialButton>(R.id.btnInstagram).setOnClickListener {
            openUrl(instagramUrl)
        }

        // Place Order Now button
        findViewById<MaterialButton>(R.id.btnPlaceOrder).setOnClickListener {
            startActivity(Intent(this, PlaceOrderEnquiry::class.java))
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

    private fun openUrl(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Cannot open link", Toast.LENGTH_SHORT).show()
        }
    }
}