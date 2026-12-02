package com.example.antrean

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.antrean.databinding.ActivityVerificationBinding
import com.example.antrean.verification.OtpDelivery
import com.example.antrean.verification.OtpDeliveryFactory
import com.example.antrean.verification.OtpGenerator
import com.example.antrean.verification.VerificationCodeStore
import kotlinx.coroutines.launch

class VerificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVerificationBinding
    private lateinit var store: VerificationCodeStore
    private lateinit var delivery: OtpDelivery
    private lateinit var email: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        email = intent.getStringExtra(EXTRA_EMAIL).orEmpty()
        if (email.isBlank()) {
            finish()
            return
        }

        store = VerificationCodeStore(this)
        delivery = OtpDeliveryFactory.create(this)

        binding.tvVerificationEmail.text = email
        binding.verificationToolbar.setNavigationOnClickListener { finish() }
        binding.btnVerify.setOnClickListener { verifyCode() }
        binding.tvResend.setOnClickListener { resendCode() }
    }

    private fun verifyCode() {
        val input = binding.etOtp.text?.toString()?.trim().orEmpty()
        binding.tilOtp.error = null

        if (input.length != OtpGenerator.CODE_LENGTH) {
            binding.tilOtp.error = getString(R.string.verification_error_length)
            return
        }

        if (!store.verify(email, input)) {
            binding.tilOtp.error = getString(R.string.verification_error_invalid)
            return
        }

        store.clear()
        Toast.makeText(this, R.string.verification_success, Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun resendCode() {
        val code = OtpGenerator.generate()
        store.save(email, code)
        binding.etOtp.text?.clear()
        binding.tilOtp.error = null
        binding.tvResend.isEnabled = false
        lifecycleScope.launch {
            val sent = delivery.deliver(email, code)
            binding.tvResend.isEnabled = true
            Toast.makeText(
                this@VerificationActivity,
                if (sent) R.string.verification_resent else R.string.verification_send_failed,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    companion object {
        private const val EXTRA_EMAIL = "extra_email"

        fun newIntent(context: Context, email: String): Intent =
            Intent(context, VerificationActivity::class.java)
                .putExtra(EXTRA_EMAIL, email)
    }
}
