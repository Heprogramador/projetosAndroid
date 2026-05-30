package com.example.meusveiculos.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meusveiculos.data.Manutencao
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ManutencaoAdapter(
    private var manutencoes: List<Manutencao>,
    private val onLongClick: (Manutencao) -> Unit
) : RecyclerView.Adapter<ManutencaoAdapter.ManutencaoViewHolder>() {

    class ManutencaoViewHolder(
        private val binding: com.example.meusveiculos.databinding.ItemManutencaoBinding,
        private val onLongClick: (Manutencao) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(manutencao: Manutencao) {
            binding.tvDescricao.text = manutencao.descricao
            if (manutencao.km != null) {
                binding.tvKm.text = "${manutencao.km} km"
                binding.tvKm.visibility = android.view.View.VISIBLE
            } else {
                binding.tvKm.visibility = android.view.View.GONE
            }
            if (manutencao.valor != null) {
                binding.tvValor.text = "R$ ${String.format("%.2f", manutencao.valor)}"
                binding.tvValor.visibility = android.view.View.VISIBLE
            } else {
                binding.tvValor.visibility = android.view.View.GONE
            }
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            binding.tvDataManutencao.text = sdf.format(Date(manutencao.dataManutencao))
            itemView.setOnLongClickListener {
                onLongClick(manutencao)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ManutencaoViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = com.example.meusveiculos.databinding.ItemManutencaoBinding.inflate(inflater, parent, false)
        return ManutencaoViewHolder(binding, onLongClick)
    }

    override fun onBindViewHolder(holder: ManutencaoViewHolder, position: Int) {
        holder.bind(manutencoes[position])
    }

    override fun getItemCount() = manutencoes.size

    fun updateList(newList: List<Manutencao>) {
        manutencoes = newList
        notifyDataSetChanged()
    }
}
