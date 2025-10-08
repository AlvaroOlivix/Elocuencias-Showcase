package org.dpg.flow_elocuencias_app.categoria.data

import org.dpg.flow_elocuencias_app.categoria.data.remote.CategoryDataSource
import org.dpg.flow_elocuencias_app.categoria.domain.Category
import org.dpg.flow_elocuencias_app.categoria.domain.CategoryRepository
import org.koin.core.annotation.Single

@Single
class CategoryDataRepository(val remoteData: CategoryDataSource) : CategoryRepository {
    override suspend fun getCategories(): List<Category> {
        return remoteData.getCategories()
    }
}