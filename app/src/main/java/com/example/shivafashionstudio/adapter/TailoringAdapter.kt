package com.example.shivafashionstudio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.shivafashionstudio.R
import com.example.shivafashionstudio.model.TailoringItem
import com.google.android.material.button.MaterialButton
import android.content.Intent
import com.example.shivafashionstudio.PlaceOrderEnquiry


class TailoringAdapter(
    private val list: List<TailoringItem>,
    private val onBookClick: (TailoringItem) -> Unit
) : RecyclerView.Adapter<TailoringAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtTitle)
        val description: TextView = view.findViewById(R.id.txtDescription)
        val priceDelivery: TextView = view.findViewById(R.id.txtPriceDelivery)
        val btnBook: MaterialButton = view.findViewById(R.id.btnBookService)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tailoring_service, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.description.text = item.description
        holder.priceDelivery.text = "₹${item.minPrice.toInt()} – ₹${item.maxPrice.toInt()}  •  ${item.deliveryDays}"

        holder.btnBook.setOnClickListener {
            val intent = Intent(holder.itemView.context, PlaceOrderEnquiry::class.java)
            intent.putExtra("serviceName", item.title)
            intent.putExtra("servicePrice", "₹${item.minPrice.toInt()} – ₹${item.maxPrice.toInt()}")
            holder.itemView.context.startActivity(intent)
        }
    }
}