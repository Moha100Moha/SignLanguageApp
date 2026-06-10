package com.alsabri.signlanguage

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GestureAdapter(
    private val gestures: List<Gesture>,
    private val onClick: (Gesture) -> Unit
) : RecyclerView.Adapter<GestureAdapter.GestureViewHolder>() {

    inner class GestureViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivThumbnail: ImageView = itemView.findViewById(R.id.ivGestureThumbnail)
        val tvName: TextView = itemView.findViewById(R.id.tvGestureName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GestureViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_gesture, parent, false)
        return GestureViewHolder(view)
    }
    // Берёт данные из списка и помещает в карточки
    override fun onBindViewHolder(holder: GestureViewHolder, position: Int) {
        val gesture = gestures[position]
        holder.tvName.text = gesture.name // ставит название
        holder.ivThumbnail.setImageResource(gesture.imageResId) // ставит картинку
        holder.itemView.setOnClickListener { onClick(gesture) } // нажатие
    }

    override fun getItemCount() = gestures.size
}