package com.rizqi365.post3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rizqi365.post3.ResultActivity.Companion.DATA_AGE
import com.rizqi365.post3.ResultActivity.Companion.DATA_EMAIL
import com.rizqi365.post3.ResultActivity.Companion.DATA_FULL_NAME
import com.rizqi365.post3.ResultActivity.Companion.DATA_GENDER
import com.rizqi365.post3.ResultActivity.Companion.DATA_USERNAME
import com.rizqi365.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.editFullName.text.toString().trim()
            val username = binding.editUsername.text.toString().trim()
            val age = binding.editAge.text.toString().trim()
            val email = binding.editEmail.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()
            val confirmPassword = binding.editConfirmPassword.text.toString().trim()

            val gender = if (binding.rbLk.isChecked) {
                "Male"
            } else {
                "Female"
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak sama!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this@MainActivity, ResultActivity::class.java).apply {
                    putExtra(DATA_FULL_NAME, fullName)
                    putExtra(DATA_USERNAME, username)
                    putExtra(DATA_AGE, age)
                    putExtra(DATA_EMAIL, email)
                    putExtra(DATA_GENDER, gender)
                }
                startActivity(intent)
            }
        }
    }
}