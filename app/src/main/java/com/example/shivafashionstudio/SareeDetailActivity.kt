package com.example.shivafashionstudio

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.adapter.SareeVariantAdapter
import com.example.shivafashionstudio.api.RetrofitClient
import com.example.shivafashionstudio.model.SareeVariant
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.widget.ImageView

class SareeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saree_detail)

        val sareeId = intent.getIntExtra("sareeId", 0)
        val sareeTitle = intent.getStringExtra("sareeTitle") ?: ""

        findViewById<TextView>(R.id.txtSareeTitle).text = sareeTitle

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.rvVariants)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        RetrofitClient.instance.getSareeVariants(sareeId)
            .enqueue(object : Callback<List<SareeVariant>> {
                override fun onResponse(
                    call: Call<List<SareeVariant>>,
                    response: Response<List<SareeVariant>>
                ) {
                    if (response.isSuccessful) {
                        val variants = response.body()!!
                        recyclerView.adapter = SareeVariantAdapter(variants) { variant ->
                            val intent = Intent(this@SareeDetailActivity, PlaceOrderEnquiry::class.java)
                            intent.putExtra("itemTitle", "$sareeTitle - ${variant.color}")
                            startActivity(intent)
                        }
                    }
                }

                override fun onFailure(call: Call<List<SareeVariant>>, t: Throwable) {
                    Toast.makeText(this@SareeDetailActivity, "Failed to load", Toast.LENGTH_SHORT).show()
                }
            })
    }
}