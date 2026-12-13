package com.example.antrean

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.antrean.data.AntreanDatabase
import com.example.antrean.data.Booking
import com.example.antrean.databinding.ActivityBookingBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class BookingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookingBinding
    private lateinit var db: AntreanDatabase
    private var idCustomer = ""
    private var idPerusahaan = ""
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        idCustomer = session.getString(KEY_CUSTOMER_ID, "").orEmpty()
        idPerusahaan = session.getString(KEY_PERUSAHAAN, "").orEmpty()

        db = AntreanDatabase.getDatabase(this)
        binding.tvCustomerId.text = getString(R.string.booking_title)
        binding.tvBookingSubtitle.text = getString(R.string.booking_subtitle, idCustomer)
        loadCustomerName()
        loadPerusahaan()

        binding.bookingToolbar.setNavigationOnClickListener { finish() }
        binding.etCheckIn.setOnClickListener { showDatePicker() }
        binding.btnSaveBooking.setOnClickListener { saveBooking() }
    }

    private fun loadCustomerName() {
        if (idCustomer.isBlank()) return
        lifecycleScope.launch {
            val customer = db.customerDao().getById(idCustomer)
            val name = customer?.nama_customer?.takeIf { it.isNotBlank() } ?: idCustomer
            binding.tvBookingSubtitle.text = getString(R.string.booking_subtitle, name)
        }
    }

    private fun loadPerusahaan() {
        if (idPerusahaan.isBlank()) return
        lifecycleScope.launch {
            val perusahaan = db.perusahaanDao().getById(idPerusahaan)
            binding.tvPerusahaanName.text = perusahaan?.nama_perusahaan.orEmpty()
            binding.tvPerusahaanEmail.text = perusahaan?.email_perusahaan.orEmpty()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val current = binding.etCheckIn.text?.toString().orEmpty()
        if (current.isNotBlank()) {
            runCatching { dateFormat.parse(current) }.getOrNull()?.let { calendar.time = it }
        }
        DatePickerDialog(
            this,
            { _, year, month, day ->
                calendar.set(year, month, day)
                binding.etCheckIn.setText(dateFormat.format(calendar.time))
                binding.tilCheckIn.error = null
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun saveBooking() {
        val subjectNote = binding.etSubjectNote.text?.toString()?.trim().orEmpty()
        val service = binding.etService.text?.toString()?.trim().orEmpty()
        val checkIn = binding.etCheckIn.text?.toString()?.trim().orEmpty()

        binding.tilSubjectNote.error = null
        binding.tilService.error = null
        binding.tilCheckIn.error = null

        var valid = true
        if (subjectNote.isBlank()) {
            binding.tilSubjectNote.error = getString(R.string.booking_error_subject)
            valid = false
        }
        if (service.isBlank()) {
            binding.tilService.error = getString(R.string.booking_error_service)
            valid = false
        }
        if (checkIn.isBlank()) {
            binding.tilCheckIn.error = getString(R.string.booking_error_check_in)
            valid = false
        }
        if (!valid) return

        if (idCustomer.isBlank()) {
            Toast.makeText(this, R.string.booking_no_customer, Toast.LENGTH_LONG).show()
            return
        }

        binding.btnSaveBooking.isEnabled = false
        lifecycleScope.launch {
            db.bookingDao().insert(
                Booking(
                    check_in = checkIn,
                    check_out = checkIn,
                    price = 0.0,
                    id_customer = idCustomer,
                    subject_note = subjectNote,
                    service = service,
                    id_perusahaan = idPerusahaan
                )
            )
            binding.btnSaveBooking.isEnabled = true
            clearInputs()
            Toast.makeText(this@BookingActivity, R.string.booking_success, Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearInputs() {
        binding.etSubjectNote.text?.clear()
        binding.etService.text?.clear()
        binding.etCheckIn.text?.clear()
    }

    companion object {
        private const val PREFS_NAME = "antrean_session"
        private const val KEY_CUSTOMER_ID = "id_customer"
        private const val KEY_PERUSAHAAN = "id_perusahaan"
    }
}
