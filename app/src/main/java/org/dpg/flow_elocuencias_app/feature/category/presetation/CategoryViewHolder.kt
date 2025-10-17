package org.dpg.flow_elocuencias_app.feature.category.presetation

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.databinding.ItemCategoryBinding

class CategoryViewHolder(private val binding: ItemCategoryBinding) :
    RecyclerView.ViewHolder(binding.root) {
    fun bind(category: Category, onCategoryClick: (Category) -> Unit) {
        binding.categoryName.text = category.name
        binding.root.setOnClickListener {
            onCategoryClick(category)
        }
    }

}