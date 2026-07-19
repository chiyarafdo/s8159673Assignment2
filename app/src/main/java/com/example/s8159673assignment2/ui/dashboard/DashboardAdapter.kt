package com.example.s8159673assignment2.ui.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.s8159673assignment2.data.model.DESCRIPTION_KEY
import com.example.s8159673assignment2.databinding.ItemDashboardBinding

class DashboardAdapter(
    private val onItemClick: (Map<String, Any>) -> Unit
) : ListAdapter<Map<String, Any>, DashboardAdapter.EntityViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntityViewHolder {
        val binding = ItemDashboardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EntityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EntityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class EntityViewHolder(
        private val binding: ItemDashboardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(entity: Map<String, Any>) {
            // Pick the first key as the title (e.g. "event", "name", etc.)
            val titleKey = entity.keys.firstOrNull { it != DESCRIPTION_KEY }
            val titleValue = entity[titleKey]?.toString() ?: "Entity"

            binding.textViewTitle.text = titleValue

            // Show other fields (except title and description) in the subtitle area
            val details = entity
                .filterKeys { it != titleKey && it != DESCRIPTION_KEY }
                .entries
                .joinToString(separator = "\n") { "${it.key}: ${it.value}" }

            binding.textViewSubtitle.text = details

            binding.root.setOnClickListener { onItemClick(entity) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Map<String, Any>>() {
        override fun areItemsTheSame(oldItem: Map<String, Any>, newItem: Map<String, Any>) =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: Map<String, Any>, newItem: Map<String, Any>) =
            oldItem == newItem
    }
}
