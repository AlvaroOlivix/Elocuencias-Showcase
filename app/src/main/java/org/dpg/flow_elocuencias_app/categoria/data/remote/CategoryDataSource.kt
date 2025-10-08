package org.dpg.flow_elocuencias_app.categoria.data.remote

import org.dpg.flow_elocuencias_app.categoria.domain.Category
import org.koin.core.annotation.Single

@Single
class CategoryDataSource(private val api: CategoryApi) {

    suspend fun getCategories(): List<Category> {
        val response = api.getCategories()
        return response.body() ?: emptyList()
    }
}