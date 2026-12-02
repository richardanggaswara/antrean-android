package com.example.antrean.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.antrean.R
import com.example.antrean.data.Antrean
import com.example.antrean.databinding.ItemAntreanBinding

class AntreanAdapter(
    private val onCancel: (Antrean) -> Unit
) : ListAdapter<Antrean, AntreanAdapter.VH>(Diff) {

    object Diff : DiffUtil.ItemCallback<Antrean>() {
        override fun areItemsTheSame(oldItem: Antrean, newItem: Antrean) = oldItem.id_antrean == newItem.id_antrean
        override fun areContentsTheSame(oldItem: Antrean, newItem: Antrean) = oldItem == newItem
    }

    inner class VH(val binding: ItemAntreanBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemAntreanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        val context = holder.binding.root.context
        holder.binding.tvNomor.text = context.getString(R.string.antrean_number, item.nomor_antrean)
        holder.binding.tvPerusahaan.text = context.getString(R.string.antrean_company, item.id_perusahaan)
        holder.binding.tvBooking.text = context.getString(R.string.antrean_booking, item.id_booking)
        holder.binding.tvSisa.text = context.getString(R.string.antrean_remaining, item.sisa_antrean)
        holder.binding.tvLoket.text = context.getString(R.string.antrean_counter, item.id_loket)
        holder.binding.tvQr.text = context.getString(R.string.antrean_qr, item.qr_code)
        holder.binding.tvEstimasi.text = context.getString(R.string.antrean_estimate, item.estimasi_waktu)
        holder.binding.tvTanggal.text = context.getString(R.string.antrean_time, item.tanggal_waktu)
        holder.binding.tvStatus.text = context.getString(
            if (item.batalkan == 1) R.string.antrean_status_cancelled else R.string.antrean_status_active
        )
        holder.binding.btnCancel.isEnabled = item.batalkan == 0
        holder.binding.btnCancel.setOnClickListener { onCancel(item) }
    }
}
