package com.example.shivafashionstudio

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.DressMaterialAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.DressMaterial
import com.google.android.material.chip.Chip
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DressMaterials : AppCompatActivity() {

    private var fullList = listOf<DressMaterial>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dress_materials)

        // Back button
        findViewById<ImageView>(R.id.dressback).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        recyclerView = findViewById(R.id.rvDressMaterials)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Filter chips
        findViewById<Chip>(R.id.chipPopular).setOnClickListener {
            showList(fullList.filter { it.sortOrder == "popular" })
        }
        findViewById<Chip>(R.id.chipPriceLowHigh).setOnClickListener {
            showList(fullList.sortedBy { it.price })
        }
        findViewById<Chip>(R.id.chipNewArrivals).setOnClickListener {
            showList(fullList.filter { it.sortOrder == "new" })
        }

        // Fetch from API
        RetrofitClient.instance.getDresses().enqueue(object : Callback<List<DressMaterial>> {
            override fun onResponse(
                call: Call<List<DressMaterial>>,
                response: Response<List<DressMaterial>>
            ) {
                if (response.isSuccessful) {
                    fullList = response.body()!!
                    showList(fullList)
                } else {
                    Toast.makeText(
                        this@DressMaterials,
                        "Error: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<List<DressMaterial>>, t: Throwable) {
                t.printStackTrace()
                Toast.makeText(
                    this@DressMaterials,
                    "Failed to load",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun showList(list: List<DressMaterial>) {
        recyclerView.adapter = DressMaterialAdapter(list) { item ->
            Toast.makeText(
                this,
                "View Details: ${item.title}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}