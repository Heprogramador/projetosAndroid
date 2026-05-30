package com.example.meusveiculos.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meusveiculos.data.VeiculoTotalRow

class VeiculoAdapter(
    private var veiculos: List<VeiculoTotalRow>,
    private val onClick: (VeiculoTotalRow) -> Unit,
    private val onLongClick: (VeiculoTotalRow) -> Unit
) : RecyclerView.Adapter<VeiculoAdapter.VeiculoViewHolder>() {

    class VeiculoViewHolder(
        private val binding: com.example.meusveiculos.databinding.ItemVeiculoBinding,
        private val onClick: (VeiculoTotalRow) -> Unit,
        private val onLongClick: (VeiculoTotalRow) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(veiculo: VeiculoTotalRow) {
            binding.tvNome.text = veiculo.nome
            binding.tvPlaca.text = veiculo.placa
            if (veiculo.ultimoKm > 0) {
                binding.tvUltimoKm.text = "${veiculo.ultimoKm} km"
                binding.tvUltimoKm.visibility = android.view.View.VISIBLE
            } else {
                binding.tvUltimoKm.visibility = android.view.View.GONE
            }
            binding.tvTotalManutencao.text = "Manut.\nR$ ${String.format("%.2f", veiculo.totalManutencao)}"
            binding.tvTotalAbastecimento.text = "Abast.\nR$ ${String.format("%.2f", veiculo.totalAbastecimento)}"
            binding.tvTotalGeral.text = "Total\nR$ ${String.format("%.2f", veiculo.totalGeral)}"
            itemView.setOnClickListener { onClick(veiculo) }
            itemView.setOnLongClickListener {
                onLongClick(veiculo)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VeiculoViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = com.example.meusveiculos.databinding.ItemVeiculoBinding.inflate(inflater, parent, false)
        return VeiculoViewHolder(binding, onClick, onLongClick)
    }

    override fun onBindViewHolder(holder: VeiculoViewHolder, position: Int) {
        holder.bind(veiculos[position])
    }

    override fun getItemCount() = veiculos.size

    fun updateList(newList: List<VeiculoTotalRow>) {
        veiculos = newList
        notifyDataSetChanged()
    }
}
