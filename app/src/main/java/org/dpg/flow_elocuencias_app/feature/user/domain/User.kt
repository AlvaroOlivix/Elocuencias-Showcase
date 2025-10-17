package org.dpg.flow_elocuencias_app.feature.user.domain

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val displayName: String,
    val token: String,
    val tokenExpiry: Long,
    val role: String
)
