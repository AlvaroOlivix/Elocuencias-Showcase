package org.dpg.flow_elocuencias_app.feature.category.domain

interface CategoryRepository {
    suspend fun getCategories(): List<Category>
}