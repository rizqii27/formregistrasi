package com.rizqi365.post3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rizqi365.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val fullName = intent.getStringExtra(DATA_FULL_NAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val gender = intent.getStringExtra(DATA_GENDER)

        binding.apply {
            tvResultFullName.text = "$fullName"
            tvResultUsername.text = "$username"
            tvResultAge.text = "$age"
            tvResultEmail.text = "$email"
            tvResultGender.text = "$gender"
        }
    }

    companion object {
        const val DATA_FULL_NAME = "data_full_name"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }
}