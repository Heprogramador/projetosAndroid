package com.example.meusveiculos.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meusveiculos.data.Abastecimento
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AbastecimentoAdapter(
    private var abastecimentos: List<Abastecimento>,
    private val onLongClick: (Abastecimento) -> Unit
) : RecyclerView.Adapter<AbastecimentoAdapter.AbastecimentoViewHolder>() {

    class AbastecimentoViewHolder(
        private val binding: com.example.meusveiculos.databinding.ItemAbastecimentoBinding,
        private val onLongClick: (Abastecimento) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(abastecimento: Abastecimento) {
            binding.tvLitros.text = "${String.format("%.2f", abastecimento.litros ?: 0.0)} L"
            if (abastecimento.km != null) {
                binding.tvKm.text = "${abastecimento.km} km"
                binding.tvKm.visibility = android.view.View.VISIBLE
            } else {
                binding.tvKm.visibility = android.view.View.GONE
            }
            binding.tvValorLitro.text = "R$ ${String.format("%.2f", abastecimento.valorLitro ?: 0.0)}/L"
            if (abastecimento.total != null) {
                binding.tvTotal.text = "R$ ${String.format("%.2f", abastecimento.total)}"
                binding.tvTotal.visibility = android.view.View.VISIBLE
            } else {
                binding.tvTotal.visibility = android.view.View.GONE
            }
            if (abastecimento.posto != null) {
                binding.tvPosto.text = abastecimento.posto
                binding.tvPosto.visibility = android.view.View.VISIBLE
            } else {
                binding.tvPosto.visibility = android.view.View.GONE
            }
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            binding.tvDataAbastecimento.text = sdf.format(Date(abastecimento.dataAbastecimento))
            itemView.setOnLongClickListener {
                onLongClick(abastecimento)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbastecimentoViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = com.example.meusveiculos.databinding.ItemAbastecimentoBinding.inflate(inflater, parent, false)
        return AbastecimentoViewHolder(binding, onLongClick)
    }

    override fun onBindViewHolder(holder: AbastecimentoViewHolder, position: Int) {
        holder.bind(abastecimentos[position])
    }

    override fun getItemCount() = abastecimentos.size

    fun updateList(newList: List<Abastecimento>) {
        abastecimentos = newList
        notifyDataSetChanged()
    }
}
