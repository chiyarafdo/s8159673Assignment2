package com.example.s8159673assignment2.data.repository

import com.example.s8159673assignment2.data.model.DashboardResponse
import com.example.s8159673assignment2.data.remote.ApiService
import com.example.s8159673assignment2.util.Resource
import java.io.IOException
import javax.inject.Inject

class DashboardRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getDashboard(keypass: String): Resource<DashboardResponse> {
        return try {
            val response = apiService.getDashboard(keypass)
            if (response.isSuccessful) {
                response.body()?.let {
                    Resource.Success(it)
                } ?: Resource.Error("Empty response from server.")
            } else {
                Resource.Error("Failed to load dashboard data.")
            }
        } catch (e: IOException) {
            Resource.Error("Network error. Please check your connection and try again.")
        } catch (e: Exception) {
            Resource.Error("Unexpected error: ${e.localizedMessage}")
        }
    }
}
