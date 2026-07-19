package com.example.s8159673assignment2.repository

import com.example.s8159673assignment2.data.model.DashboardResponse
import com.example.s8159673assignment2.data.remote.ApiService
import com.example.s8159673assignment2.data.repository.DashboardRepository
import com.example.s8159673assignment2.util.Resource
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import retrofit2.Response
import org.junit.Assert.assertTrue

class DashboardRepositoryTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: DashboardRepository

    @Before
    fun setUp() {
        apiService = mock()
        repository = DashboardRepository(apiService)
    }

    @Test
    fun `getDashboard returns Success on 200 response`() = runTest {
        val fakeResponse = DashboardResponse(
            entities = listOf(mapOf("name" to "Item A", "description" to "A test item")),
            entityTotal = 1
        )
        whenever(apiService.getDashboard("abc123")).thenReturn(Response.success(fakeResponse))

        val result = repository.getDashboard("abc123")

        assertTrue(result is Resource.Success)
        assertTrue((result as Resource.Success).data.entities.isNotEmpty())
    }

    @Test
    fun `getDashboard returns Error on failed response`() = runTest {
        val errorBody = "error".toResponseBody(null)
        whenever(apiService.getDashboard("bad")).thenReturn(Response.error(404, errorBody))

        val result = repository.getDashboard("bad")

        assertTrue(result is Resource.Error)
    }
}
