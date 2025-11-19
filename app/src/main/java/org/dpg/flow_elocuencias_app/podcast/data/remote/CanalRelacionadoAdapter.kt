package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CanalRelacionadoAdapter : JsonDeserializer<List<Int>?> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): List<Int>? {
        return when {
            json == null || json.isJsonNull -> null
            json.isJsonArray -> json.asJsonArray.mapNotNull { it.asInt }
            json.isJsonPrimitive && json.asJsonPrimitive.isString -> {
                val str = json.asString.trim()
                if (str.isEmpty()) null else listOfNotNull(str.toIntOrNull())
            }

            else -> null
        }
    }
}
