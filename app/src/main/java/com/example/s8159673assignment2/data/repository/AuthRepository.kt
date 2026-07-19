package com.example.s8159673assignment2.data.repository

import com.example.s8159673assignment2.data.model.AuthRequest
import com.example.s8159673assignment2.data.remote.ApiService
import com.example.s8159673assignment2.util.Resource
import java.io.IOException
import javax.inject.Inject


class AuthRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun login(username: String, password: String): Resource<String> {
        return try {
            val response = apiService.login(AuthRequest(username, password))
            if (response.isSuccessful) {
                val keypass = response.body()?.keypass
                if (!keypass.isNullOrBlank()) {
                    Resource.Success(keypass)
                } else {
                    Resource.Error("Login succeeded but no keypass was returned.")
                }
            } else {
                Resource.Error("Invalid username or password.")
            }
        } catch (e: IOException) {
            Resource.Error("Network error. Please check your connection and try again.")
        } catch (e: Exception) {
            Resource.Error("Unexpected error: ${e.localizedMessage}")
        }
    }
}
