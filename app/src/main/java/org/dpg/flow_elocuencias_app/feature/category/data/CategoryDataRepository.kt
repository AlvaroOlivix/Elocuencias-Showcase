package org.dpg.flow_elocuencias_app.feature.category.data

import org.dpg.flow_elocuencias_app.feature.category.data.remote.CategoryDataSource
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.feature.category.domain.CategoryRepository
import org.koin.core.annotation.Single

@Single
class CategoryDataRepository(val remoteData: CategoryDataSource) : CategoryRepository {
    override suspend fun getCategories(): List<Category> {
        return remoteData.getCategories()
    }
}