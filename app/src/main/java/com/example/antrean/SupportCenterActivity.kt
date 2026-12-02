package com.example.antrean

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.antrean.databinding.ActivitySupportCenterBinding

class SupportCenterActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySupportCenterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySupportCenterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.supportToolbar.setNavigationOnClickListener { finish() }
    }
}
