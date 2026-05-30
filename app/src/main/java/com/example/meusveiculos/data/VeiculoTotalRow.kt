package com.example.meusveiculos.data

data class VeiculoTotalRow(
    val id: Long,
    val nome: String,
    val placa: String,
    val dataCadastro: Long,
    val totalManutencao: Double,
    val totalAbastecimento: Double,
    val ultimoKm: Int
) {
    val totalGeral: Double get() = totalManutencao + totalAbastecimento
}
