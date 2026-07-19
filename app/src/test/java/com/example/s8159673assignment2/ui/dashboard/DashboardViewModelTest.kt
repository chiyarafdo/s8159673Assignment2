package com.example.s8159673assignment2.ui.dashboard

import com.example.s8159673assignment2.data.model.DashboardResponse
import com.example.s8159673assignment2.data.repository.DashboardRepository
import com.example.s8159673assignment2.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue


@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var dashboardRepository: DashboardRepository
    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        dashboardRepository = mock()
        viewModel = DashboardViewModel(dashboardRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadDashboard immediately emits Loading before the repository responds`() = runTest {
        whenever(dashboardRepository.getDashboard("abc123")).thenReturn(
            Resource.Success(DashboardResponse(entities = emptyList(), entityTotal = 0)),
        )

        viewModel.loadDashboard("abc123")

        // Before the coroutine has a chance to run, state should be Loading.
        val state = viewModel.dashboardState.value
        assertTrue(state is Resource.Loading)
    }

    @Test
    fun `successful load emits Success with entities`() = runTest {
        val fakeResponse = DashboardResponse(
            entities = listOf(
                mapOf("name" to "Item A", "description" to "First test item"),
                mapOf("name" to "Item B", "description" to "Second test item"),
            ),
            entityTotal = 2,
        )
        whenever(dashboardRepository.getDashboard("abc123")).thenReturn(Resource.Success(fakeResponse))

        viewModel.loadDashboard("abc123")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.dashboardState.value
        assertTrue(state is Resource.Success)
        assertEquals(2, (state as Resource.Success).data.entityTotal)
        assertEquals(2, state.data.entities.size)
    }

    @Test
    fun `failed load emits Error with message`() = runTest {
        whenever(dashboardRepository.getDashboard("bad-keypass"))
            .thenReturn(Resource.Error("Failed to load dashboard data."))

        viewModel.loadDashboard("bad-keypass")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.dashboardState.value
        assertTrue(state is Resource.Error)
        assertEquals("Failed to load dashboard data.", (state as Resource.Error).message)
    }
}
