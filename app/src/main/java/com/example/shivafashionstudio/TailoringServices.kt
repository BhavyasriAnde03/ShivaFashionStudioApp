package com.example.shivafashionstudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.TailoringAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.TailoringItem
import com.google.android.material.button.MaterialButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TailoringServices : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tailoring_services)

        // Back button
        findViewById<ImageView>(R.id.tailorbtnBack).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        // WhatsApp button
        findViewById<MaterialButton>(R.id.btnWhatsapp).setOnClickListener {
            val message = """
        Hello Shiva Fashion Studio 👋
        
        I would like to book a tailoring appointment.
        Please let me know the availability.
    """.trimIndent()

            val url = "https://wa.me/7330880146?text=${Uri.encode(message)}"
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(url)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
            }
        }

        val recyclerView = findViewById<RecyclerView>(R.id.rvTailoringServices)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Fetch from API
        RetrofitClient.instance.getTailoringServices()
            .enqueue(object : Callback<List<TailoringItem>> {
                override fun onResponse(
                    call: Call<List<TailoringItem>>,
                    response: Response<List<TailoringItem>>
                ) {
                    if (response.isSuccessful) {
                        val list = response.body()!!
                        recyclerView.adapter = TailoringAdapter(list) { item ->
                            openWhatsApp(item.title)
                        }
                    }
                }

                override fun onFailure(call: Call<List<TailoringItem>>, t: Throwable) {
                    t.printStackTrace()
                    Toast.makeText(
                        this@TailoringServices,
                        "Failed to load services",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }

    private fun openWhatsApp(serviceName: String) {
        val phoneNumber = "91XXXXXXXXXX"
        val message = """
            Hello Shiva Fashion Studio 👋
            
            I would like to book the service:
            • $serviceName
            
            Please let me know the availability.
        """.trimIndent()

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