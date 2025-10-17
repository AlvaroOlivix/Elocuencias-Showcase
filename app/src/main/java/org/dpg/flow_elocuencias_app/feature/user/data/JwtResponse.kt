package org.dpg.flow_elocuencias_app.feature.user.data

import com.google.gson.annotations.SerializedName

data class JwtResponse(
    val token: String,
    @SerializedName("user_email")
    val userEmail: String,
    @SerializedName("user_nicename")
    val userNicename: String,
    @SerializedName("user_display_name")
    val userDisplayName: String
)

data class UserResponse(
    val id: String,
    val name: String,
    val slug: String,
    val roles: List<String>? = null,
    val capabilities: Map<String, Boolean>? = null,
    val email: String? = null
)

