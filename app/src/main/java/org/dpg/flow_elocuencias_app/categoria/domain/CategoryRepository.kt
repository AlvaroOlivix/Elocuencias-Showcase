package org.dpg.flow_elocuencias_app.categoria.domain

interface CategoryRepository {
    suspend fun getCategories(): List<Category>
}