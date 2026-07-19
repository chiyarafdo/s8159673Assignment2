package com.example.s8159673assignment2.ui.login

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
import com.example.s8159673assignment2.databinding.ActivityLoginBinding
import com.example.s8159673assignment2.ui.dashboard.DashboardActivity
import com.example.s8159673assignment2.util.Resource
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonLogin.setOnClickListener {
            val username = binding.editTextUsername.text.toString()
            val password = binding.editTextPassword.text.toString()
            viewModel.login(username, password)
        }

        observeLoginState()
    }

    private fun observeLoginState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginState.collect { state ->
                    when (state) {
                        is Resource.Loading -> {
                            binding.progressBar.visibility = android.view.View.VISIBLE
                            binding.buttonLogin.isEnabled = false
                            binding.textViewError.visibility = android.view.View.GONE
                        }
                        is Resource.Success -> {
                            binding.progressBar.visibility = android.view.View.GONE
                            binding.buttonLogin.isEnabled = true
                            navigateToDashboard(state.data)
                        }
                        is Resource.Error -> {
                            binding.progressBar.visibility = android.view.View.GONE
                            binding.buttonLogin.isEnabled = true
                            binding.textViewError.visibility = android.view.View.VISIBLE
                            binding.textViewError.text = state.message
                        }
                        null -> Unit
                    }
                }
            }
        }
    }

    private fun navigateToDashboard(keypass: String) {
        val intent = Intent(this, DashboardActivity::class.java).apply {
            putExtra(DashboardActivity.EXTRA_KEYPASS, keypass)
        }
        startActivity(intent)
        finish()
    }
}
