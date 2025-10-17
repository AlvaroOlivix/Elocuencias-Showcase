package org.dpg.flow_elocuencias_app.acore.db

import androidx.room.TypeConverter
import com.google.gson.Gson
import org.dpg.flow_elocuencias_app.feature.category.domain.Category

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromCategoryList(categories: List<Category>): String =
        gson.toJson(categories)

    @TypeConverter
    fun toCategoryList(data: String): List<Category> =
        gson.fromJson(data, Array<Category>::class.java).toList()
}