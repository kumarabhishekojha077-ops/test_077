package com.app.kaushalyakarnataka

import android.content.Intent
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ServiceAdapter(private val list: List<Service>) :
    RecyclerView.Adapter<ServiceAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgService)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val category: TextView = view.findViewById(R.id.tvCategory)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val worker: TextView = view.findViewById(R.id.tvWorkerName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.category.text = item.category
        holder.price.text = "₹${item.price}"
        holder.worker.text = "By: ${item.workerName}"

        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .into(holder.img)

        // ✅ OPEN DETAIL PAGE
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("service", item)
            context.startActivity(intent)
        }
    }
}