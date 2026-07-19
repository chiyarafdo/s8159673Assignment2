package com.example.s8159673assignment2.ui.details

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.s8159673assignment2.data.model.DESCRIPTION_KEY
import com.example.s8159673assignment2.databinding.ActivityDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ENTITY = "extra_entity"
    }

    private lateinit var binding: ActivityDetailsBinding

    @Suppress("UNCHECKED_CAST", "DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val entity = (intent.getSerializableExtra(EXTRA_ENTITY) as? HashMap<String, Any>)
            ?: hashMapOf()

        setupToolbar()
        renderEntity(entity)
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun renderEntity(entity: Map<String, Any>) {
        binding.textViewDescription.text =
            entity[DESCRIPTION_KEY]?.toString() ?: "No description available."

        val detailsText = entity
            .filterKeys { it != DESCRIPTION_KEY }
            .entries
            .joinToString(separator = "\n") { "${it.key}: ${it.value}" }

        binding.textViewDetails.text = detailsText.ifBlank { "No additional details." }
    }
}
