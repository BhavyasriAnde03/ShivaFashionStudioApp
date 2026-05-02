package com.example.shivafashionstudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.ServiceAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.ServiceModel
import com.google.android.material.button.MaterialButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Home : AppCompatActivity() {

    private val phoneNumber = "7330880146" +
            "" // 🔴 Replace with your number

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // ✅ Call Now button
        findViewById<MaterialButton>(R.id.btnCall).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+$phoneNumber")
            startActivity(intent)
        }

        // ✅ WhatsApp button
        findViewById<MaterialButton>(R.id.btnWhatsapp).setOnClickListener {
            val message = "Hello Shiva Fashion Studio 👋\n\nI would like to know more about your services."
            val url = "https://wa.me/$phoneNumber?text=${Uri.encode(message)}"
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(url)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
            }
        }

        // Place Order button
        findViewById<MaterialButton>(R.id.btnEnquiry).setOnClickListener {
            startActivity(Intent(this, PlaceOrderEnquiry::class.java))
        }

        // Contact button
        findViewById<MaterialButton>(R.id.btnContact).setOnClickListener {
            startActivity(Intent(this, ContactLocation::class.java))
        }

        // RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        RetrofitClient.instance.getServices().enqueue(object : Callback<List<ServiceModel>> {
            override fun onResponse(
                call: Call<List<ServiceModel>>,
                response: Response<List<ServiceModel>>
            ) {
                if (response.isSuccessful) {
                    val list = response.body()!!
                    recyclerView.adapter = ServiceAdapter(list)
                }
            }

            override fun onFailure(call: Call<List<ServiceModel>>, t: Throwable) {
                t.printStackTrace()
            }
        })
    }
}