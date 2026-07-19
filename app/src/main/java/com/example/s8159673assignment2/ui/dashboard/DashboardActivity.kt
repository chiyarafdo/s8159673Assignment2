package com.example.s8159673assignment2.ui.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.s8159673assignment2.databinding.ActivityDashboardBinding
import com.example.s8159673assignment2.ui.details.DetailsActivity
import com.example.s8159673assignment2.util.Resource
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DashboardActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_KEYPASS = "extra_keypass"
    }

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var adapter: DashboardAdapter
    private lateinit var keypass: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        keypass = intent.getStringExtra(EXTRA_KEYPASS).orEmpty()

        setupRecyclerView()
        observeState()

        binding.swipeRefresh.setOnRefreshListener { viewModel.loadDashboard(keypass) }

        if (keypass.isNotBlank()) {
            viewModel.loadDashboard(keypass)
        } else {
            binding.textViewError.visibility = android.view.View.VISIBLE
            binding.textViewError.text = "Missing keypass. Please log in again."
        }
    }

    private fun setupRecyclerView() {
        adapter = DashboardAdapter { entity ->
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra(DetailsActivity.EXTRA_ENTITY, HashMap(entity))
            }
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.dashboardState.collect { state ->
                    binding.swipeRefresh.isRefreshing = false
                    when (state) {
                        is Resource.Loading -> {
                            binding.progressBar.visibility = android.view.View.VISIBLE
                            binding.textViewError.visibility = android.view.View.GONE
                        }
                        is Resource.Success -> {
                            binding.progressBar.visibility = android.view.View.GONE
                            binding.textViewError.visibility = android.view.View.GONE
                            binding.textViewCount.text =
                                "Total: ${state.data.entityTotal}"
                            adapter.submitList(state.data.entities)
                        }
                        is Resource.Error -> {
                            binding.progressBar.visibility = android.view.View.GONE
                            binding.textViewError.visibility = android.view.View.VISIBLE
                            binding.textViewError.text = state.message
                        }
                        null -> Unit
                    }
                }
            }
        }
    }
}
