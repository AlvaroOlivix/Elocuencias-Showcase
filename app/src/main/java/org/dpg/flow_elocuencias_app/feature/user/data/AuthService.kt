package org.dpg.flow_elocuencias_app.feature.user.data

import org.dpg.flow_elocuencias_app.feature.user.domain.LoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface AuthService {
    @Headers("Content-Type: application/json")
    @POST("wp-json/jwt-auth/v1/token")
    suspend fun login(@Body request: LoginRequest): JwtResponse

    @GET("wp-json/wp/v2/users/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String): Response<UserResponse>
}



