package com.example.shivafashionstudio.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.ServiceModel

import android.content.Intent
import com.example.shivafashionstudio.MaggamList
import com.example.shivafashionstudio.SareesList
import com.example.shivafashionstudio.DressMaterials
import com.example.shivafashionstudio.TailoringServices

class ServiceAdapter(private val list: List<ServiceModel>) :
    RecyclerView.Adapter<ServiceAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgService)
        val name: TextView = view.findViewById(R.id.txtName)
        val desc: TextView = view.findViewById(R.id.txtDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        Log.d("LIST_SIZE", list.size.toString()) // 🔥 Debug
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        Log.d("DATA_CHECK", "Name=${item.name}, Desc=${item.description}")

        holder.name.text = item.name
        holder.desc.text = item.description

        val imageUrl = "http://192.168.1.13:8080/" + item.imageUrl

        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .into(holder.img)


        // ✅ ADD THIS - click navigation
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = when (item.serviceId) {
                1 -> Intent(context, MaggamList::class.java)
                2 -> Intent(context, SareesList::class.java)
                3 -> Intent(context, DressMaterials::class.java)
                4 -> Intent(context, TailoringServices::class.java)
                else -> null
            }
            intent?.let { context.startActivity(it) }
        }
    }
}