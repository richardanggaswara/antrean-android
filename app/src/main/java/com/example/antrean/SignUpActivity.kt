package com.example.antrean

import android.content.Intent
import android.database.sqlite.SQLiteConstraintException
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.util.Patterns
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.withTransaction
import com.example.antrean.data.AntreanDatabase
import com.example.antrean.data.Customer
import com.example.antrean.data.Login
import com.example.antrean.data.LoginCustomer
import com.example.antrean.data.Pegawai
import com.example.antrean.databinding.ActivitySignUpBinding
import com.example.antrean.verification.OtpDelivery
import com.example.antrean.verification.OtpDeliveryFactory
import com.example.antrean.verification.OtpGenerator
import com.example.antrean.verification.VerificationCodeStore
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

class SignUpActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignUpBinding
    private lateinit var db: AntreanDatabase
    private lateinit var verificationStore: VerificationCodeStore
    private lateinit var otpDelivery: OtpDelivery

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AntreanDatabase.getDatabase(this)
        verificationStore = VerificationCodeStore(this)
        otpDelivery = OtpDeliveryFactory.create(this)
        setupNavigation()
        setupPrivacyPolicyLink()
        setupConsentLinks()
        setupAccountType()
        binding.btnSignUp.setOnClickListener { signUp() }
    }

    private fun setupNavigation() {
        binding.signUpToolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupPrivacyPolicyLink() {
        val text = SpannableString(getString(R.string.sign_up_privacy_notice))
        text.addLink(getString(R.string.privacy_policy_link)) {
            startActivity(Intent(this, PrivacyPolicyActivity::class.java))
        }
        binding.tvPrivacyNotice.apply {
            this.text = text
            movementMethod = LinkMovementMethod.getInstance()
            highlightColor = Color.TRANSPARENT
        }
    }

    private fun setupConsentLinks() {
        val text = SpannableString(getString(R.string.sign_up_notifications))
        text.addLink(getString(R.string.privacy_policy_link)) {
            startActivity(Intent(this, PrivacyPolicyActivity::class.java))
        }
        text.addLink(getString(R.string.support_center_link)) {
            startActivity(Intent(this, SupportCenterActivity::class.java))
        }
        binding.cbNotifications.apply {
            this.text = text
            movementMethod = LinkMovementMethod.getInstance()
            highlightColor = Color.TRANSPARENT
        }
    }

    private fun SpannableString.addLink(phrase: String, onClick: () -> Unit) {
        val start = indexOf(phrase)
        if (start < 0) return

        val end = start + phrase.length
        setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) = onClick()
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        setSpan(UnderlineSpan(), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this@SignUpActivity, R.color.coral_dark)),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
    }

    private fun setupAccountType() {
        val accountTypes = resources.getStringArray(R.array.sign_up_account_types)
        binding.etAccountType.setAdapter(
            ArrayAdapter(this, android.R.layout.simple_list_item_1, accountTypes)
        )
        binding.etAccountType.setText(accountTypes[INDEX_CUSTOMER], false)
        binding.etAccountType.setOnClickListener { binding.etAccountType.showDropDown() }
        binding.etAccountType.setOnItemClickListener { _, _, position, _ ->
            binding.btnSignUp.setText(
                if (position == INDEX_EMPLOYEE) R.string.sign_up_button_employee else R.string.sign_up_button
            )
        }
    }

    private fun signUp() {
        val email = binding.etEmailCustomer.text?.toString()?.trim().orEmpty()
        val name = binding.etNamaCustomer.text?.toString()?.trim().orEmpty()
        val password = binding.etPasswordCustomer.text?.toString().orEmpty()
        val confirmPassword = binding.etConfirmPasswordCustomer.text?.toString().orEmpty()
        val isEmployee = binding.etAccountType.text?.toString() == getString(R.string.sign_up_account_employee)

        clearErrors()
        if (!validateRequired(binding.tilEmailCustomer, email, R.string.sign_up_error_email) ||
            !validateRequired(binding.tilNamaCustomer, name, R.string.sign_up_error_name) ||
            !validateRequired(binding.tilPasswordCustomer, password, R.string.sign_up_error_password) ||
            !validateRequired(
                binding.tilConfirmPasswordCustomer,
                confirmPassword,
                R.string.sign_up_error_confirm_password
            )
        ) {
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmailCustomer.error = getString(R.string.sign_up_error_email_invalid)
            return
        }

        if (password != confirmPassword) {
            binding.tilConfirmPasswordCustomer.error = getString(R.string.sign_up_error_password_mismatch)
            return
        }

        binding.btnSignUp.isEnabled = false
        lifecycleScope.launch {
            try {
                saveAccount(email, name, password, isEmployee)
                val sent = sendVerificationCode(email)
                startActivity(VerificationActivity.newIntent(this@SignUpActivity, email))
                if (!sent) {
                    Toast.makeText(
                        this@SignUpActivity,
                        R.string.verification_send_failed,
                        Toast.LENGTH_LONG
                    ).show()
                }
                finish()
            } catch (_: SQLiteConstraintException) {
                binding.tilEmailCustomer.error = getString(R.string.sign_up_error_exists)
            } finally {
                binding.btnSignUp.isEnabled = true
            }
        }
    }

    private suspend fun sendVerificationCode(email: String): Boolean {
        val code = OtpGenerator.generate()
        verificationStore.save(email, code)
        return otpDelivery.deliver(email, code)
    }

    private suspend fun saveAccount(email: String, name: String, password: String, isEmployee: Boolean) {
        db.withTransaction {
            if (isEmployee) {
                db.pegawaiDao().insert(
                    Pegawai(
                        id_pegawai = email,
                        nama_pegawai = name,
                        alamat_pegawai = "",
                        phone_pegawai = "",
                        email_pegawai = email,
                        password_pegawai = password,
                        jabatan_pegawai = ""
                    )
                )
                db.loginDao().insert(Login(id_pegawai = email, id_perusahaan = ""))
            } else {
                db.customerDao().insert(
                    Customer(
                        id_customer = email,
                        nama_customer = name,
                        alamat_customer = "",
                        phone_customer = "",
                        email_customer = email,
                        password_customer = password
                    )
                )
                db.loginCustomerDao().insert(
                    LoginCustomer(id_customer = email, id_perusahaan = "")
                )
            }
        }
    }

    private fun clearErrors() {
        binding.tilEmailCustomer.error = null
        binding.tilNamaCustomer.error = null
        binding.tilPasswordCustomer.error = null
        binding.tilConfirmPasswordCustomer.error = null
    }

    private fun validateRequired(
        field: TextInputLayout,
        value: String,
        errorRes: Int
    ): Boolean {
        if (value.isEmpty()) {
            field.error = getString(errorRes)
            return false
        }
        return true
    }

    companion object {
        private const val INDEX_CUSTOMER = 0
        private const val INDEX_EMPLOYEE = 1
    }
}
