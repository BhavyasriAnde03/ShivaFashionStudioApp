package com.example.shivafashionstudio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.DressMaterial
import com.google.android.material.button.MaterialButton

class DressMaterialAdapter(
    private val list: List<DressMaterial>,
    private val onViewDetails: (DressMaterial) -> Unit
) : RecyclerView.Adapter<DressMaterialAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img = view.findViewById<ImageView>(R.id.imgDress)
        val name = view.findViewById<TextView>(R.id.txtName)
        val details = view.findViewById<TextView>(R.id.txtDetails)
        val price = view.findViewById<TextView>(R.id.txtPrice)
        val btnView = view.findViewById<MaterialButton>(R.id.btnViewDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dress_material, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.name.text = item.title
        holder.details.text = item.fabric
        holder.price.text = "₹${item.price.toInt()}"

        Glide.with(holder.itemView.context)
            .load("http://192.168.1.13:8080/" + item.imageUrl)
            .into(holder.img)

        holder.btnView.setOnClickListener {
            onViewDetails(item)
        }
    }

    override fun getItemCount(): Int = list.size
}