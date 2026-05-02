package com.example.shivafashionstudio

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.SareeAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.SareeItem
import com.google.android.material.chip.Chip
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SareesList : AppCompatActivity() {

    private var fullList = listOf<SareeItem>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sarees_list)

        // Back button
        findViewById<ImageView>(R.id.sareesback).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        recyclerView = findViewById(R.id.rvSarees)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // ✅ Fix - use EditText since that's what your XML has
        val searchEditText = findViewById<android.widget.EditText>(R.id.searchView)
        searchEditText.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = fullList.filter {
                    it.title.contains(s ?: "", ignoreCase = true)
                }
                showList(filtered)
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        // Chip filters
        findViewById<Chip>(R.id.chipAll).setOnClickListener { showList(fullList) }
        findViewById<Chip>(R.id.chipSilk).setOnClickListener { filterList("silk") }
        findViewById<Chip>(R.id.chipCotton).setOnClickListener { filterList("cotton") }
        findViewById<Chip>(R.id.chipDesigner).setOnClickListener { filterList("designer") }
        findViewById<Chip>(R.id.chipBelow5000).setOnClickListener {
            showList(fullList.filter { it.minPrice < 5000 })
        }

        // Fetch from API
        RetrofitClient.instance.getSarees().enqueue(object : Callback<List<SareeItem>> {
            override fun onResponse(
                call: Call<List<SareeItem>>,
                response: Response<List<SareeItem>>
            ) {
                if (response.isSuccessful) {
                    fullList = response.body()!!
                    showList(fullList)
                }
            }

            override fun onFailure(call: Call<List<SareeItem>>, t: Throwable) {
                t.printStackTrace()
                Toast.makeText(this@SareesList, "Failed to load", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun filterList(category: String) {
        showList(fullList.filter { it.category == category })
    }

    private fun showList(list: List<SareeItem>) {
        recyclerView.adapter = SareeAdapter(
            list,
            onEnquireClick = { item ->
                val intent = Intent(this, PlaceOrderEnquiry::class.java)
                intent.putExtra("itemTitle", item.title)
                intent.putExtra("itemPrice", "₹${item.minPrice.toInt()} - ₹${item.maxPrice.toInt()}")
                startActivity(intent)
            },
            onItemClick = { item ->
                val intent = Intent(this, SareeDetailActivity::class.java)
                intent.putExtra("sareeId", item.sareeId)
                intent.putExtra("sareeTitle", item.title)
                startActivity(intent)
            }
        )
    }
}