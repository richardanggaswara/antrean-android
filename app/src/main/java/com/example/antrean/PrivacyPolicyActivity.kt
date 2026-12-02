package com.example.antrean

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.antrean.databinding.ActivityPrivacyPolicyBinding

class PrivacyPolicyActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPrivacyPolicyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrivacyPolicyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.privacyToolbar.setNavigationOnClickListener { finish() }
    }
}
