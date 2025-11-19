package org.dpg.flow_elocuencias_app.core.db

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

    @TypeConverter
    fun fromIntList(list: List<Int>?): String {
        return if (list.isNullOrEmpty()) "" else list.joinToString(",")
    }

    @TypeConverter
    fun toIntList(data: String?): List<Int> {
        if (data.isNullOrBlank()) return emptyList()
        return data.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .distinct()
    }
}