package org.dpg.flow_elocuencias_app.feature.category.presetation

import android.annotation.SuppressLint
import androidx.recyclerview.widget.DiffUtil
import org.dpg.flow_elocuencias_app.feature.category.domain.Category

class CategoryDiffCallback : DiffUtil.ItemCallback<Category>() {
    override fun areItemsTheSame(
        oldItem: Category,
        newItem: Category
    ): Boolean {
        return oldItem.id == newItem.id
    }

    @SuppressLint("DiffUtilEquals")
    override fun areContentsTheSame(
        oldItem: Category,
        newItem: Category
    ): Boolean {
        return oldItem == newItem
    }

}