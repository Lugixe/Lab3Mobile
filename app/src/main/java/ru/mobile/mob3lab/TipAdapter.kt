package ru.mobile.mob3lab

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDay = view.findViewById<TextView>(R.id.tvDayNumber)
        val tvTitle = view.findViewById<TextView>(R.id.tvTipTitle)
        val ivImage = view.findViewById<ImageView>(R.id.ivTipImage)
        val tvShortDesc = view.findViewById<TextView>(R.id.tvShortDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val layout = LayoutInflater.from(parent.context).inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(layout)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val item = tips[position]
        val context = holder.itemView.context

        holder.tvDay.text = "${context.getString(R.string.day_prefix)} ${item.dayNumber}"
        holder.tvTitle.text = context.getString(item.titleRes)
        holder.tvShortDesc.text = context.getString(item.shortDescRes)
        holder.ivImage.setImageResource(item.imageRes)

        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = tips.size
}