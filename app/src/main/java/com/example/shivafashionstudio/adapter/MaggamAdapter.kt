package com.example.shivafashionstudio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.MaggamItem
import com.google.android.material.button.MaterialButton

class MaggamAdapter(
    private val list: List<MaggamItem>,
    private val onEnquiryClick: (MaggamItem) -> Unit
) : RecyclerView.Adapter<MaggamAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgDesign)
        val tag: TextView = view.findViewById(R.id.txtTag)
        val title: TextView = view.findViewById(R.id.txtTitle)
        val price: TextView = view.findViewById(R.id.txtPrice)
        val btnEnquiry: MaterialButton = view.findViewById(R.id.btnEnquiry)
        val btnShare: ImageButton = view.findViewById(R.id.btnShare)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            // ✅ Fix - use your actual layout file name
            .inflate(R.layout.item_maggam_design, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.tag.text = item.tag

        // ✅ Format price from DECIMAL values
        holder.price.text = "₹${item.minPrice.toInt()} - ₹${item.maxPrice.toInt()}"

        val imageUrl = "http://192.168.1.13:8080/" + item.imageUrl
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .into(holder.img)

        holder.btnEnquiry.setOnClickListener {
            onEnquiryClick(item)
        }
    }
}