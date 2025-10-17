package org.dpg.flow_elocuencias_app.feature.category.data.remote

import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import retrofit2.Response
import retrofit2.http.GET

interface CategoryApi {
    @GET("wp-json/wp/v2/categoria")
    suspend fun getCategories(): Response<List<Category>>
}