package com.example.antrean

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.antrean.data.Antrean
import com.example.antrean.data.AntreanDatabase
import com.example.antrean.databinding.ActivityMainBinding
import com.example.antrean.ui.AntreanAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AntreanDatabase
    private lateinit var adapter: AntreanAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AntreanDatabase.getDatabase(this)
        adapter = AntreanAdapter { item ->
            lifecycleScope.launch {
                db.antreanDao().cancelById(item.id_antrean)
                Toast.makeText(this@MainActivity, R.string.main_cancelled, Toast.LENGTH_SHORT).show()
            }
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        lifecycleScope.launch {
            db.antreanDao().getAll().collectLatest { list ->
                adapter.submitList(list)
            }
        }

        binding.btnAdd.setOnClickListener { addAntrean() }
    }

    private fun addAntrean() {
        val nomor = binding.etNomor.text?.toString()?.trim().orEmpty()
        val perusahaan = binding.etPerusahaan.text?.toString()?.trim().orEmpty()
        val booking = binding.etBooking.text?.toString()?.trim().orEmpty()
        val sisa = binding.etSisa.text?.toString()?.toIntOrNull() ?: 0
        val loket = binding.etLoket.text?.toString()?.trim().orEmpty()
        val qr = binding.etQr.text?.toString()?.trim().orEmpty()
        val estimasi = binding.etEstimasi.text?.toString()?.trim().orEmpty()
        val tanggal = binding.etTanggal.text?.toString()?.trim().orEmpty()

        if (nomor.isBlank() || perusahaan.isBlank()) {
            Toast.makeText(this, R.string.main_error_required, Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            db.antreanDao().insert(
                Antrean(
                    nomor_antrean = nomor,
                    id_perusahaan = perusahaan,
                    id_booking = booking,
                    sisa_antrean = sisa,
                    id_loket = loket,
                    qr_code = qr,
                    estimasi_waktu = estimasi,
                    tanggal_waktu = tanggal
                )
            )
            clearInputs()
            Toast.makeText(this@MainActivity, R.string.main_added, Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearInputs() {
        listOf(
            binding.etNomor,
            binding.etPerusahaan,
            binding.etBooking,
            binding.etSisa,
            binding.etLoket,
            binding.etQr,
            binding.etEstimasi,
            binding.etTanggal
        ).forEach { it.text?.clear() }
    }
}
