package com.example.shivafashionstudio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.SareeItem
import com.google.android.material.button.MaterialButton

class SareeAdapter(
    private val list: List<SareeItem>,
    private val onEnquireClick: (SareeItem) -> Unit,
    private val onItemClick: (SareeItem) -> Unit
) : RecyclerView.Adapter<SareeAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img = view.findViewById<ImageView>(R.id.imgSaree)
        val name = view.findViewById<TextView>(R.id.txtName)
        val fabric = view.findViewById<TextView>(R.id.txtFabric)
        val color = view.findViewById<TextView>(R.id.txtColor)
        val price = view.findViewById<TextView>(R.id.txtPrice)
        val enquire = view.findViewById<MaterialButton>(R.id.btnEnquire)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_saree, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.name.text = item.title
        holder.fabric.text = ""
        holder.color.text = item.category
        holder.price.text = "₹${item.minPrice.toInt()} - ₹${item.maxPrice.toInt()}"

        Glide.with(holder.itemView.context)
            .load("http://192.168.1.13:8080/" + item.thumbnailUrl)
            .into(holder.img)

        // Click card → go to variants/detail page
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

        // Click enquiry button
        holder.enquire.setOnClickListener {
            onEnquireClick(item)
        }
    }

    override fun getItemCount(): Int = list.size
}