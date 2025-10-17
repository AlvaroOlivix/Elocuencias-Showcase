package org.dpg.flow_elocuencias_app.feature.category.data.remote

import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.koin.core.annotation.Single

@Single
class CategoryDataSource(private val api: CategoryApi) {

    suspend fun getCategories(): List<Category> {
        val response = api.getCategories()
        return response.body() ?: emptyList()
    }
}