package com.ggennady.rustoremvp

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ggennady.rustoremvp.data.AppItem
import com.ggennady.rustoremvp.databinding.ItemAppBinding

class AppListAdapter(
    private val onClick: (AppItem) -> Unit
) : RecyclerView.Adapter<AppListAdapter.ViewHolder>() {

    private val items = mutableListOf<AppItem>()

    @SuppressLint("NotifyDataSetChanged")
    fun submitList(list: List<AppItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAppBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class ViewHolder(
        private val binding: ItemAppBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(app: AppItem) {
            binding.ivIcon.setImageResource(app.iconRes)
            binding.tvName.text = app.name
            binding.tvDescription.text = app.shortDescription
            binding.tvCategory.text = app.category

            binding.root.setOnClickListener {
                onClick(app)
            }
        }
    }
}