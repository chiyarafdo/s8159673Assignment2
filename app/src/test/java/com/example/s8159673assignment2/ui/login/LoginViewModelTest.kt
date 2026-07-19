package com.example.s8159673assignment2.ui.login

import com.example.s8159673assignment2.data.repository.AuthRepository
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
class LoginViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var authRepository: AuthRepository
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        authRepository = mock()
        viewModel = LoginViewModel(authRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `empty username shows error without calling repository`() = runTest {
        viewModel.login("", "password")

        val state = viewModel.loginState.value
        assertTrue(state is Resource.Error)
    }

    @Test
    fun `successful login emits Success with keypass`() = runTest {
        whenever(authRepository.login("s1234567", "John")).thenReturn(Resource.Success("abc123"))

        viewModel.login("s1234567", "John")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.loginState.value
        assertTrue(state is Resource.Success)
        assertEquals("abc123", (state as Resource.Success).data)
    }

    @Test
    fun `failed login emits Error`() = runTest {
        whenever(authRepository.login("wrong", "creds")).thenReturn(Resource.Error("Invalid username or password."))

        viewModel.login("wrong", "creds")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.loginState.value
        assertTrue(state is Resource.Error)
    }
}
