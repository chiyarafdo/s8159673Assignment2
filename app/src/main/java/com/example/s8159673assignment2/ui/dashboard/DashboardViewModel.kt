package com.example.s8159673assignment2.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.s8159673assignment2.data.model.DashboardResponse
import com.example.s8159673assignment2.data.repository.DashboardRepository
import com.example.s8159673assignment2.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _dashboardState = MutableStateFlow<Resource<DashboardResponse>?>(null)
    val dashboardState: StateFlow<Resource<DashboardResponse>?> = _dashboardState.asStateFlow()

    fun loadDashboard(keypass: String) {
        _dashboardState.value = Resource.Loading
        viewModelScope.launch {
            _dashboardState.value = dashboardRepository.getDashboard(keypass)
        }
    }
}
