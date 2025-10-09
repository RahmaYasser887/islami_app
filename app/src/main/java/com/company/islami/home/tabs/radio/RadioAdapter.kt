package com.company.islami.home.tabs.radio

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.company.islami.databinding.ItemRadioBinding
import com.company.islami.datasource.RadiosItem

class RadioAdapter(private val items: List<RadiosItem?>) : RecyclerView.Adapter<RadioAdapter.RadioViewHolder>() {

    var onRadioClickListener: ((item: RadiosItem) -> Unit)? = null

    class RadioViewHolder(val binding: ItemRadioBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RadioViewHolder {
        val binding = ItemRadioBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RadioViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: RadioViewHolder, position: Int) {
        val radio = items[position]
        holder.binding.radioName.text = radio?.name
        holder.binding.playBtn.setOnClickListener {
            radio?.let {
                onRadioClickListener?.invoke(radio)
            }
        }
    }
}
