package org.dpg.flow_elocuencias_app.feature.category.domain

import org.koin.core.annotation.Single

@Single
class GetCategoriesListUseCase(private val categoryRepository: CategoryRepository) {
    suspend operator fun invoke(): List<Category> {
        return categoryRepository.getCategories()
    }
}