package com.example.shivafashionstudio

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.MaggamAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.MaggamItem
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.google.android.material.chip.Chip

class MaggamList : AppCompatActivity() {

    private var fullList = listOf<MaggamItem>()  // stores all items
    private lateinit var adapter: MaggamAdapter
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maggam_list)

        // Back button
        findViewById<ImageView>(R.id.maggamback).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        recyclerView = findViewById(R.id.rvDesigns)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Chip filters
        findViewById<Chip>(R.id.chipAll).setOnClickListener { filterList("all") }
        findViewById<Chip>(R.id.chipBridal).setOnClickListener { filterList("bridal") }
        findViewById<Chip>(R.id.chipSimple).setOnClickListener { filterList("simple") }
        findViewById<Chip>(R.id.chipHeavy).setOnClickListener { filterList("heavy") }

        // Fetch from API
        RetrofitClient.instance.getMaggamItems().enqueue(object : Callback<List<MaggamItem>> {
            override fun onResponse(
                call: Call<List<MaggamItem>>,
                response: Response<List<MaggamItem>>
            ) {
                if (response.isSuccessful) {
                    fullList = response.body()!!
                    showList(fullList)  // show all by default
                }
            }

            override fun onFailure(call: Call<List<MaggamItem>>, t: Throwable) {
                t.printStackTrace()
                Toast.makeText(this@MaggamList, "Failed to load data", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun filterList(tag: String) {
        if (tag == "all") {
            showList(fullList)
        } else {
            val filtered = fullList.filter { it.tag == tag }
            showList(filtered)
        }
    }

    private fun showList(list: List<MaggamItem>) {
        recyclerView.adapter = MaggamAdapter(list) { item ->
            val intent = Intent(this, PlaceOrderEnquiry::class.java)
            intent.putExtra("itemTitle", item.title)
            intent.putExtra("itemPrice", "₹${item.minPrice.toInt()} - ₹${item.maxPrice.toInt()}")
            startActivity(intent)
        }
    }
}