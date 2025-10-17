package org.dpg.flow_elocuencias_app.feature.user.data

import android.content.Context
import com.google.gson.Gson
import androidx.core.content.edit
import org.koin.core.annotation.Single

@Single
class UserLocalManage(context: Context) {

    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUser(user: UserResponse, token: String) {
        val userJson = gson.toJson(user)
        prefs.edit().apply {
            putString("user", userJson)
            putString("token", token)
            putLong("login_time", System.currentTimeMillis())
            apply()
        }
    }

    fun getUser(): UserResponse? {
        val userJson = prefs.getString("user", null) ?: return null
        return gson.fromJson(userJson, UserResponse::class.java)
    }

    fun getToken(): String? = prefs.getString("token", null)

    fun isSessionValid(daysValid: Int = 15): Boolean {
        val loginTime = prefs.getLong("login_time", 0L)
        val now = System.currentTimeMillis()
        val validMillis = daysValid * 24 * 60 * 60 * 1000L
        return now - loginTime < validMillis
    }
    fun isLoggedIn(): Boolean {
        val token = getToken()
        return token != null && isSessionValid()
    }

    fun clear() {
        prefs.edit { clear() }
    }
}
