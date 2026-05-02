package com.example.shivafashionstudio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.SareeVariant
import com.google.android.material.button.MaterialButton

class SareeVariantAdapter(
    private val list: List<SareeVariant>,
    private val onEnquireClick: (SareeVariant) -> Unit
) : RecyclerView.Adapter<SareeVariantAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgVariant)
        val color: TextView = view.findViewById(R.id.txtColor)
        val btnEnquire: MaterialButton = view.findViewById(R.id.btnEnquire)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_saree_variant, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.color.text = item.color

        Glide.with(holder.itemView.context)
            .load("http://192.168.1.13:8080/" + item.imageUrl)
            .into(holder.img)

        holder.btnEnquire.setOnClickListener {
            onEnquireClick(item)
        }
    }
}