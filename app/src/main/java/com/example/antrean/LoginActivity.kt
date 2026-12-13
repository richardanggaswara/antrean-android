package com.example.antrean

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.antrean.data.AntreanDatabase
import com.example.antrean.databinding.ActivityLoginBinding
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var db: AntreanDatabase
    private var loginMode = MODE_USER

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        if (session.getBoolean(KEY_REMEMBER, false)) {
            openAfterLogin(session.getString(KEY_CUSTOMER_ID, "").orEmpty())
            return
        }

        db = AntreanDatabase.getDatabase(this)
        setupTabs()
        setupSignUpLink()
        binding.btnLogin.setOnClickListener { login() }
        binding.btnGoogleSignIn.setOnClickListener {
            Toast.makeText(this, R.string.login_google_unavailable, Toast.LENGTH_LONG).show()
        }
        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, R.string.login_forgot_message, Toast.LENGTH_LONG).show()
        }
    }

    private fun setupTabs() {
        binding.tabLogin.addTab(binding.tabLogin.newTab().setText(R.string.login_tab_user))
        binding.tabLogin.addTab(binding.tabLogin.newTab().setText(R.string.login_tab_company))
        binding.tabLogin.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                applyMode(tab.position)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}

            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
        binding.tabLogin.getTabAt(MODE_USER)?.select()
        applyMode(MODE_USER)
    }

    private fun applyMode(position: Int) {
        loginMode = position
        binding.tvFormTitle.text = getString(
            if (position == MODE_USER) R.string.login_form_title_user else R.string.login_form_title_employee
        )
        binding.tilIdPegawai.hint = getString(
            if (position == MODE_USER) R.string.login_id_hint_customer else R.string.login_id_hint
        )
        binding.etIdPegawai.text?.clear()
        binding.etPassword.text?.clear()
        binding.tilIdPegawai.error = null
        binding.tilPassword.error = null
    }

    private fun setupSignUpLink() {
        val prompt = getString(R.string.login_footer_prefix)
        val action = getString(R.string.login_sign_up)
        val footerText = SpannableString(prompt + action)
        val start = prompt.length
        val end = start + action.length
        val linkColor = ContextCompat.getColor(this, R.color.coral_dark)

        footerText.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) = openSignUp()
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        footerText.setSpan(UnderlineSpan(), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        footerText.setSpan(
            ForegroundColorSpan(linkColor),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        binding.tvSignUpFooter.apply {
            text = footerText
            movementMethod = LinkMovementMethod.getInstance()
            highlightColor = Color.TRANSPARENT
        }
    }

    private fun openSignUp() {
        startActivity(Intent(this, SignUpActivity::class.java))
    }

    private fun login() {
        val id = binding.etIdPegawai.text?.toString()?.trim().orEmpty()
        val password = binding.etPassword.text?.toString().orEmpty()

        binding.tilIdPegawai.error = null
        binding.tilPassword.error = null

        when {
            id.isEmpty() -> {
                binding.tilIdPegawai.error = getString(R.string.login_error_id)
                return
            }
            password.isEmpty() -> {
                binding.tilPassword.error = getString(R.string.login_error_password)
                return
            }
        }

        binding.btnLogin.isEnabled = false
        lifecycleScope.launch {
            if (loginMode == MODE_USER) {
                val customer = db.loginCustomerDao().login(id, password)
                binding.btnLogin.isEnabled = true

                if (customer == null) {
                    binding.tilPassword.error = getString(R.string.login_error_invalid)
                    return@launch
                }

                saveSession(customer.id_customer, customer.id_perusahaan)
                openBooking()
            } else {
                val success = db.loginDao().login(id, password) != null
                binding.btnLogin.isEnabled = true

                if (!success) {
                    binding.tilPassword.error = getString(R.string.login_error_invalid)
                    return@launch
                }

                openMain()
            }
        }
    }

    private fun saveSession(idCustomer: String, idPerusahaan: String) {
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
            .putBoolean(KEY_REMEMBER, binding.cbRemember.isChecked)
            .putString(KEY_CUSTOMER_ID, idCustomer)
            .putString(KEY_PERUSAHAAN, idPerusahaan)
            .apply()
    }

    private fun openAfterLogin(idCustomer: String) {
        if (idCustomer.isNotBlank()) openBooking() else openMain()
    }

    private fun openBooking() {
        startActivity(Intent(this, BookingActivity::class.java))
        finish()
    }

    private fun openMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    companion object {
        private const val PREFS_NAME = "antrean_session"
        private const val KEY_REMEMBER = "remember_me"
        private const val KEY_CUSTOMER_ID = "id_customer"
        private const val KEY_PERUSAHAAN = "id_perusahaan"
        private const val MODE_USER = 0
        private const val MODE_COMPANY = 1
    }
}
