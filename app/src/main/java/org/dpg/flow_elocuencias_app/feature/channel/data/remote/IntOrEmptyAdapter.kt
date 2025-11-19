package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class IntOrEmptyAdapter : JsonDeserializer<Int?> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): Int? {
        return try {
            json?.asInt
        } catch (e: NumberFormatException) {
            null
        }
    }
}
